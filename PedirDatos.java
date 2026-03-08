import java.util.Scanner;
public class PedirDatos {
    Scanner leer = new Scanner(System.in);

    public String pedirString(String mensaje){
        System.out.println(mensaje + "");
        return leer.nextLine();
    }

    public int pedirInt(String mensaje){
        System.out.println(mensaje + "");
        return leer.nextInt();
    }

    public double pedirDouble(String mensaje){
        System.out.println(mensaje + "");
        return leer.nextDouble();
    }

    
}