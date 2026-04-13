import java.util.Scanner;


public class GeneradorDeContraseñas {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String letras = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String caracteresEspeciales = "!@#$%^&*()";
       
        boolean repetir = true;

        while(repetir){
             String contraseñaGenerada = "";
            
            System.out.println("Ingresa la cantidad de caracteres deseados para la contraseña: ");
            int contraseña2  = scanner.nextInt();//lee el numero y lo lee
        
        for (int i = 0; i < contraseña2; i++) {
          if(i % 4 == 0){
            contraseñaGenerada += letras.charAt(i);
          } else if(i % 4 == 1 ) {
            contraseñaGenerada += numeros.charAt(i);
          }  else if(i % 4 == 2 ) {
            contraseñaGenerada += mayusculas.charAt(i);
          }else if(i % 4 == 3 ){
            contraseñaGenerada += caracteresEspeciales.charAt(i);
        }
}

        System.out.println("esta es tu contraseña generada: " + contraseñaGenerada);
        System.out.println("Terminamos ¿te gustaria repetir? S/N");
        char caracter = Character.toUpperCase(scanner.next().charAt(0));
        String respuesta = String.valueOf(caracter);

            if(respuesta.equals("S")){
                repetir = true;
            } else {
                repetir = false;
            }
        }
        System.out.println("Nos vemos!");

    
}
}
