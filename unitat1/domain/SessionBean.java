package cat.paucasesnovescifp.unitat1.domain;

import java.util.UUID;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS) // Scope de tipo session
//en el momento que se crea una peticion se crea una instancia y se mantiene durante toda la sesion
//cuando la sesion hhtp se destruye

//mirar aprender bien
// request para que dure toda la vida de la aplicacion
// session para que dure toda la sesion

public class SessionBean {
    private final String id;

    public SessionBean() {
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }
}
