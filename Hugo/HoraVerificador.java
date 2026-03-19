package Hugo;

import java.util.regex.Pattern;

public class HoraVerificador {
    public static boolean esHoraCorrecta(String horaStr, String minutosStr) {
        String regExpHoraMinutos = "\\d{1,2}";
        if(Pattern.matches(regExpHoraMinutos, horaStr) && Pattern.matches(regExpHoraMinutos, minutosStr) ) {
            int hora = Integer.parseInt(horaStr);
            int minutos = Integer.parseInt(minutosStr);

            return hora >= 0 && hora <= 23 &&
                    minutos >= 0 && minutos <= 59;
        }else{
            return false;
        }
    }

}
