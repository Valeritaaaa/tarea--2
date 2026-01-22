import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Ejercicio 1
        System.out.println("Ejercicio #1");
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una hilera de caracteres");
        String text = sc.nextLine();
        int numbersOfCharacters = text.length();
        System.out.println(text + "\n" + "Numero de caracteres: " + numbersOfCharacters + "\n");

        //Ejercicio #2
        System.out.println("Ejercicio #2");
        System.out.println("Ingrese una palabra");
        String word = sc.nextLine();
        int lastPosition = word.length() -1;
        char letterInLastPosition = word.charAt(lastPosition);
        char letterInFirtsPosition = word.charAt(0);
        System.out.println("Letra en la primera posicion: " + letterInFirtsPosition
                            + "\nLetra en la ultima posicion: " + letterInLastPosition + "\n");

        //Ejercicio #3
        System.out.println("Ejercicio #3");
        System.out.println("Ingrese el texto");
        String text1 = sc.nextLine();
        System.out.println("Ingrese el texto");
        String text2 = sc.nextLine();
        if(text1.equalsIgnoreCase(text2)){
            System.out.println("El texto es igual\n");
        }else{
            System.out.println("El texto es diferente\n");
        }

        //Ejercicio #4
        System.out.println("Ejercicio #4");
        System.out.println("Ingrese una frase");
        String text4 = sc.nextLine();
        String uppercaseText = text4.toUpperCase();
        String lowercaseText = text4.toLowerCase();
        System.out.println("Texto original: " + text4
                            + "\nTexto en mayúscula: " + uppercaseText
                            + "\nTexto en minúscula: " + lowercaseText + "\n");
        
        //Ejercicio #5
        System.out.println("Ejercicio #5");
        System.out.println("Ingrese una frase");
        String text5 = sc.nextLine();
        System.out.println("Ingrese una palabra");
        String word1 = sc.nextLine();
        boolean answer = text5.contains(word1);
        System.out.println("¿Contiene la palabra? " + answer + "\n");

        //Ejercicio #6
        System.out.println("Ejercicio #6");
        System.out.println("Ingrese el texto");
        String text6 = sc.nextLine();
        int counter = 0; 
        for (int i = 0; i < text6.length(); i++) {
            char vowel = text6.charAt(i);
            if(vowel == 'a' || vowel == 'e' || vowel == 'i' || vowel == 'o' || vowel == 'u'){
                counter++;
            }
        }
        System.out.println("El texto tiene " + counter + " vocales.\n");

        //Ejercicio #7
        System.out.println("Ejercicio #7");
        System.out.println("Ingrese una palabra");
        String word2 = sc.nextLine();
        String newWord = "";
        for (int i = word2.length() - 1; i >= 0; i--) {
            newWord += word2.charAt(i);
        }
        System.out.println("Palabra original: " + word2
                            + "\nPalabra al invertida: " + newWord + "\n");
        
        //Ejercicio #8
        System.out.println("Ejercicio #8"); 
        System.out.println("Ingrese la contraseña");
        String password = sc.nextLine();
        if(password.length() > 8 && !password.equals(password.toLowerCase())){
            System.out.println("Contraseña correcta");
        }else{
            System.out.println("Contraseña incorrecta");
        }
    }
}