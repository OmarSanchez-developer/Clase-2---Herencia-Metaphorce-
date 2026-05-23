public class Perro extends Animal {

    //Atributos
    private String colorPelo;
    private String raza;
    private String tamano;

    //Constructor

    public Perro(String colorPelo, String raza, String tamano, String nombre, String especie) {
        //Llama constructor de la super clase = super
        super(nombre,especie);
        this.colorPelo = colorPelo;
        this.raza = raza;
        this.tamano = tamano;
    }

    //Metodos

    public String getColorPelo() {
        return colorPelo;
    }

    public void setColorPelo(String colorPelo) {
        this.colorPelo = colorPelo;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }


    @Override
    public void hacerRuido(){
        System.out.println("El perro esta ladrando");
    }

}
