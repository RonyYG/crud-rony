package pe.edu.vallegrande.model;

import java.time.LocalDate;

public class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private String dni;
    private LocalDate fechaNacimiento;
    private String sexo;
    private String direccion;
    private String telefono;
    private String correo;
    private String password;
    private String rol;
    private LocalDate fechaIngreso;
    private boolean activo;

    // Constructor completo (acepta LocalDate)
    public Usuario(int id, String nombre, String apellido, String dni,
                   LocalDate fechaNacimiento, String sexo, String direccion,
                   String telefono, String correo, String password, String rol,
                   LocalDate fechaIngreso, boolean activo) {
        this.id = id;
        this.nombre = nombre != null ? nombre : "";
        this.apellido = apellido != null ? apellido : "";
        this.dni = dni != null ? dni : "";
        this.fechaNacimiento = fechaNacimiento != null ? fechaNacimiento : LocalDate.of(2000,1,1);
        this.sexo = sexo != null ? sexo : "";
        this.direccion = direccion != null ? direccion : "";
        this.telefono = telefono != null ? telefono : "";
        this.correo = correo != null ? correo : "";
        this.password = password != null ? password : "";
        this.rol = rol != null ? rol : "";
        this.fechaIngreso = fechaIngreso != null ? fechaIngreso : LocalDate.now();
        this.activo = activo;
    }

    // Constructor vacío
    public Usuario() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
