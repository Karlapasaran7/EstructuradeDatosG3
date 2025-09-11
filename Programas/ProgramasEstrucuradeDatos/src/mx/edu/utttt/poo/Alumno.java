package mx.edu.utttt.poo;

public class Alumno  {
   //  Variables de instancia
    private String nombre ;
   private int edad;
    private char sexo;
   private boolean activo;
    private double promedio;

    //Contructor vacio
    public Alumno(){
        this.nombre= "Sin nombre";
        this.edad= 17;
        this.sexo= 'x';
        this.activo=false;
        this.promedio= 0.0;
    }

    //Construcutor que recive parametros
    public Alumno (String nombre, int edad, char sexo, boolean activo, double promedio) {
        this.nombre = nombre;
        this.edad = edad>17 && edad<=50 ? edad:17;//Operador ternario
        this.sexo = sexo=='h' || sexo== 'H'?sexo:'h';
        this.activo = activo;
        this.promedio=promedio>=0.0 &&promedio <=10?promedio:0.0;


    }
    //Metodo mutador set
    public void  setNombre(String nombre) {
       this.nombre = nombre;
    }
    //Metodo accesor
    public String getNombre (){
        return this.nombre;
    }
    public void setEdad (int edad){
        this.edad=edad;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "\nAlumno{" +
                "\nnombre='" + nombre + '\'' +
                "\n edad=" + edad +
                "\n sexo='" + sexo + '\'' +
                "\n activo=" + activo +
                "\n promedio=" + promedio +
                '}';
    }
}
