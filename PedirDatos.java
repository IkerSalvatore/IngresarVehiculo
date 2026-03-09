import java.util.Scanner;
public class PedirDatos {
    Scanner leer = new Scanner(System.in);

    public String pedirString(String mensaje){
        System.out.println(mensaje + "");
        String num=leer.nextLine();

        return num;
    }

    public int pedirInt(String mensaje){
        System.out.println(mensaje + "");
        int num=leer.nextInt();
        leer.nextLine();
        return num;
    }

    public double pedirDouble(String mensaje){
        System.out.println(mensaje + "");
        double num=leer.nextDouble();
        leer.nextLine();
        return num;
    }

    
}