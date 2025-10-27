package bibliotecaRespaldo;

import javax.swing.table.DefaultTableModel;

// Clase principal que gestiona la interacción entre la lógica y la interfaz de usuario
public class gestor {

    // Instancia responsable de manejar operaciones de base de datos MySQL
    MySQL mysql = new MySQL();

    // Método de entrada principal del programa, inicializa y muestra la ventana de inicio de sesión
    public static void main(String[] args) {
        vtnInicioSesion vt1 = new vtnInicioSesion();
        vt1.setVisible(true);
    }

    // Llama al método listar en MySQL para cargar datos de libros en el modelo de la tabla
    public void listarLibros(DefaultTableModel modelo) {
        mysql.listar(modelo);
    }

    // Crea y muestra la ventana para agregar nuevos libros
    public void mostrarAlta() {
        vtnAlta vtA = new vtnAlta();
        vtA.setVisible(true);
    }

    // (Método reservado para mostrar ventana de baja de libros, actualmente sin implementación)
    public void mostrarBaja() {
        // pendiente de implementación
    }

    // Instancia y despliega la ventana para editar datos de un libro específico, pasando todos los valores necesarios
    public void mostrarEditar(String isbn, String nombre, String autor, String editorial, int ejemplares,
                             String repetido, String estado, String donado, String genero, DefaultTableModel modelo, int fila) {
        vtnEditar vtE = new vtnEditar(isbn, nombre, autor, editorial, ejemplares, repetido, estado, donado, genero,
                                      this, modelo, fila);
        vtE.setVisible(true);
    }

    // Muestra la ventana de instrucciones o ayuda al usuario
    public void mostrarInstrucciones() {
        vtnInstru vtI = new vtnInstru();
        vtI.setVisible(true);
    }

    // Abre la ventana para gestionar préstamos vinculados a Ceibal
    public void mostrarPrestamo() {
        vtnCeibal vtC = new vtnCeibal();
        vtC.setVisible(true);
    }

    // Despliega la ventana que lista préstamos realizados
    public void mostrarPrestamosEchos() {
        vtnPrestamosEchos vtP = new vtnPrestamosEchos();
        vtP.setVisible(true);
    }

    // Muestra opciones relacionadas con la gestión de préstamos
    public void mostrarOpcionesPrestamos() {
        vtnOpcionesPrestamos vtPre = new vtnOpcionesPrestamos();
        vtPre.setVisible(true);
    }

    // Elimina un préstamo en la base de datos según isbn y cédula de identidad
    public void borrarPrestamo(String isbn, String ci) {
        mysql.borrarPrestamo(isbn, ci);
    }

    // Actualiza la información de un préstamo existente en la base de datos
    public void editarPrestamo(String isbn, String ci, String tipo, String fecha, String apellido, String finPrestamo, String nombre) {
        mysql.editarPrestamo(isbn, nombre, apellido, ci, fecha, finPrestamo, tipo);
    }

    // Abre la ventana principal de la aplicación
    public void mostrarPrincipal() {
        vtnPrincipal vt1 = new vtnPrincipal();
        vt1.setVisible(true);
    }

    // Registra un nuevo libro en la base de datos con los parámetros especificados
    public void registrarLibro(String isbn, String nombre, String autor, String editorial, int ejemplares,
                              String repetido, String estado, String donado, String genero) {
        mysql.registrarLibro(isbn, nombre, autor, editorial, ejemplares, repetido, estado, donado, genero);
    }

    // Elimina un libro de la base de datos usando el ISBN
    public void borrarLibro(String isbn) {
        mysql.borrarLibro(isbn);
    }

    // Modifica los datos de un libro existente según parámetros
    public void editarLibro(String isbn, String nombre, String autor, String editorial, int ejemplares,
                           String nuevoRepetido, String estado, String nuevoDonado, String genero) {
        mysql.editarLibro(isbn, nombre, autor, editorial, ejemplares, nuevoRepetido, estado, nuevoDonado, genero);
    }

    // Registra un nuevo préstamo en la base de datos con todos los datos asociados
    public void registrarPrestamo(String isbn, String nombre, String apellido, String cedula, String fecha, String finPrestamo, String tipo) {
        mysql.registrarPrestamo(isbn, nombre, apellido, cedula, fecha, finPrestamo, tipo);
    }

    // Consulta y muestra todos los préstamos en el modelo de la tabla
    public void listarPrestamos(DefaultTableModel modelo) {
        mysql.listarPrestamos(modelo);
    }

    // **************************** MANEJO DE PERSONAS ****************************

    // Consulta todas las personas registradas y las añade al modelo de la tabla
    public void listarPersonas(DefaultTableModel modelo) {
        mysql.listarPersonas(modelo);
    }

    // Registra una nueva persona en la base de datos
    public void registrarPersona(String tipo, String ci, String nombreApellido, String telefono, String direccion) {
        mysql.registrarPersona(tipo, ci, nombreApellido, telefono, direccion);
    }

    // Elimina una persona según su cédula de identidad
    public void borrarPersona(String ci) {
        mysql.borrarPersona(ci);
    }

    // Edita los datos de una persona existente en la base
    public void editarPersona(String ci, String nombreApellido, String telefono, String direccion) {
        mysql.editarPersona(ci, nombreApellido, telefono, direccion);
    }

    // Muestra la ventana listando personas registradas en el sistema
    public void mostrarPersonasRegistradas() {
        vtnPersonasRegistradas ventana = new vtnPersonasRegistradas();
        ventana.setVisible(true);
    }

    // Abre la ventana para registrar una nueva persona, pasando el contexto gestor
    public void mostrarAltaPersona() {
        vtnAltaPersona ventana = new vtnAltaPersona(this);
        ventana.setVisible(true);
    }

    // Busca y retorna una persona según su cédula de identidad en la base de datos
    public Persona buscarPersonaPorCI(String ci) {
        return mysql.buscarPersonaPorCI(ci);
    }

}
