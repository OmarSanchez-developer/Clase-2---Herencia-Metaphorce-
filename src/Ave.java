public class Ave extends Animal {


    //Atributos
    private String color;
    private String formaPico;

    //Constructor

    public Ave(String nombre, String especie, String formaPico, String color) {
        super(nombre, especie);
        this.formaPico = formaPico;
        this.color = color;
    }

    public Ave(String nombre, String especie) {
        super(nombre, especie);
    }

    //Métodos

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFormaPico() {
        return formaPico;
    }

    public void setFormaPico(String formaPico) {
        this.formaPico = formaPico;
    }

    public void hacerRuido(){
         System.out.println("El ave esta cantando");
     }
}
