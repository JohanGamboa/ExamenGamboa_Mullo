import java.util.PriorityQueue;

public class ColaTareas implements Comparable<ColaTareas> {
    private PriorityQueue<Tarea> cola;

    public ColaTareas() {
        this.cola = new PriorityQueue<>();
        cola.add(new Tarea(1, "Informe mensual", "administrativo", 1200, 9));
        cola.add(new Tarea(2, "Mantenimiento Sistema", "operativo", 800, 12));
        cola.add(new Tarea(3, "Capacitacion", "directivo", 600, 5));
        cola.add(new Tarea(4, "Auditoria interna", "administrativo", 1000, 11));
        cola.add(new Tarea(5, "Actualizacion Software", "operativo", 900, 10));
    }

    public boolean existeCodigo(int id){
        for(Tarea t:cola){
            if(t.getIdentificador() == id){
                return true;
            }
        }
        return false;
    }

    public boolean agregarTarea(Tarea tarea){
        if(existeCodigo(tarea.getIdentificador()))
            return false;
        return cola.add(tarea);
    }

    public String mostrarTareas(){
        StringBuilder sb = new StringBuilder();
        for(Tarea t:cola){
            sb.append(t.toString());
        }
        return sb.toString();
    }

    public String mostrarTareasPresupuestoAjustado(){
        StringBuilder sb = new StringBuilder();
        for(Tarea t:cola){
            double ajuste = t.getPresupuestoAjustado();
            sb.append(t.toString()).append("Presupuesto ajustado").append(ajuste).append("\n");

        }
        return sb.toString();
    }

    public double[] obtenerTotalesPorCategoria(String categoria){
        double totalOriginal =0;
        double totalAjustado = 0;
        for(Tarea t:cola){
            if(t.getCategoria().equalsIgnoreCase(categoria)){
                totalOriginal += t.getPresupuestoNecesario();
                totalAjustado += t.getPresupuestoAjustado();
            }
        }
        return new double[]{totalOriginal, totalAjustado};
    }

    public double SumaAjustado(){
        float suma = 0;
        for(Tarea t: cola){
            suma += t.getPresupuestoAjustado();
        }
        return suma;
    }

    public double SumaNe(){
        float suma = 0;
        for(Tarea t: cola){
            suma += t.getPresupuestoNecesario();
        }
        return suma;
    }

    public PriorityQueue<Tarea> getCola() {
        return cola;
    }

    @Override
    public int compareTo(ColaTareas otraCola) {
        return Integer.compare(this.cola.size(), otraCola.cola.size());
    }
}
