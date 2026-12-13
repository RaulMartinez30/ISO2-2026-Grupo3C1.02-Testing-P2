package es.uclm.esi.iso2.becas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("U1 - Pruebas unitarias de Estudiante (Constructor y restricciones)")
class EstudianteTest {

    @Test
    @DisplayName("MC-1 (Base válido U1): Creación correcta de estudiante y consulta de getters")
    void testConstructorValido() {
        Estudiante e = new Estudiante(8.5, 29999.99, 0.0, 0.0, 0);
        assertAll(
            () -> assertEquals(8.5, e.getNotaMedia(), 0.001),
            () -> assertEquals(29999.99, e.getRentaFamiliar(), 0.001),
            () -> assertEquals(0.0, e.getDistanciaKm(), 0.001),
            () -> assertEquals(0.0, e.getGradoDiscapacidad(), 0.001),
            () -> assertEquals(0, e.getNumeroHermanos())
        );
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5}")
    @CsvSource({
        // Each Use no válidos (EU-16 a EU-33) + Decisiones C1-C5 (DC-8 a DC-12) + MC/DC (MC-18 a MC-24)
        "EU-16 (C1 CE nota < 0),        -1.0,  25000.0,  25.0,  15.0,  1",
        "EU-17 (C1 CE nota > 10),       11.0,  25000.0,  25.0,  15.0,  1",
        "EU-18 / MC-18 (C1 VL -0.01),   -0.01, 25000.0,  25.0,  15.0,  1",
        "EU-19 / DC-8 / MC-19 (10.01),  10.01, 25000.0,  25.0,  15.0,  1",
        "EU-21 (C2 CE renta < 0),        7.5, -1000.0,   25.0,  15.0,  1",
        "EU-22 / DC-9 / MC-20 (-0.01),   7.5,    -0.01,  25.0,  15.0,  1",
        "EU-24 (C3 CE dist < 0),         7.5,  25000.0, -10.0,  15.0,  1",
        "EU-25 / DC-10 / MC-21 (-0.01),  7.5,  25000.0,  -0.01, 15.0,  1",
        "EU-27 (C4 CE disc < 0),         7.5,  25000.0,  25.0, -10.0,  1",
        "EU-28 (C4 CE disc > 100),       7.5,  25000.0,  25.0, 150.0,  1",
        "EU-29 / DC-11 / MC-22 (-0.01),  7.5,  25000.0,  25.0,  -0.01, 1",
        "EU-30 / MC-23 (C4 VL 100.01),   7.5,  25000.0,  25.0, 100.01, 1",
        "EU-32 (C5 CE herm < 0),         7.5,  25000.0,  25.0,  15.0, -2",
        "EU-33 / DC-12 / MC-24 (-1),     7.5,  25000.0,  25.0,  15.0, -1"
    })
    @DisplayName("Valores fuera de rango deben lanzar IllegalArgumentException")
    void testConstructorValoresFueraDeRango(String idCaso, double nota, double renta,
                                            double distancia, double discapacidad, int hermanos) {
        assertThrows(IllegalArgumentException.class,
            () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos),
            "Falló el caso " + idCaso);
    }

    @Test
    @DisplayName("EU-20 (Defecto 2 - CdE): notaMedia = NaN debería lanzar IllegalArgumentException")
    void testDefecto2NotaNaN() {
        assertThrows(IllegalArgumentException.class,
            () -> new Estudiante(Double.NaN, 25000.0, 25.0, 15.0, 1));
    }

    @Test
    @DisplayName("EU-23 (Defecto 2 - CdE): rentaFamiliar = NaN debería lanzar IllegalArgumentException")
    void testDefecto2RentaNaN() {
        assertThrows(IllegalArgumentException.class,
            () -> new Estudiante(7.5, Double.NaN, 25.0, 15.0, 1));
    }

    @Test
    @DisplayName("EU-26 (Defecto 2 - CdE): distanciaKm = +Infinity debería lanzar IllegalArgumentException")
    void testDefecto2DistanciaInfinita() {
        assertThrows(IllegalArgumentException.class,
            () -> new Estudiante(7.5, 25000.0, Double.POSITIVE_INFINITY, 15.0, 1));
    }

    @Test
    @DisplayName("EU-31 (Defecto 2 - CdE): gradoDiscapacidad = NaN debería lanzar IllegalArgumentException")
    void testDefecto2DiscapacidadNaN() {
        assertThrows(IllegalArgumentException.class,
            () -> new Estudiante(7.5, 25000.0, 25.0, Double.NaN, 1));
    }
}
