package com.unla.Fitba.services.implementations;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.unla.Fitba.dtos.UserMinseg;
import com.unla.Fitba.services.IMinsegSoapClient;

import java.io.ByteArrayInputStream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.*;

@Service("MinsegSoapClientService")
public class MinsegSoapClient implements IMinsegSoapClient {
    protected static final Logger logger = LogManager.getLogger(MinsegSoapClient.class);

    @Value("${MIN_SEG_API_URL}")
    private String SOAP_URL;

    @Value("${MIN_SEG_SYSTEM_ID}")
    private String ID_SISTEMA;

    @Value("${MIN_SEG_PASSWORD}")
    private String PASSWORD;

    private static final HttpHeaders HEADERS;

    static {
        HEADERS = new HttpHeaders();
        HEADERS.setContentType(MediaType.TEXT_XML);
        HEADERS.add("SOAPAction", "http://tempuri.org/IWSSDAExterno/ValidarUsuario");
    }

    private static final String SOAP_REQUEST = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:tem="http://tempuri.org/">
            <soapenv:Header/>
            <soapenv:Body>
                <tem:ValidarUsuario>
                    <tem:tokenUsuario>%S</tem:tokenUsuario>
                    <tem:idSistema>%S</tem:idSistema>
                    <tem:password>%S</tem:password>
                </tem:ValidarUsuario>
            </soapenv:Body>
            </soapenv:Envelope>
            """;

    private static final RestTemplate restTemplate = new RestTemplate();

    @Override
    public UserMinseg validarUsuarioMinseg(String tokenUsuario) throws Exception {
        String body = SOAP_REQUEST.formatted(tokenUsuario, ID_SISTEMA, PASSWORD);

        HttpEntity<String> request = new HttpEntity<>(body, HEADERS);

        String xmlResponse = "";
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(SOAP_URL, request, String.class);

            xmlResponse = response.getBody();

        } catch (Exception e) {
            logger.error("Error con la requests a la API de MINSEG: {}", e.getMessage());
            throw new Exception("Error de comunicación con el sistema para validar el usuario");
        }

        UserMinseg userMinseg = null;
        try {
            userMinseg = parseSoapResponse(xmlResponse);

        } catch (Exception e) {
            logger.error("Catch del metodo parseSoapResponse ", e.getMessage());
            throw new Exception(e.getMessage());
        }

        return userMinseg;
    }

    private UserMinseg parseSoapResponse(String xmlResponse) throws Exception {

        try {
            // Elementos necesarios para parsear de SOAP a variable
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xmlResponse.getBytes()));
            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xpath = xPathFactory.newXPath();

            // Se revisa el CodigoResultado por si el usuario es inválido/no tine acceso.
            String codigoResultado = getText(xpath, doc, "//*[local-name()='CodigoResultado']");
            if (codigoResultado.isEmpty() || !codigoResultado.trim().equalsIgnoreCase("OK")) {
                logger.warn("Usuario sin permisos para ingresar al sistema MINSEG - " + xmlResponse);
                throw new Exception("el mismo no tiene permisos para ingresar");
            }

            // Se validan el resto de atributos
            String idUsuarioStr = getText(xpath, doc, "//*[local-name()='IdUsuario']");
            String nomYApe = getText(xpath, doc, "//*[local-name()='Nomyape']");
            String deescNivelAcceso = getText(xpath, doc, "//*[local-name()='DescNivelAcceso']");

            if (idUsuarioStr.isEmpty() || nomYApe.isEmpty() || deescNivelAcceso.isEmpty()) {
                logger.error("Datos incompletos del usuario en respuesta SOAP", xmlResponse);
                throw new Exception("no se detectaron todos los datos del usuario");
            }

            UserMinseg usuario = new UserMinseg();

            usuario.setIdUsuario(Integer.parseInt(idUsuarioStr));
            usuario.setNomYApe(nomYApe);
            usuario.setDescNivelAcceso(deescNivelAcceso);

            return usuario;

        } catch (Exception e) {
            logger.error("Error interno al procesar los datos del usuario: {}", e.getMessage());
            throw new Exception("Error interno al procesar los datos del usuario y/o " + e.getMessage());
        }
    }

    private String getText(XPath xpath, Document doc, String expression) throws XPathExpressionException {
        XPathExpression expr = xpath.compile(expression);
        Node node = (Node) expr.evaluate(doc, XPathConstants.NODE);
        return node != null ? node.getTextContent() : "";
    }

}
