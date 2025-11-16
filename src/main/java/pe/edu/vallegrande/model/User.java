package pe.edu.vallegrande.model;

public class User {

    private Long id;
    private String nombreCompleto;
    private String dni;
    private String correoElectronico;
    private String telefono;
    private String rol;
    private String password;
    private String fechaCreacion;

    // 🔹 Constructor vacío
    public User() {}

    // 🔹 Constructor para registro de usuario
    public User(String nombreCompleto, String dni, String correoElectronico,
                String telefono, String rol, String password) {
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.rol = rol;
        this.password = password;
    }

    // 🔹 Constructor completo con ID y fecha
    public User(Long id, String nombreCompleto, String dni, String correoElectronico,
                String telefono, String rol, String password, String fechaCreacion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.rol = rol;
        this.password = password;
        this.fechaCreacion = fechaCreacion;
    }

    // 🔹 Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rol + ")";
    }
}
