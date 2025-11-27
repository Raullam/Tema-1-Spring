package cat.paucasesnovescifp.unitat1.service;

import cat.paucasesnovescifp.unitat1.domain.HeavyBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service // singleton, eager
@Lazy
public class HeavyService {
    private final HeavyBean heavyBean;

    @Autowired // si solo hay un constructor ya se pone automatico, pero ponerlo siempre por si ponemos otro constructor que no pete
    public HeavyService(@Lazy HeavyBean heavyBean) { // poneos lazy asi cuando solo queremos 1  pregunta examen
        this.heavyBean = heavyBean;
    }

    /*@Autowired //
    public HeavyService(@Lazy HeavyBean heavyBean) {
        this.heavyBean = heavyBean;
    }*/

    public String doWork() {
        return heavyBean.process();
    }
}
