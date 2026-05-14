package POO;

public class main {
    public static void main(String[] args){
        //CREAR OBJETOS
        Estudiante e1= new Estudiante("Evelyn Neiff ",22 , 9.5);
        Estudiante e2= new Estudiante("Juan Perez ", 19 ,  5.5);
        Estudiante e3= new Estudiante("Maria Gomez ", 20 ,  7.0);

//Mostrar datos de los estudiantes
        System.out.println(e1);
        System.out.print("Condición: "+e1.obtenerCondicion());
        System.out.println("- - - - - - ");

        System.out.println(e2);
        System.out.print("Condición: "+e2.obtenerCondicion());
        System.out.println("- - - - - - ");

        System.out.println(e3);
        System.out.print("Condición: "+e3.obtenerCondicion());
    }
}
