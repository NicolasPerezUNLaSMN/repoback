package com.unla.Fitba.services;

import com.unla.Fitba.dtos.UserMinseg;

public interface IMinsegSoapClient {

    public UserMinseg validarUsuarioMinseg(String tokenUsuario) throws Exception;

}
