public class Auto extends Vehiculo{
    protected int numeroPuertas;
    protected String tipoCombustible;
    


    //constructor;
    public Auto (String marca, String model, int year, double price, int numeroPuertas, String tipoCombustible){
        super(marca,model,year,price);
        this.numeroPuertas=numeroPuertas;
        this.tipoCombustible=tipoCombustible;
    }

    // metodos;
    public void tocarClaxon(){
        System.out.println("El auto "+ getMarca() + " toca el claxon");
    }
    public void mostrarPuertas(){
        System.out.println("Número de puertas "+ this.numeroPuertas);
        
    }
}
