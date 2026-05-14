package POO;

public class Estudiante {
    //ATRIBUTOS
    String nombre;
    int edad;
    double notaFinal;

    //CONSTRUCTOR
    public Estudiante (String nombre, int edad, double notaFinal) {
        this.nombre =nombre;
        this.edad = edad;   
        this.notaFinal = notaFinal;
    }

    //Metodo toString()
    public String toString(){

        return "Nombre: "+ nombre+"Edad: "+ edad + " Nota Final: " + notaFinal;
    }

    //Metodo obtenerCondicion()
    public String obtenerCondicion(){

        if (notaFinal <6){
            return "Reprobado";
        } else if (notaFinal >=6 && notaFinal<=8){
            return "Regular";
        }else {
            return "Aprobado";}
        }
}
