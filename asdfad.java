public class asdfad {
    public static void main(String[] args) {

//calksjafslkjfasdlkfasdlfj
        String fecha = "25/05/2025";
        int posicion= fecha.indexOf("/");
        System.out.println(posicion);
        int posicion2= fecha.indexOf("/", posicion+1);
        System.out.println(posicion2);
        String dia = fecha.substring(0,posicion);
        String mes = fecha.substring(posicion+1,posicion2);
        String ano = fecha.substring(posicion2+1);

        System.out.println("asdffsdfasdfasdfa");
        System.out.println(dia);
        System.out.println(mes);
        System.out.println(ano);



    }
}
