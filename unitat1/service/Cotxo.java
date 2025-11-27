package cat.paucasesnovescifp.unitat1.service;

import cat.paucasesnovescifp.unitat1.domain.Gps;
import cat.paucasesnovescifp.unitat1.domain.Motor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Cotxo {

    private Motor motor;
    private Gps gps;

    // Autowired
    @Autowired
    public Cotxo(@Qualifier("motorBenzina")Motor motor) {// esto viiene hacer lo de primary de otra manera motorElectric es el nombre de la clase, empezando en minuscula
        this.motor = motor;
    }

    @Autowired(required = false)
    public void setGps(Gps gps) {
        this.gps = gps;
    }

    public String conduir(){
        String resultado = "Conduint -> " + motor.engega();
        if (gps != null)
            resultado += " -> " + gps.getPosition();
        return resultado;
    }

}
