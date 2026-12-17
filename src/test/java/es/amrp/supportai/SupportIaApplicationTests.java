/**
 * Test basico del proyecto SupportAI.
 *
 * @author Antonio Manuel Rodriguez Palenzuela
 * @version 1.0
 * @date 17/12/2026
 */
package es.amrp.supportai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Comprueba que la aplicacion arranca sin errores.
 * <p>
 * {@code @SpringBootTest} levanta la aplicacion completa como si la ejecutara.
 * {@code @ActiveProfiles("test")} hace que use el perfil de tests
 * (fichero application-test.yml).
 * <p>
 * Para que pase hace falta tener arrancados el PostgreSQL de Docker y Ollama.
 */
@SpringBootTest
@ActiveProfiles("test")
class SupportIaApplicationTests {

    /**
     * Si el contexto de Spring se carga bien, el test pasa.
     * Si falta algo (base de datos, configuracion...), falla al arrancar.
     */
    @Test
    void contextLoads() {
        // No hace falta codigo: el test falla solo si la aplicacion no arranca
    }

}
