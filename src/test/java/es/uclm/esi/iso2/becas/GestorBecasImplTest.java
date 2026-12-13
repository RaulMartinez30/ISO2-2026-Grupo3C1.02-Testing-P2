package es.uclm.esi.iso2.becas;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("U2 - Pruebas unitarias de GestorBecasImpl (Salidas, Each Use, Decisiones, MC/DC y Pairwise)")
class GestorBecasImplTest {

    private IGestorBecas gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorBecasImpl();
    }

    @Test
    @DisplayName("EU-34 / DC-1 / MC-16: Estudiante nulo lanza IllegalArgumentException")
    void testEstudianteNulo() {
        assertThrows(IllegalArgumentException.class, () -> gestor.determinarBeca(null));
    }

    @ParameterizedTest(name = "{0} -> {6}")
    @CsvSource({
        // Clases de salida simples (S-1 a S-5)
        "S-1,  9.25, 25000.0,   25.0,  15.0, 1, EXCELENCIA",
        "S-2,  7.5,  17500.0,  100.0,  15.0, 1, RESIDENCIA",
        "S-3,  5.75,  7500.0,   25.0,  15.0, 5, FAMILIA_NUMEROSA",
        "S-4,  5.75, 50000.0,   25.0,  66.0, 1, INCLUSION",
        "S-5,  2.5,  50000.0,   25.0,  15.0, 1, SIN_BECA",

        // Each Use válidos (EU-1 a EU-13, EU-15)
        "EU-1,  0.0,      0.0,    0.0,   0.0,  0, SIN_BECA",
        "EU-2,  2.5,   7500.0,   25.0,  15.0,  1, SIN_BECA",
        "EU-3,  4.99, 14999.99,  50.0,  32.99, 2, SIN_BECA",
        "EU-4,  5.0,  15000.0,   50.01, 33.0,  3, INCLUSION",
        "EU-5,  5.75, 17500.0,  100.0,  66.0,  5, INCLUSION",
        "EU-6,  6.49, 19999.99,   0.0, 100.0,  0, INCLUSION",
        "EU-7,  6.5,  20000.0,   25.0,   0.0,  1, SIN_BECA",
        "EU-8,  7.5,  25000.0,   50.0,  15.0,  2, SIN_BECA",
        "EU-9,  8.4,  29999.99,  50.01, 32.99, 3, SIN_BECA",
        "EU-10, 8.41, 30000.0,  100.0,  33.0,  5, INCLUSION",
        "EU-11, 8.45, 50000.0,    0.0,  66.0,  0, INCLUSION",
        "EU-12, 8.49,     0.0,   25.0, 100.0,  1, INCLUSION",
        "EU-13, 8.5,   7500.0,   50.0,   0.0,  2, EXCELENCIA",
        "EU-15, 10.0, 15000.0,  100.0,  32.99, 5, EXCELENCIA",

        // Cobertura de Decisiones (DC-2 a DC-6)
        "DC-2, 9.25, 25000.0,   25.0, 15.0, 1, EXCELENCIA",
        "DC-3, 7.5,  17500.0,  100.0, 15.0, 1, RESIDENCIA",
        "DC-4, 5.75,  7500.0,   25.0, 15.0, 5, FAMILIA_NUMEROSA",
        "DC-5, 5.75, 50000.0,   25.0, 66.0, 1, INCLUSION",
        "DC-6, 2.5,  50000.0,   25.0, 15.0, 1, SIN_BECA",

        // Cobertura MC/DC completa (MC-1 a MC-15)
        "MC-1,  8.5,  29999.99,  0.0,   0.0,  0, EXCELENCIA",
        "MC-2,  8.49, 29999.99,  0.0,   0.0,  0, SIN_BECA",
        "MC-3,  8.5,  30000.0,   0.0,   0.0,  0, SIN_BECA",
        "MC-4,  7.5,  19999.99, 50.01,  0.0,  0, RESIDENCIA",
        "MC-5,  6.49, 19999.99, 50.01,  0.0,  0, SIN_BECA",
        "MC-6,  8.41, 19999.99, 50.01,  0.0,  0, SIN_BECA",
        "MC-7,  7.5,  20000.0,  50.01,  0.0,  0, SIN_BECA",
        "MC-8,  7.5,  19999.99, 50.0,   0.0,  0, SIN_BECA",
        "MC-9,  5.0,  14999.99,  0.0,   0.0,  3, FAMILIA_NUMEROSA",
        "MC-10, 4.99, 14999.99,  0.0,   0.0,  3, SIN_BECA",
        "MC-11, 5.0,  15000.0,   0.0,   0.0,  3, SIN_BECA",
        "MC-12, 5.0,  14999.99,  0.0,   0.0,  2, SIN_BECA",
        "MC-13, 5.0,  50000.0,   0.0,  33.0,  0, INCLUSION",
        "MC-14, 5.0,  50000.0,   0.0,  32.99, 0, SIN_BECA",
        "MC-15, 4.99, 50000.0,   0.0,  33.0,  0, SIN_BECA",

        // Muestra representativa Pairwise Anexo D (PW-45, PW-67, PW-91, PW-133, PW-164)
        "PW-45,  5.75,     0.0, 100.0,  32.99, 5, FAMILIA_NUMEROSA",
        "PW-67,  6.5,      0.0,  25.0,   0.0,  0, SIN_BECA",
        "PW-91,  8.4,  14999.99,  0.0,   0.0,  0, SIN_BECA",
        "PW-133, 8.5,      0.0,  50.0,   0.0,  2, EXCELENCIA",
        "PW-164, 10.0, 30000.0,  50.01, 15.0,  3, SIN_BECA"
    })
    @DisplayName("Asignación determinista de beca única o SIN_BECA")
    void testDeterminarBecaSinAmbiguedad(String idCaso, double nota, double renta,
                                         double distancia, double discapacidad, int hermanos,
                                         TipoBeca esperado) throws BecaAmbiguaException {
        Estudiante est = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
        TipoBeca obtenida = gestor.determinarBeca(est);
        assertEquals(esperado, obtenida, "Fallo en caso " + idCaso);
        assertNotNull(obtenida.getDescripcion());
    }

    @ParameterizedTest(name = "{0} -> Ambigüedad {6}")
    @CsvSource({
        // Las 7 combinaciones ambiguas de salida (S-6 a S-12) + EU-14 + DC-7 + MC-17 + Pairwise ambiguos
        "S-6 / EU-14,         9.25,  7500.0,  25.0, 15.0, 5, EXCELENCIA|FAMILIA_NUMEROSA",
        "S-7,                 9.25, 25000.0,  25.0, 66.0, 1, EXCELENCIA|INCLUSION",
        "S-8 / PW-79,         7.5,   7500.0, 100.0, 15.0, 5, RESIDENCIA|FAMILIA_NUMEROSA",
        "S-9 / PW-94,         7.5,  17500.0, 100.0, 66.0, 1, RESIDENCIA|INCLUSION",
        "S-10 / PW-35,        5.75,  7500.0,  25.0, 66.0, 5, FAMILIA_NUMEROSA|INCLUSION",
        "S-11 / DC-7 / MC-17, 9.25,  7500.0,  25.0, 66.0, 5, EXCELENCIA|FAMILIA_NUMEROSA|INCLUSION",
        "S-12 / PW-89,        7.5,   7500.0, 100.0, 66.0, 5, RESIDENCIA|FAMILIA_NUMEROSA|INCLUSION"
    })
    @DisplayName("Detección de BecaAmbiguaException y verificación de becas compatibles")
    void testBecaAmbigua(String idCaso, double nota, double renta,
                        double distancia, double discapacidad, int hermanos,
                        String becasEsperadasStr) {
        Estudiante est = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
        List<TipoBeca> esperadas = Arrays.stream(becasEsperadasStr.split("\\|"))
                .map(TipoBeca::valueOf)
                .toList();

        BecaAmbiguaException ex = assertThrows(BecaAmbiguaException.class,
            () -> gestor.determinarBeca(est),
            "Se esperaba BecaAmbiguaException en " + idCaso);

        assertEquals(esperadas, ex.getBecasCompatibles(), "Lista de becas incompatibles en " + idCaso);
    }
}
