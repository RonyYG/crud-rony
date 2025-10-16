package pe.edu.vallegrande.tablemodel;

import pe.edu.vallegrande.model.Usuario;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class UsuarioTableModel extends AbstractTableModel {

    private List<Usuario> usuarios;
    private final String[] columnas = {
            "ID", "Nombre", "Apellido", "DNI", "Fecha Nac.", "Sexo",
            "Dirección", "Teléfono", "Correo", "Rol", "Fecha Ingreso", "Activo"
    };

    // Constructor
    public UsuarioTableModel(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public int getRowCount() {
        return usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuario u = usuarios.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.getId();
            case 1 -> u.getNombre();
            case 2 -> u.getApellido();
            case 3 -> u.getDni();
            case 4 -> u.getFechaNacimiento();
            case 5 -> u.getSexo();
            case 6 -> u.getDireccion();
            case 7 -> u.getTelefono();
            case 8 -> u.getCorreo();
            case 9 -> u.getRol();
            case 10 -> u.getFechaIngreso();
            case 11 -> u.isActivo();
            default -> null;
        };
    }

    // ✅ MÉTODO para actualizar los datos de la tabla
    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
        fireTableDataChanged(); // Notifica al JTable que se actualizó la data
    }

    // ✅ MÉTODO para obtener un usuario según la fila seleccionada
    public Usuario getUsuarioAt(int fila) {
        if (fila >= 0 && fila < usuarios.size()) {
            return usuarios.get(fila);
        } else {
            return null;
        }
    }
}
