//Iker Salvatore Aka Ikerssj
public class Main {
    public static void main (String[]args){

      PedirDatos pd = new PedirDatos();
      int opcion;
    
    
      do {
        System.out.println("-------------------");
        System.out.println(" 1. Crear auto" +" 2. Crear Camion"+" 3. Mostrar total "+ " 4. Salir");
        opcion=pd.pedirInt(" Elige lo que deseas hacer");
        

        switch(opcion){
            case 1:
                String marca = pd.pedirString("Marca " );
                String modelo = pd.pedirString("Modelo ");
                int year = pd.pedirInt("Año ");
                double price= pd.pedirDouble("Precio ");
                int puertas = pd.pedirInt("Puertas ");
                String combustible= pd.pedirString("Tipo combustible ");
                System.out.println("----------------");

                Auto a1 = new Auto(marca, modelo, year, price, puertas, combustible);
                a1.mostrarInfo();
                a1.encender();
                a1.aplicarDescuento();
                a1.tocarClaxon();
                a1.mostrarPuertas();
                break;

            case 2:
                marca = pd.pedirString("Marca " );
                modelo = pd.pedirString("Modelo ");
                year = pd.pedirInt("Año ");
                price= pd.pedirDouble("Precio ");
                int ejes=pd.pedirInt("Ejes ");
                int capacidad=pd.pedirInt("Capacidad ");
                System.out.println("----------------");

                Camion c1= new Camion(marca, modelo, year, price, capacidad, ejes);
                c1.mostrarInfo();
                c1.cargarMercancia();
                c1.mostrarCapacidad();
                
                break;

            case 3:
                System.out.println("Mostrar vehiculos creados: "+ Vehiculo.totalVehiculos);

            case 4: 
            break;

            default:
            System.out.println("Invalido");
            break;
        }
      } while (opcion != 4);
    }
}