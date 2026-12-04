package logicPackage;

public class ProcesarDatos {

    private String nombres;
    private String apellidos;
    private int matricula;
    private int cuatrimestreCursado;

  
    public void capturarDatos(String nombres, String apellidos, int matricula, int cuatrimestre) {
        this.setNombres(nombres);
        this.setApellidos(apellidos);
        this.setMatricula(matricula);
        this.setCuatrimestreCursado(cuatrimestre);
    }

      public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getMatricula() {
        return matricula;
    }

    public int getCuatrimestreCursado() {
        return cuatrimestreCursado;
    }

    
   
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setCuatrimestreCursado(int cuatrimestreCursado) {
        this.cuatrimestreCursado = cuatrimestreCursado;
    }

    
    
    
    public String presentarDatos() {
        return "\nNombres: " + nombres
                + "\nApellidos: " + apellidos
                + "\nMatricula: " + matricula
                + "\nCuatrimestres Cursados: " + cuatrimestreCursado;

    }

}

