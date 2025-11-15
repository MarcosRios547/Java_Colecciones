public class Curso {

    private String codigo;
    private String nombre;
    Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public void setProfesor(Profesor p) {

        if (this.profesor != null) {
            this.profesor.getCursos().remove(this);
        }

        this.profesor = p;

        if (p != null && !p.getCursos().contains(this)) {
            p.getCursos().add(this);
        }
    }

    public void mostrarInfo() {
        System.out.println(codigo + " - " + nombre +
                " | Profesor: " + (profesor == null ? "Sin asignar" : profesor.getId()));
    }

    public String getCodigo() { return codigo; }

    public String getNombre() { return nombre; }
}
