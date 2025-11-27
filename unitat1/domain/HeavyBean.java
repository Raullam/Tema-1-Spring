package cat.paucasesnovescifp.unitat1.domain;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class HeavyBean {
    public HeavyBean() {
        System.out.println(" >> Constructor Heavy Bean: Inicialitzant");

        try {
            Thread.sleep(5000);
        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String process() {
        return "Heavy Bean";
    }


}
