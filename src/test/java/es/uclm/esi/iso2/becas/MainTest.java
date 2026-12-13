package es.uclm.esi.iso2.becas;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("U3 - Pruebas de integración en consola (Main)")
class MainTest {

    private InputStream originalIn;
    private PrintStream originalOut;
    private PrintStream originalErr;
    private Locale originalLocale;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
        originalOut = System.out;
        originalErr = System.err;
        originalLocale = Locale.getDefault();
        Locale.setDefault(Locale.of("es", "ES"));
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
        System.setErr(originalErr);
        Locale.setDefault(originalLocale);
    }

    private String[] ejecutarMainConEntrada(String entrada) {
        System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        ByteArrayOutputStream errContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(errContent, true, StandardCharsets.UTF_8));

        Main.main(new String[]{});

        return new String[]{
            outContent.toString(StandardCharsets.UTF_8),
            errContent.toString(StandardCharsets.UTF_8)
        };
    }

    @Test
    @DisplayName("CLI-1 (CE): Entrada válida concede Beca de Excelencia por consola")
    void testCli1ValidoExcelencia() {
        String[] salida = ejecutarMainConEntrada("9,25 25000 25 15 1\n");
        assertTrue(salida[0].contains("Beca de Excelencia"), "Salida inesperada: " + salida[0]);
        assertTrue(salida[1].isEmpty());
    }

    @Test
    @DisplayName("CLI-2 (CE): Nota fuera de rango muestra error controlado en System.err")
    void testCli2NotaInvalida() {
        String[] salida = ejecutarMainConEntrada("11 25000 25 15 1\n");
        assertTrue(salida[1].contains("Error: La nota media debe estar entre 0,0 y 10,0."),
            "Error esperado no encontrado: " + salida[1]);
    }

    @Test
    @DisplayName("CLI-3 (CE): Beca ambigua muestra mensaje de ambigüedad en System.err")
    void testCli3Ambiguedad() {
        String[] salida = ejecutarMainConEntrada("9,25 7500 25 66 5\n");
        assertTrue(salida[1].contains("Ambigüedad detectada"), "Error esperado no encontrado: " + salida[1]);
    }

    @Test
    @DisplayName("CLI-4 (Defecto 4 - CdE): Entrada no numérica debería manejarse sin excepción no capturada")
    void testCli4Defecto4EntradaTexto() {
        assertDoesNotThrow(() -> {
            String[] salida = ejecutarMainConEntrada("ocho 25000 25 15 1\n");
            assertFalse(salida[1].isEmpty());
        });
    }

    @Test
    @DisplayName("CLI-5 (Defecto 4 - CdE): Separador decimal punto en locale español debería manejarse")
    void testCli5Defecto4SeparadorPunto() {
        assertDoesNotThrow(() -> {
            String[] salida = ejecutarMainConEntrada("8.5 25000 25 15 1\n");
            assertFalse(salida[0].isEmpty() && salida[1].isEmpty());
        });
    }

    @Test
    @DisplayName("CLI-6 (Defecto 2 - CdE): NaN desde consola debería mostrar error de validación")
    void testCli6Defecto2NaNConsola() {
        String[] salida = ejecutarMainConEntrada("NaN 25000 25 15 1\n");
        assertTrue(salida[1].contains("Error:"), "Se esperaba rechazo de NaN, pero devolvió: " + salida[0]);
    }
}
