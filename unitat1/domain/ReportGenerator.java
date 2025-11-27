package cat.paucasesnovescifp.unitat1.domain;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class ReportGenerator {

  public ReportGenerator() {
    System.out.println(" >> Constructor ReportGenerator");
  }

  // despues de hacer el constructor ejecuta este metodo
  @PostConstruct
  public void init() {
    System.out.println(" >> Inicialitzar recursos de ReportGenerator");
    // agafar dades BD
  }

  // antes de destruir el objeto ejecuta este metodo
  // osea antes de cerra la aplicacion se ejecuta este metodo
  @PreDestroy
  public void destroy() {
    System.out.println(" >> Finalitzar recursos de ReportGenerator");
  }

  public String generate() {
    return "Iforme general";
  }
}
