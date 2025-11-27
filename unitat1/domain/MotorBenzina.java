package cat.paucasesnovescifp.unitat1.domain;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// significa que donde no es una clase de base de datos, no es un servicio no es un controller pero si un bing de spring, programado por nosotros
// Si no es echo por nosotros no es Component, seria Bean
@Component
//@Primary // esto hace que se inicialize esta dependencia primero
public class MotorBenzina implements Motor {
    public String engega() {
        return "Motor Benzina engega";
    }

}
