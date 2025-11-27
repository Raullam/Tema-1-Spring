package cat.paucasesnovescifp.unitat1.domain;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)// Scope de tipo request
// esto del proxy es un parxe para que este preparado por decir algo
//ya que con request solo se crea 1 instancia en toda la sesion(MAL MIRAR, SOLO CREA UNO EL SINGLETON), queremos que
// en el examen hay que poner proxi aprenetr bien esto, @Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class RequestBean {
    private final String id;

    public RequestBean() {
        this.id=UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }


}
