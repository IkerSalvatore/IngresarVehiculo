public class Vehiculo {
    
    
    //atributos;
    private String marca;
    private String model;
    private int year;
    private int price;
    static int totalVehiculos;


    //constructor vacio;
    public Vehiculo(){        
    }
    //constructor con parametros;
    public Vehiculo(String marca, String model, int year, int price){
        this.marca=marca;
        this.model=model;
        this.year=year;
        this.price=price;
    }
    //metodos;
    public void mostrarInfo(){
        System.out.println("Marca "+this.marca);
        System.out.println("Model "+this.model);
        System.out.println("Año "+this.year);
        System.out.println("Precio "+this.price);
    }

    public void encender(){
        System.out.println("El vehiculo "+this.marca+" ha sido encendido");
    }

    public void aplicarDescuento(){
        
    }
    
    //sets;
    public void setMarca(){
        this.marca=marca;
    }

    public void setModel(){
        this.model=model;
    }
    public void setYear(){
        this.year=year;
    }
    public void setPrice(){
        this.price=price;
    }
    
    //gets;
    public String getMarca(){
        return this.marca;
    }
    public String getModel(){
        return this.model;
    }
    public int getYear(){
        return this.year;
    }
    public int getPrice(){
        return this.price;
    }

    
}
