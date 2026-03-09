public class Camion extends Vehiculo{
    //atributos;
    protected int capacidadCarga;
    protected int numeroEjes;


    //cosntructor;
    public Camion(String marca, String model, int year, double price, int capacidadCarga, int numeroEjes){
        super(marca,model,year,price);
        this.capacidadCarga=capacidadCarga;
        this.numeroEjes=numeroEjes;
    }
    //metodos;
    public void cargarMercancia(){
        System.out.println("El camión "+getMarca()+" está cargando mercancía");

    }
    public void mostrarCapacidad(){
        System.out.println("Capacidad de Carga "+this.capacidadCarga);
        
    }
    
}
