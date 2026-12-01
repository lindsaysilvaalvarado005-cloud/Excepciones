package ec.edu.epn.biblioteca;

public class Persona {
    private String nombre;
    private int edad;
    private boolean vivo;
    public Persona(int edad) {

        setEdad(edad);

    }


    public void setEdad(int edad){
        if(edad<0 || edad>120){
            throw new EdadInvalidaException("La edad debe estar entre 0 a 120");

        }
        this.edad=edad;
    }

    public int getEdad(){
        return edad;
    }


}
