package modelo;

public class Alumno {

    private String matricula;
    private String nombre;
    private int edad;
    private String especialidad;
    private int idEmpresa; 
    private String nombreEmpresa; 


    public Alumno() {
    }


    public Alumno(String matricula, String nombre, int edad, String especialidad, int idEmpresa) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.edad = edad;
        this.especialidad = especialidad;
        this.idEmpresa = idEmpresa;
    }


    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getIdEmpresa() { return idEmpresa; }
    public void setIdEmpresa(int idEmpresa) { this.idEmpresa = idEmpresa; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }
}