package cat.paucasesnovescifp.unitat1.domain;

import org.springframework.stereotype.Component;

@Component
public class MotorElectric implements Motor {

    @Override
    public String engega() {
        return "Motor Electric engega";
    }

}
