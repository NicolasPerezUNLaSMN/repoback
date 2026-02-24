package com.unla.Fitba.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class StationNewDTO {

    @JsonProperty("nombre")
    private String name;

    @JsonProperty("referencia")
    private String reference;

    @JsonProperty("direccion")
    private String address;

    @JsonProperty("longitud")
    private double longitude;

    @JsonProperty("latitud")
    private double latitude;

    @JsonProperty("altura")
    private double altitude;

}
