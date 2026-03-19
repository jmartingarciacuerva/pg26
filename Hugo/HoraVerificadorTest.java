package Hugo;

import org.junit.Test;

import static org.junit.Assert.*;

public class HoraVerificadorTest {

    //Ejemplo de un JUnit para verificar una Hora Completa
    @Test
    public void HoraValida() {
        assertTrue(VerificadorHora.esCorrecto("23:08")); // Hora Correcta
    }
    public void HoraNoValida() {
        assertFalse(VerificadorHora.noEsCorrecto("2:8")); // Hora No Correcta
    }
    public void HoraValida() {
        assertTrue(VerificadorHora.esCorrecto("01:10")); // Hora Correcta
    }
    public void HoraNoValida() {
        assertFalse(VerificadorHora.noEsCorrecto("12:155")); // Hora No Correcta

    }
     public void HoraNoValida() {
        assertFalse(VerificadorHora.noEsCorrecto("120:23")); // Hora No Correcta

    }
     public void HoraNoValida() {
        assertFalse(VerificadorHora.noEsCorrecto("24:01")); // Hora No Correcta

    }
     public void HoraNoValida() {
        assertFalse(VerificadorHora.noEsCorrecto("12:155")); // Hora No Correcta

    }


}
