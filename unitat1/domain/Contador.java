package cat.paucasesnovescifp.unitat1.domain;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class Contador {
    private final AtomicInteger contador = new AtomicInteger();
    public int next(){
        return contador.incrementAndGet();
    }
}
