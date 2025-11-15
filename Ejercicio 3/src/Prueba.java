public class Prueba {

    public static void main(String[] args) {

        Universidad u = new Universidad("UNER");

        Profesor p1 = new Profesor("P1", "Carlos Lopez", "Matematica");
        Profesor p2 = new Profesor("P2", "Ana Torres", "Programacion");
        Profesor p3 = new Profesor("P3", "Mario Ruiz", "Historia");

        Curso c1 = new Curso("C101", "algebra");
        Curso c2 = new Curso("C102", "Programacion I");
        Curso c3 = new Curso("C103", "Historia I");
        Curso c4 = new Curso("C104", "Sistemas");
        Curso c5 = new Curso("C105", "Bases de Datos");

        u.agregarProfesor(p1);
        u.agregarProfesor(p2);
        u.agregarProfesor(p3);

        u.agregarCurso(c1);
        u.agregarCurso(c2);
        u.agregarCurso(c3);
        u.agregarCurso(c4);
        u.agregarCurso(c5);

        System.out.println("\n=== ASIGNAR PROFESORES A CURSOS ===");
        u.asignarProfesorACurso("C101", "P1");
        u.asignarProfesorACurso("C102", "P2");
        u.asignarProfesorACurso("C103", "P3");

        System.out.println("\n=== LISTA DE CURSOS ===");
        u.listarCursos();

        System.out.println("\n=== LISTA DE PROFESORES ===");
        u.listarProfesores();

        System.out.println("\n=== CAMBIAR PROFESOR DE C104 ===");
        u.asignarProfesorACurso("C104", "P2");
        u.listarCursos();

        System.out.println("\n=== ELIMINAR CURSO C103 ===");
        u.eliminarCurso("C103");
        u.listarCursos();

        System.out.println("\n=== ELIMINAR PROFESOR P1 ===");
        u.eliminarProfesor("P1");
        u.listarProfesores();
        u.listarCursos();

        System.out.println("\n=== REPORTE FINAL ===");
        u.listarProfesores();
        System.out.println("\n=== CURSOS ===");
        u.listarCursos();
    }
}