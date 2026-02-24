package com.unla.Fitba.repositories;

import com.unla.Fitba.entities.RawStationData;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IRawStationDataRepository extends JpaRepository<RawStationData, Long> {

    @Query(value = "CALL insertarData(:idEstacion, :fecha, :hora, :vientoDireccion, :vientoVelocidad, :humedad, " +
            ":direccionMaxima, :velocidadMaxima, :lluvia, :lluviaIntensidad, :temperatura, :sensacionTermica, " +
            ":puntoRocio, :presion, :indiceThw, :lluviaDiaria24hs, :lluviaTormenta, :lluviaMes, :lluviaAnio, :lluviaHora, :lluviaDia)", nativeQuery = true)
    void insertarData(
            @Param("idEstacion") int idEstacion,
            @Param("fecha") LocalDate fecha,
            @Param("hora") LocalTime hora,
            @Param("vientoDireccion") String vientoDireccion,
            @Param("vientoVelocidad") double vientoVelocidad,
            @Param("humedad") double humedad,
            @Param("direccionMaxima") String direccionMaxima,
            @Param("velocidadMaxima") double velocidadMaxima,
            @Param("lluvia") double lluvia,
            @Param("lluviaIntensidad") double lluviaIntensidad,
            @Param("temperatura") double temperatura,
            @Param("sensacionTermica") double sensacionTermica,
            @Param("puntoRocio") double puntoRocio,
            @Param("presion") double presion,
            @Param("indiceThw") double indiceThw,
            @Param("lluviaDiaria24hs") double lluviaDiaria24hs,
            @Param("lluviaTormenta") double lluviaTormenta,
            @Param("lluviaMes") double lluviaMes,
            @Param("lluviaAnio") double lluviaAnio,
            @Param("lluviaHora") double lluviaHora,
            @Param("lluviaDia") double lluviaDia);

}