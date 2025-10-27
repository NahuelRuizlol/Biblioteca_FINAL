package bibliotecaRespaldo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

// Clase dedicada a gestionar el acceso y manipulación de la base de datos MySQL para la biblioteca
public class MySQL {

    // Configuración de credenciales de conexión
    // Local (desarrollo)
    private final String URL = "jdbc:mysql://localhost/biblioteca?useSSL=false";
    private final String USR = "root";
    private final String USS = ""; // contraseña local vacía

    // Retorna una conexión abierta y lista para operar con la base de datos, usando JDBC
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USR, USS);
    }

    // Obtiene y carga todos los libros de la base de datos en el modelo visual
    public void listar(DefaultTableModel modelo) {
        modelo.setRowCount(0); // Inicializa la tabla visual eliminando filas previas
        String sentencia = "SELECT * FROM libros";
        try (
            Connection conexion = getConnection();
            PreparedStatement declaracionSQL = conexion.prepareStatement(sentencia);
            ResultSet rs = declaracionSQL.executeQuery()
        ) {
            while (rs.next()) {
                // Obtiene los datos de cada columna del registro actual
                Object[] fila = {
                    rs.getString("ISBN"),
                    rs.getString("nombre"),
                    rs.getString("autor"),
                    rs.getString("editorial"),
                    rs.getInt("ejemplares"),
                    rs.getString("repetido"),
                    rs.getString("estado"),
                    rs.getString("donado"),
                    rs.getString("genero")
                };
                modelo.addRow(fila); // Agrega la fila al modelo de tabla
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error " + e);
        }
    }

    // Inserta un nuevo libro en la base de datos con los datos de todos los campos
    public void registrarLibro(String isbn, String nombre, String autor, String editorial, int ejemplares,
                              String repetido, String estado, String donado, String genero) {
        String sql = "INSERT INTO libros (ISBN, nombre, autor, editorial, ejemplares, repetido, estado, donado, genero) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.setString(2, nombre);
            ps.setString(3, autor);
            ps.setString(4, editorial);
            ps.setInt(5, ejemplares);
            ps.setString(6, repetido);
            ps.setString(7, estado);
            ps.setString(8, donado);
            ps.setString(9, genero);
            ps.executeUpdate(); // Ejecuta la inserción en la base
            JOptionPane.showMessageDialog(null, "Libro registrado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar libro: " + e.getMessage());
        }
    }

    // Elimina un libro de la base usando el ISBN como clave
    public void borrarLibro(String isbn) {
        String sentencia = "DELETE FROM libros WHERE ISBN = ?";
        try (Connection conexion = getConnection(); PreparedStatement declaracionSQL = conexion.prepareStatement(sentencia)) {
            declaracionSQL.setString(1, isbn);
            declaracionSQL.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error " + e);
        }
    }

    // Actualiza los campos de un libro identificado por su ISBN, usando los nuevos valores dados
    public void editarLibro(String isbn, String nombre, String autor, String editorial, int ejemplares, String nuevoRepetido, String estado, String nuevoDonado, String genero) {
        String sentencia = "UPDATE libros SET nombre = ?, autor = ?, editorial = ?, ejemplares = ?, repetido = ?, estado = ?, donado = ?, genero = ? WHERE ISBN = ?";
        try (Connection conexion = getConnection(); PreparedStatement declaracionSQL = conexion.prepareStatement(sentencia)) {
            declaracionSQL.setString(1, nombre);
            declaracionSQL.setString(2, autor);
            declaracionSQL.setString(3, editorial);
            declaracionSQL.setInt(4, ejemplares);
            declaracionSQL.setString(5, nuevoRepetido);
            declaracionSQL.setString(6, estado);
            declaracionSQL.setString(7, nuevoDonado);
            declaracionSQL.setString(8, genero);
            declaracionSQL.setString(9, isbn);
            declaracionSQL.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error " + e);
        }
    }

    //------------- PRÉSTAMOS -------------

    // Inserta un nuevo registro de préstamo en la base, con fechas como tipo DATE
    public void registrarPrestamo(String isbn, String nombre, String apellido, String cedula, String fecha,
                                 String finPrestamo, String tipo) {
        String sql = "INSERT INTO prestamos (ISBN, CI, Fecha, FinPrestamo, Nombre, Apellido, Tipo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.setString(2, cedula);
            ps.setDate(3, java.sql.Date.valueOf(fecha)); // fecha inicio
            ps.setDate(4, java.sql.Date.valueOf(finPrestamo)); // fecha de devolución
            ps.setString(5, nombre);
            ps.setString(6, apellido);
            ps.setString(7, tipo);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar préstamo: " + e.getMessage());
        }
    }

    // Carga todos los préstamos existentes y los agrega al modelo de tabla
    public void listarPrestamos(DefaultTableModel modelo) {
        modelo.setRowCount(0); // Reinicia la tabla antes de cargar nuevos datos
        String sql = "SELECT * FROM prestamos";
        try (Connection conexion = getConnection(); PreparedStatement pst = conexion.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Object[] fila = new Object[] {
                    rs.getString("Tipo"),
                    rs.getString("CI"),
                    rs.getString("Nombre") + " " + rs.getString("Apellido"),
                    rs.getString("ISBN"),
                    rs.getString("Fecha"),
                    rs.getString("FinPrestamo")
                };
                modelo.addRow(fila);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error listando préstamos\n" + e.getMessage());
        }
    }

    // Elimina un préstamo según el ISBN y la cédula del usuario
    public void borrarPrestamo(String isbn, String ci) {
        String sql = "DELETE FROM prestamos WHERE ISBN = ? AND CI = ?";
        try (Connection conexion = getConnection(); PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, isbn);
            pst.setString(2, ci);
            pst.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error borrando préstamo\n" + e.getMessage());
        }
    }

    // Actualiza los datos de un préstamo específico, usando las claves ISBN y CI
    public void editarPrestamo(String isbn, String ci, String tipo, String fecha, String finPrestamo, String nombre, String apellido) {
        String sql = "UPDATE prestamos SET Tipo = ?, Fecha = ?, FinPrestamo = ?, Nombre = ?, Apellido = ? WHERE ISBN = ? AND CI = ?";
        try (Connection conexion = getConnection(); PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, tipo);
            pst.setString(2, fecha);
            pst.setString(3, finPrestamo);
            pst.setString(4, nombre);
            pst.setString(5, apellido);
            pst.setString(6, isbn);
            pst.setString(7, ci);
            pst.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error editando préstamo\n" + e.getMessage());
        }
    }




    //------------ PERSONAS ------------

    // Recupera y lista todas las personas de la base en el modelo de la tabla visual
    public void listarPersonas(DefaultTableModel modelo) {
        String sql = "SELECT Tipo, CI, NombreApellido, Telefono, Direccion FROM personas";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getString("Tipo");
                fila[1] = rs.getString("CI");
                fila[2] = rs.getString("NombreApellido");
                fila[3] = rs.getString("Telefono");
                fila[4] = rs.getString("Direccion");
                modelo.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error listando personas: " + e.getMessage());
        }
    }

    // Inserta una nueva persona en la base de datos con todos los campos indicados
    public void registrarPersona(String tipo, String ci, String nombreApellido, String telefono, String direccion) {
        String sql = "INSERT INTO personas (Tipo, CI, NombreApellido, Telefono, Direccion) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, tipo);
            pst.setString(2, ci);
            pst.setString(3, nombreApellido);
            pst.setString(4, telefono);
            pst.setString(5, direccion);
            pst.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error registrando persona: " + e.getMessage());
        }
    }

    // Elimina de la base una persona según su CI (cédula)
    public void borrarPersona(String ci) {
        String sql = "DELETE FROM personas WHERE CI = ?";
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, ci);
            pst.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error borrando persona: " + e.getMessage());
        }
    }

    // Actualiza los datos personales de una persona (nombre, teléfono, dirección) según CI
    public void editarPersona(String ci, String nombreApellido, String telefono, String direccion) {
        String sql = "UPDATE personas SET NombreApellido = ?, Telefono = ?, Direccion = ? WHERE CI = ?";
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, nombreApellido);
            pst.setString(2, telefono);
            pst.setString(3, direccion);
            pst.setString(4, ci);
            pst.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error editando persona: " + e.getMessage());
        }
    }

    // Busca una persona por su CI y retorna un objeto Persona con nombre y apellido separados
    public Persona buscarPersonaPorCI(String ci) {
        String sql = "SELECT NombreApellido FROM personas WHERE CI = ?";
        try (Connection conexion = getConnection(); PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, ci);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                String nombreCompleto = rs.getString("NombreApellido");
                String[] partes = nombreCompleto.split(" ", 2); // divide solo en el primer espacio
                String nombre = partes.length > 0 ? partes[0] : "";
                String apellido = partes.length > 1 ? partes[1] : "";
                return new Persona(nombre, apellido);
            } else {
                return null; // no existe esa persona registrada
            }
        } catch (Exception e) {
            return null; // error en búsqueda
        }
    }

}
