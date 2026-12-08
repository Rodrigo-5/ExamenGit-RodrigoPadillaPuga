package grupos;

public class Tarea {
	private String titulo;
    private boolean completada;

    public Tarea(String titulo) {
        this.titulo = titulo;
        this.completada = false;
    }
    public void marcarCompletada() {
        this.completada = true;
    }
    public void mostrarInfo() {


    	String estado = completada ? "Completada" : " Estado: Pendiente";

        System.out.println("Tarea: " + titulo + " - " + estado);
    }
}