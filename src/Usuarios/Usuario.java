package Usuarios;

public class Usuario {
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String hobbies;
    private String genero;
    private String educacion;
    private String perfil;

    public Usuario(String nombres, String apellidos, String email, String telefono, String hobbies, String genero, String educacion, String perfil) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.hobbies = hobbies;
        this.genero = genero;
        this.educacion = educacion;
        this.perfil = perfil;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", hobbies='" + hobbies + '\'' +
                ", genero='" + genero + '\'' +
                ", educacion='" + educacion + '\'' +
                ", perfil='" + perfil + '\'' +
                '}';
    }
}
