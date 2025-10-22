public class Tarea implements Comparable<Tarea>{
    private int identificador;
    private String nombre;
    private String categoria;
    private float presupuestoNecesario;
    private int prioridad;

    public Tarea(int identificador, String nombre, String categoria, float presupuestoNecesario, int prioridad) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.categoria = categoria;
        this.presupuestoNecesario = presupuestoNecesario;
        this.prioridad = prioridad;
    }

    public Tarea(){
        this.identificador = 0;
        this.nombre = " ";
        this.categoria = "Administrativa";
        this.presupuestoNecesario = 0;
        this.prioridad = 1;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public float getPresupuestoNecesario() {
        return presupuestoNecesario;
    }



    public void setPresupuestoNecesario(float presupuestoNecesario) {
        this.presupuestoNecesario = presupuestoNecesario;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public double getPresupuestoAjustado(){
       double nuevo = presupuestoNecesario;
       switch(categoria.toLowerCase()){
           case "administrativa":
               nuevo *= 0.9;
               break;
           case "directiva":
               nuevo *= 0.8;
               break;
           case "operativa":
               nuevo *= 0.95;
       }
       return nuevo;
    }

    @Override
    public String toString() {
        return "Tarea" +
                " identificador: " + identificador +
                ", nombre: " + nombre +
                ", categoria: " + categoria +
                ", presupuestoNecesario: " + presupuestoNecesario +
                ", prioridad: " + prioridad + "\n";
    }


    @Override
    public int compareTo(Tarea o) {
        if(this.prioridad<o.prioridad){
            return 1;
        }else{
            return -1;
        }
    }
}
