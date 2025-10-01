
package Modelo;

public class Persona {

String nombre;
int edad;
String cedula;
String email;
String correo;

//CONSTRUCTOR

    public Persona(String nombre, int edad, String cedula, String email, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
        this.email = email;
        this.correo = correo;
    }


    //ENCAPSULAMIENTO

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    

    }




