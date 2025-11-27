package cat.paucasesnovescifp.unitat1;

import cat.paucasesnovescifp.unitat1.service.Cotxo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Unitat1Application {

  public static void main(String[] args) {
    SpringApplication.run(Unitat1Application.class, args);
  }

  //Se ejecuta automáticamente cuando la aplicación Spring Boot arranca

  //Es útil para ejecutar código de inicialización o tareas que necesitas que se ejecuten al arrancar la aplicación.
  @Bean
  CommandLineRunner run(Cotxo cotxo) {
    return args -> System.out.println(cotxo.conduir());
  }
}
