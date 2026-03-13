import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma letra: ");
        char letra = sc.next().toLowerCase().charAt(0);

        if(Character.isLetter(letra)){
            if(Vogal(letra)){
                System.out.println(" ' " + letra + " ' é uma vogal." );
            }else {
                System.out.println(" ' " +  letra +" ' é consoante.");
            }
        }else {
            System.out.println(" ' " + letra + " ' não é uma letra.");
        }


    }
    public static boolean Vogal(char c) {
        return "aeiou".indexOf(c) != -1;
    }
}
