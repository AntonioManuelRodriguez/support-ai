/**
 * Clase principal del proyecto SupportAI, un asistente de atencion
 * al cliente con IA hecho con Spring Boot y Spring AI.
 *
 * @author Antonio Manuel Rodriguez Palenzuela
 * @version 1.0
 * @date 17/12/2026
 */
package es.amrp.supportai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicacion.
 * <p>
 * La anotacion {@code @SpringBootApplication} junta tres cosas:
 * <ul>
 *   <li>Marca esta clase como clase de configuracion.</li>
 *   <li>Activa la autoconfiguracion: Spring ve las dependencias del pom.xml
 *       (JPA, Flyway, Ollama...) y las configura solo.</li>
 *   <li>Busca clases de Spring (controladores, servicios...) en este paquete
 *       y en sus subpaquetes. Por eso todas mis clases tienen que ir
 *       dentro de {@code es.amrp.supportai}.</li>
 * </ul>
 */
@SpringBootApplication
public class SupportIaApplication {

    /**
     * Metodo main: arranca Spring Boot, que levanta el servidor web
     * (Tomcat en el puerto 8080) y se conecta a la base de datos.
     *
     * @param args argumentos de la linea de comandos (por ejemplo el perfil activo)
     */
    public static void main(String[] args) {
        // Arranca toda la aplicacion de Spring
        SpringApplication.run(SupportIaApplication.class, args);
    }

}
