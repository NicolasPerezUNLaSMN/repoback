package com.unla.Fitba.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;

@Component
public class WeatherDataUtils {
    
    public String gradosADireccionViento(JsonNode data, int index0 , int index1) {

        int grados = 0;
        try {
            grados = data.get(index0).get(index1).asInt();
        } catch (Exception e) {
            System.out.println("Error al castear los grados" + data.asText());
        }

        if (grados >= 0 && grados <= 11) return "N";
        if (grados >= 12 && grados <= 33) return "NNE";
        if (grados >= 34 && grados <= 56) return "NE";
        if (grados >= 57 && grados <= 78) return "ENE";
        if (grados >= 79 && grados <= 101) return "E";
        if (grados >= 102 && grados <= 123) return "ESE";
        if (grados >= 124 && grados <= 146) return "SE";
        if (grados >= 147 && grados <= 168) return "SSE";
        if (grados >= 169 && grados <= 191) return "S";
        if (grados >= 192 && grados <= 213) return "SSO";
        if (grados >= 214 && grados <= 236) return "SO";
        if (grados >= 237 && grados <= 258) return "OSO";
        if (grados >= 259 && grados <= 281) return "O";
        if (grados >= 282 && grados <= 303) return "ONO";
        if (grados >= 304 && grados <= 326) return "NO";
        if (grados >= 327 && grados <= 348) return "NNO";
        return "N";
    }
    
    public Double safeParseFloat(JsonNode data, int index0 , int index1) {
        try {
            String value = data.get(index0).get(index1).asText();
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0.0;
        }
    }
    
    public Integer safeParseInt(JsonNode data, String field, int index) {
        try {
            JsonNode fieldNode = data.get(field);
            if (fieldNode != null && fieldNode.isArray() && fieldNode.size() > index) {
                return fieldNode.get(index).asInt();
            }
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }
}