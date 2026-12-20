//Sistema Escolar v: 1.0, Desarrollador CuzDev
/*Github
    https://github.com/Cuz-Dev
*/
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class Herramientas
{
    Scanner entrada = new Scanner(System.in);
    public static void limpiarPantalla()
    {
        String sistema = System.getProperty("os.name").toLowerCase();
        try{
            if(sistema.contains("win")){
                new ProcessBuilder("cmd","/c","cls")
                    .inheritIO()
                    .start()
                    .waitFor();
            }
            else{
                new ProcessBuilder("clear")
                    .inheritIO()
                    .start()
                    .waitFor();
            }
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
        }
    }
    public static String letraMayuscula(String cadena)
    {
        String cadenaNueva = cadena.substring(0,1).toUpperCase()+cadena.substring(1).toLowerCase();
        return cadenaNueva;
    }
    public void pausa()
    {
        System.out.println("PRESIONE ENTER PARA CONTINUAR");
        String cadena = entrada.nextLine();
        System.out.println(cadena);
    }
    public static void separador()
    {
        String separador = "=";
        for(int i=0;i<40;i++){
            separador+="=";
        }
        System.out.println(separador);
    }
}

class EntradaUsuario
{
    Scanner entradaCadena = new Scanner(System.in);
    Scanner entradaEntero = new Scanner(System.in);
    Scanner entradaDecimal = new Scanner(System.in);
    Herramientas h = new Herramientas();
    protected boolean encontrado;
    String[] grados = {
        "601","602"
        ,"603","701"
        ,"702","703"
        ,"801","802"
        ,"901","902"
        ,"1001","1001"
        ,"1101","1102"
    };
    String[] materiasEnSistema = {
        "matematicas","fisicaMateria",
        "filosofia","educacionFisica",
        "ingles","religion",
        "etica","sociales",
        "castellano","constitucion",
        "tecnologia","cienciasNaturales",
        "psicologia"
    };
    public String pedirOpcion()
    {
        String opcion = entradaCadena.nextLine();
        return opcion;
    }
    public int pedirIdEstudiante()
    {
        System.out.println("Id Estudiante: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdAcudiente()
    {
        System.out.println("Id Acudiente: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdDocente()
    {
        System.out.println("Id Docente: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdDirectivo(){
        System.out.println("Id Directivo: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdSolicitud()
    {
        System.out.println("Id Solicitud: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdRespuesta()
    {
        System.out.println("Id Respuesta: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdSeguimiento()
    {
        System.out.println("Id Seguimiento: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public int pedirIdServicio()
    {
        System.out.print("Id Servicio: ");
        int id = entradaEntero.nextInt();
        return id;
    }
    public String pedirNombres()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Nombres: ");
        String nombre = entradaCadena.nextLine();
        nombre = Herramientas.letraMayuscula(nombre);
        return nombre;
    }
    public String pedirApellidos()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Apellidos");
        String apellidos = entradaCadena.nextLine();
        apellidos = Herramientas.letraMayuscula(apellidos);
        return apellidos;
    }
    public int pedirEdad()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Edad: ");
        int edad = entradaEntero.nextInt();
        return edad;
    }
    public String pedirDocumento()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Documento: ");
        String documento = entradaCadena.nextLine();
        return documento;
    }
    public String pedirGrado()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Grado");
        System.out.println("Grados Disponibles: ");
        for(int i=0;i<14;i++){
            System.out.println(grados[i]);
        }
        String grado = entradaCadena.nextLine();
        boolean encontrado = false;
        while(true){
            for(int i=0;i<14;i++){
                if(grado.contains(grados[i])){
                    encontrado = true;
                    break;
                }
            }
            if(encontrado){
                break;
            }
            System.out.println("Ese Grado No Existe: ");
            grado = entradaCadena.nextLine();
            encontrado = false;
        }
        return grado;
    }
    public String pedirTelefono()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Telefono: ");
        String telefono = entradaCadena.nextLine();
        return telefono;
    }
    public String pedirContraseña()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Contraseña: ");
        String contraseña = entradaCadena.nextLine();
        return contraseña;
    }
    public String pedirTextoLargo(String peticion)
    {
        StringBuilder texto = new StringBuilder();
        Herramientas.limpiarPantalla();
        System.out.println("Acontinuacion Escriba "+peticion);
        System.out.println("Para Terminar Digite *");
        while(true){
            String linea = "";
            linea = entradaCadena.nextLine();
            if(linea.equals("*")){
                break;
            }
            texto.append(linea);
            texto.append("\n");
        }
        String textoLargo = texto.toString();
        return textoLargo;
    }
    public String pedirCargo()
    {
        Herramientas.limpiarPantalla();
        System.out.print("Cargo: ");
        String cargo = entradaCadena.nextLine();
        return cargo;
    }
    public String pedirMateria()
    {
        String materia;
        while(true){
            encontrado=false;
            Herramientas.limpiarPantalla();
            System.out.println("Se Recomienda Poner Los Nombres De Las Materias Tal Cual");
            System.out.println("Como Aparecen Para No Tener Problemas En la Base De Datos:");
            h.pausa();
            int indice=0;
            Herramientas.limpiarPantalla();
            for(int i=0;i<13;i++){
                System.out.println(indice+i+". "+materiasEnSistema[i]);
            }
            System.out.print("Materia: ");
            materia = entradaCadena.nextLine();
            for(int i=0;i<13;i++){
                if(materia.contains(materiasEnSistema[i])){
                    encontrado=true;
                    break;
                }
            }
            if(encontrado){
                break;
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Pusiste Una Materia Mal Escrita");
                h.pausa();
            }
        } 
        return materia;
    }
    public String pedirDireccionDeGrupo()
    {
        boolean docencenteDirectorDeGrupo = true;
        String grado = "";
        Herramientas.limpiarPantalla();
        System.out.println("EL Docente Es Director De Grupo");
        System.out.println("1. Si");
        System.out.println("2. No");
        String opcion = entradaCadena.nextLine();
        if(opcion.equals("1")){
            docencenteDirectorDeGrupo = true;
        }
        else{
            docencenteDirectorDeGrupo = false;
        }
        if(docencenteDirectorDeGrupo){
            grado = pedirGrado();
        }
        else{
            grado = "NO ES DIRECTOR DE GRUPO";
        }
        return grado;
    }
    public double pedirNota()
    {
        System.out.println("Nota: ");
        double nota = entradaDecimal.nextDouble();
        return nota;
    }
    public int pedirHoras()
    {
        Herramientas.limpiarPantalla();
        System.out.print("Horas: ");
        int horas = entradaEntero.nextInt();
        return horas;
    }
    public String pedirFecha()
    {
        Herramientas.limpiarPantalla();
        System.out.print("Fecha: ");
        String fecha = entradaCadena.nextLine();
        return fecha;
    }
    public String pedirNumeroVersion()
    {
        Herramientas.limpiarPantalla();
        System.out.print("Version: ");
        String version = entradaCadena.nextLine();
        return version;
    }
}

class GestorDeBloqueo
{
    EntradaUsuario entrada = new EntradaUsuario();
    Herramientas h = new Herramientas();
    protected String contraseña;
    protected String intento;
    protected String url;
    protected int contador;
    protected boolean desbloqueado;
    public String verificarExistenciaContraseñaDirectivo(int IdDirectivo)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT contraseña 
                FROM directivos 
                WHERE id = ? AND contraseña IS NOT NULL AND contraseña <> ''
                """
            );
            sql.setInt(1,IdDirectivo);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                contraseña = resultado.getString("contraseña");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return contraseña;
    }
    public boolean bloqueoDirectivo(String intento,int idDirectivo)
    {
        contraseña = verificarExistenciaContraseñaDirectivo(idDirectivo);
        if(contraseña.length() > 1){
            if(intento.equals(contraseña)){
                desbloqueado = true;
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Incorrecta: ");
                desbloqueado = false;
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("La Contraseña De El Directivo NO Existe O Es muy Corta");
            h.pausa();
            desbloqueado = true;
        }
        return desbloqueado;
    }
    public String verificarExistenciaContraseñaEstudiantes(int estudianteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT contraseña 
                FROM estudiantes 
                WHERE id = ?
                """
            );
            sql.setInt(1,estudianteId);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                contraseña = resultado.getString("contraseña");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return contraseña;
    }
    public boolean bloqueoEstudiante(String contraseñaIntento,int estudianteId)
    {
        contraseña = verificarExistenciaContraseñaEstudiantes(estudianteId);
        if(contraseña.length() > 1){
            if(contraseñaIntento.equals(contraseña)){
                desbloqueado = true;
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Incorrecta: ");
                h.pausa();
                desbloqueado = false;
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("El Estudiante Con Id: "+estudianteId+"No Tiene Contraseña");
            System.out.println("O Tiene Una Contraseña Menor A 2 Caracteres: ");
            h.pausa();
            desbloqueado = true;
        }
        return desbloqueado;
    }
    public String verificarExistenciaContraseñaAcudiente(int acudienteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT contraseña 
                FROM acudientes 
                WHERE id = ?
                """
            );
            sql.setInt(1,acudienteId);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                contraseña = resultado.getString("contraseña");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return contraseña;
    }
    public boolean bloqueoAcudiente(String contraseñaIntento,int acudienteId)
    {
        contraseña = verificarExistenciaContraseñaAcudiente(acudienteId);
        if(contraseña.length() > 1){
            if(contraseñaIntento.equals(contraseña)){
                desbloqueado = true;
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Incorrecta");
                h.pausa();
                desbloqueado = false;
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("El Acudiente Con Id: "+acudienteId+"Tiene Una Contraseña");
            System.out.println("Con Menos De un Caracter");
            h.pausa();
            desbloqueado = true;
        }
        return desbloqueado;
    }
    public String verificarExistenciaContraseñaDocente(int docenteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT contraseña 
                FROM docentes 
                WHERE  id = ?
                """
            );
            sql.setInt(1,docenteId);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                contraseña = resultado.getString("contraseña");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return contraseña;
    }
    public boolean bloqueoDocente(String intento,int docenteId)
    {
        contraseña = verificarExistenciaContraseñaDocente(docenteId);
        if(contraseña.length() > 0){
            if(intento.equals(contraseña)){
                desbloqueado = true;
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Incorrecta: ");
                h.pausa();
                desbloqueado = false;
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("El Docente Con Id: "+docenteId);
            System.out.println("Tiene Una Contraseña Con Menos De Un Caracter");
            h.pausa();
            desbloqueado = true;
        }
        return desbloqueado;
    }
}

class SistemaEscolar
{
    Herramientas h = new Herramientas();
    EntradaUsuario entrada = new EntradaUsuario();
    GestorDeBloqueo gestorDeBloqueo = new GestorDeBloqueo();
    protected boolean desbloqueado;
    protected boolean servicioSocial;
    protected int servicio_id;
    protected int estudiante_id;
    protected int acudiente_id;
    protected int docente_id;
    protected int directivo_id;
    protected String solicitud;
    protected int solicitud_id;
    protected int seguimientoEscolar_id;
    protected int seguimientoFamiliar_id;
    protected String respuesta;
    protected int respuesta_id;
    protected String opcion;
    protected double nota;
    protected String anotacion;
    protected String observacionSeguimiento;
    protected String motivoAtencion;
    protected String recomendacionSeguimiento;
    protected int horasServicio;
    protected String actividadServicio;
    protected String nombres;
    protected String apellidos;
    protected String url;
    protected int edad;
    protected String documento;
    protected String telefono;
    protected String grado;
    protected String materia;
    protected String contraseña;
    public void agregarEstudiante()
    {
        documento = entrada.pedirDocumento();
        nombres = entrada.pedirNombres();
        apellidos = entrada.pedirApellidos();
        edad = entrada.pedirEdad();
        grado = entrada.pedirGrado();
        contraseña = entrada.pedirContraseña();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                INSERT INTO estudiantes(documento,nombres,apellidos,edad,grado,contraseña) VALUES(?,?,?,?,?,?)
                """
            );
            sql.setString(1,documento);
            sql.setString(2,nombres);
            sql.setString(3,apellidos);
            sql.setInt(4,edad);
            sql.setString(5,grado);
            sql.setString(6,contraseña);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Estudiante Agregado Correctamente");
            agregarAcudiente();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarEstudiantes()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId,
                acudientes.documento AS docA, acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,
                acudientes.telefono AS telefono,estudiantes.id AS estudianteId,
                estudiantes.documento AS docE,estudiantes.nombres AS nombreE,
                estudiantes.apellidos AS apellidoE, estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                ORDER BY estudiantes.id ASC
                """
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+" "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Acudiente Informacion");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellido: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorDocumento()
    {
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId,
                acudientes.documento AS docA, acudientes.nombres AS nombreA, 
                acudientes.apellidos AS apellidoA, acudientes.edad AS edadA, 
                acudientes.telefono AS telefono, estudiantes.id AS estudianteId,
                estudiantes.documento AS docE,estudiantes.nombres AS nombreE, 
                estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                WHERE estudiantes.documento 
                LIKE ? 
                ORDER BY estudiantes.id ASC
                """
            );
            sql.setString(1,"%"+documento+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Documento: "+documento);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD") +" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorNombre()
    {
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId, 
                acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.edad AS edadA, 
                acudientes.telefono AS telefono, estudiantes.id AS estudianteId,
                estudiantes.documento AS docE, estudiantes.nombres AS nombreE, 
                estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                WHERE estudiantes.nombres 
                LIKE ? 
                ORDER BY estudiantes.id ASC
                """
            );
            sql.setString(1,"%"+nombres+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busquedad De Estudiante Por Nombre: "+nombres);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorApellido()
    {
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId,
                acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,
                acudientes.telefono AS telefono,estudiantes.id AS estudianteId,
                estudiantes.documento AS docE,estudiantes.nombres AS nombreE,
                estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                WHERE estudiantes.apellidos 
                LIKE ? ORDER BY estudiantes.id ASC
                """
            );
            sql.setString(1,"%"+apellidos+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Apellido: "+apellidos);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getString("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: :"+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actaal: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorEdad()
    {
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId,
                acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,
                acudientes.telefono AS telefono,estudiantes.id AS estudianteId,
                estudiantes.documento AS docE,estudiantes.nombres AS nombreE,
                estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                WHERE estudiantes.edad = ? 
                ORDER BY estudiantes.id ASC
                """
            );
            sql.setInt(1,edad);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Edad: "+edad);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorGrado()
    {
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,
                docentes.materia AS materiaD,acudientes.id AS acudienteId,
                acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,
                acudientes.telefono AS telefono, estudiantes.id AS estudianteId,
                estudiantes.documento AS docE,estudiantes.nombres AS nombreE,
                estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,
                estudiantes.grado AS grado 
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id 
                LEFT JOIN docentes ON estudiantes.grado=docentes.grado 
                WHERE estudiantes.grado 
                LIKE ? 
                ORDER BY estudiantes.id ASC
                """
            );
            sql.setString(1,"%"+grado+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Grado: "+grado);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellido: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteid"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorDocumentoAcudiente()
    {
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materiaD,acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono, estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id INNER JOIN docentes ON estudiantes.grado=docentes.grado WHERE acudientes.documento LIKE ? ORDER BY estudiantes.id ASC"
            );
            sql.setString(1,"%"+documento+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Documento Acudiente: "+documento);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: :"+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorNombreAcudiente()
    {
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materiaD,acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono, estudiantes.id AS estudianteId, estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id INNER JOIN docentes ON estudiantes.grado=docentes.grado WHERE acudientes.nombres LIKE ? ORDER BY estudiantes.id ASC"
            );
            sql.setString(1,"%"+nombres+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Nombre Acudiente: "+nombres);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorApellidoAcudiente()
    {
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materiaD,acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono, estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id INNER JOIN docentes ON estudiantes.grado=docentes.grado WHERE acudientes.apellidos LIKE ? ORDER BY estudiantes.id ASC"
            );
            sql.setString(1,"%"+apellidos+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Estudiante Por Apellido Acudiente: "+apellidos);
            while(resultado.next()){
                Herramientas.limpiarPantalla();
                System.out.println("Informacion Estudiante| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellido: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarEstudiantePorId(int id_estudiante)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materiaD,acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono, estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM estudiantes LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id LEFT JOIN docentes ON estudiantes.grado=docentes.grado WHERE estudiantes.id = ? ORDER BY estudiantes.id ASC"
            );
            sql.setInt(1,id_estudiante);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultado Para BUsqueda De Estudiante Por Id: "+id_estudiante);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiantes| Grado: "+resultado.getString("grado"));
                System.out.println("Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materiaD"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
                System.out.println("Informacion Acudiente: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorDocumento()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE estudiantes SET documento = ? WHERE id = ?"
            );
            sql.setString(1,documento);
            sql.setInt(2,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Documento Actualizado Correctamente Para Id: "+estudiante_id);
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorNombre()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion =  DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE estudiantes SET nombres = ? WHERE id = ?"
            );
            sql.setString(1,nombres);
            sql.setInt(2,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Nombre Actualizado Para Estudiante Con Id: "+estudiante_id);
            buscarEstudiantePorId(estudiante_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorApellidos()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE estudiantes SET apellidos = ? WHERE id = ?"
            );
            sql.setString(1,apellidos);
            sql.setInt(2,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Apellido Actualizado Correctemente Para Id: "+estudiante_id);
            buscarEstudiantePorId(estudiante_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorEdad()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE estudiantes SET edad = ? WHERE id = ?"
            );
            sql.setInt(1,edad);
            sql.setInt(2,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Edad Actualizada Para Id: "+estudiante_id);
            buscarEstudiantePorId(estudiante_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorGrado()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE estudiantes SET grado = ? WHERE id = ?"
            );
            sql.setString(1,grado);
            sql.setInt(2,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Grado Actualizado Para Estudiante Con Id: "+estudiante_id);
            buscarEstudiantePorId(estudiante_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionEstudiantePorContraseña()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        contraseña = entrada.pedirContraseña();        
        desbloqueado = gestorDeBloqueo.bloqueoEstudiante(contraseña,estudiante_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            try{
                Herramientas.limpiarPantalla();
                System.out.println("Acontinuacion Digita La Nueva Contraseña: ");
                h.pausa();
                String contraseñaNueva = entrada.pedirContraseña();
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE estudiantes SET contraseña = ? WHERE id = ?"
                );
                sql.setString(1,contraseñaNueva);
                sql.setInt(2,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Actualizado Correctamente Para Id: "+estudiante_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
    }
    public int obtenerIdAcudientePorEstudiante(int idEstudiante)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS id FROM estudiantes RIGHT JOIN acudientes ON acudientes.estudiante_id=estudiantes.id WHERE estudiantes.id=?"
            );
            sql.setInt(1,idEstudiante);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                acudiente_id = resultado.getInt("id");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return acudiente_id;
    }
    public void eliminarEstudiante()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        buscarAcudientePorGradoEstudiante();
        acudiente_id = entrada.pedirIdAcudiente();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Eliminar Al Estudiante Se Requiere");
        System.out.println("La Contraseña De El Acudiente");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        url = "jdbc:sqlite:sistemaEscolar.db";
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña, acudiente_id);
        if(desbloqueado){
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "DELETE FROM estudiantes WHERE id = ?"
                );
                sql.setInt(1,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Estudiante Eliminado Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
        }
    }
    public void agregarAcudiente()
    {
        Herramientas.limpiarPantalla();
        System.out.println("Informacion Acudiente: ");
        h.pausa();
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        documento = entrada.pedirDocumento();
        nombres = entrada.pedirNombres();
        apellidos = entrada.pedirApellidos();
        edad = entrada.pedirEdad();
        telefono = entrada.pedirTelefono();
        contraseña = entrada.pedirContraseña();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO acudientes(documento,nombres,apellidos,edad,telefono,estudiante_id,contraseña) VALUES(?,?,?,?,?,?,?)"
            );
            sql.setString(1,documento);
            sql.setString(2,nombres);
            sql.setString(3,apellidos);
            sql.setInt(4,edad);
            sql.setString(5,telefono);
            sql.setInt(6,estudiante_id);
            sql.setString(7,contraseña);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Acudiente Agregado Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarAcudientes()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id ORDER BY acudientes.id ASC"
            );
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudientes| Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellido: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido| Grado: "+resultado.getString("grado"));
                System.out.println("Id Acudido: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorDocumento()
    {
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.documento LIKE ? ORDER BY acudientes.id ASC"
            );
            sql.setString(1,"%"+documento+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudiente Por Documento: "+documento);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudiente|Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido|Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellido: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorNombre()
    {
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_Id WHERE acudientes.nombres LIKE ? ORDER BY acudientes.id ASC"
            );
            sql.setString(1,"%"+nombres+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudiente Por Nombre: "+nombres);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudiente|Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido| Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorApellido()
    {
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.apellidos LIKE ? ORDER BY acudientes.id ASC"
            );
            sql.setString(1,"%"+apellidos+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudiente Por Apellido: "+apellidos);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante| Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido|Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorEdad()
    {
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.edad = ? ORDER BY acudientes.id ASC"
            );
            sql.setInt(1,edad);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudiente Por Edad: "+edad);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudiente|Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido| Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docA"));
                System.out.println("Estudiante Id: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorTelefono()
    {
        telefono = entrada.pedirTelefono();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudiantesId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.telefono LIKE ? ORDER BY acudientes.id ASC"
            );
            sql.setString(1,"%"+telefono+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudientes Por Telefono: "+telefono);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudiente|Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido|Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorId(int acudienteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS aoellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.id = ? ORDER BY acudientes.id ASC"
            );
            sql.setInt(1,acudienteId);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudiente Por: "+acudienteId);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Acudiente|Documento: "+resultado.getString("docE"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
                System.out.println("Informacion Acudido|Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAcudientePorGradoEstudiante()
    {
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT acudientes.id AS acudienteId,acudientes.documento AS docA, acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.edad AS edadA,acudientes.telefono AS telefono,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.edad AS edadE,estudiantes.grado AS grado FROM acudientes LEFT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE estudiantes.grado=? ORDER BY acudientes.id ASC"
            );
            sql.setString(1,grado);
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Acudientes Por Grado Estudiante");
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion De Acudiente|Documento: "+resultado.getString("docA"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Nombres: "+resultado.getString("nombreA"));
                System.out.println("Apellidos: "+resultado.getString("apellidoA"));
                System.out.println("Edad: "+resultado.getInt("edadA"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                System.out.println("Informacion Acudido|Grado: "+resultado.getString("grado"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Edad: "+resultado.getInt("edadE"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorDocumento()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE acudientes SET documento = ? WHERE id = ?"
            );
            sql.setString(1,documento);
            sql.setInt(2,acudiente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Documento Actualizado Correctamente Para Id: "+acudiente_id);
            buscarAcudientePorId(acudiente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorNombre()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE acudientes SET nombres = ? WHERE id = ?"
            );
            sql.setString(1,nombres);
            sql.setInt(2,acudiente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Nombres Actualizados Correctamente Para Id: "+acudiente_id);
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorApellido()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE acudientes SET apellidos = ? WHERE id = ?"
            );
            sql.setString(1,apellidos);
            sql.setInt(2,acudiente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Apellidos Actualizados Correctamente Para Id: "+acudiente_id);
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorEdad()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE acudientes SET edad = ? WHERE id = ?"
            );
            sql.setInt(1,edad);
            sql.setInt(2,acudiente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Edad Actualizada Correctamente Para Id: "+acudiente_id);
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorTelefono()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        telefono = entrada.pedirTelefono();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE acudientes SET telefono = ? WHERE id = ?"
            );
            sql.setString(1,telefono);
            sql.setInt(2,acudiente_id);
            sql.executeUpdate();
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionAcudientePorContraseña()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña, acudiente_id);
        if(desbloqueado){
            try{
                Herramientas.limpiarPantalla();
                System.out.println("Acontinuacion Digite La Nueva Contraseña: ");
                h.pausa();
                String contraseñNueva = entrada.pedirContraseña();
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE acudientes SET contraseña = ? WHERE id = ?"
                );
                sql.setString(1,contraseñNueva);
                sql.setInt(2,acudiente_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Actualizada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña De Acudiente Incorrecta");
            h.pausa();
        }
    }
    public int obtenerIdEstudiantePorAcudiente(int idAcudiente)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT estudiantes.id AS id FROM acudientes RIGHT JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.id=?"
            );
            sql.setInt(1,idAcudiente);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                estudiante_id = resultado.getInt("id");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return estudiante_id;
    }
    public void eliminarAcudiente()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Eliminar El Acudiente Se necesita Su Contraseña: ");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
        if(desbloqueado){
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "DELETE FROM acudientes WHERE id = ?"
                );
                sql.setInt(1,acudiente_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Acudiente Eliminado Correctamante");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Acudiente Eliminado Correctamente: ");
            h.pausa();
        }
    }
    public void agregarDocente()
    {
        documento = entrada.pedirDocumento();
        nombres = entrada.pedirNombres();
        apellidos = entrada.pedirApellidos();
        edad = entrada.pedirEdad();
        materia = entrada.pedirMateria();
        grado = entrada.pedirDireccionDeGrupo();
        telefono = entrada.pedirTelefono();
        contraseña = entrada.pedirContraseña();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO docentes(documento,nombres,apellidos,edad,materia,telefono,contraseña,grado) VALUES(?,?,?,?,?,?,?,?)"
            );
            sql.setString(1,documento);
            sql.setString(2,nombres);
            sql.setString(3,apellidos);
            sql.setInt(4,edad);
            sql.setString(5,materia);
            sql.setString(6,telefono);
            sql.setString(7,contraseña);
            sql.setString(8,grado);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Docente Agregado Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarDocentes()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes ORDER BY id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso De|: "+resultado.getString("grado")+"|Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorDocumento()
    {
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,grado,materia,telefono FROM docentes WHERE documento LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+documento+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Docente Por Documento: "+documento);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso De|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorNombres()
    {
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE nombres LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+nombres+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultado De Busqueda De Docente Por Nombres: "+nombres);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentesPorApellidos()
    {
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE apellidos LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+apellidos+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busquedad De Docente Por Apellidos: "+apellidos);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getString("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocenteEdad()
    {
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE edad = ? ORDER BY id ASC"
            );
            sql.setInt(1,edad);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Docente Por Edad: "+edad);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorMateria()
    {
        materia = entrada.pedirMateria();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE materia LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+materia+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda Docente Por Materia: "+materia);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorGrado()
    {
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE grado LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+grado+"%");
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Docente Por Grado: "+grado);
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorTelefono()
    {
        telefono = entrada.pedirTelefono();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE telefono LIKE ? ORDER BY id ASC"
            );
            sql.setString(1,"%"+telefono+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Docente Por Telefono: "+telefono);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarDocentePorId(int docenteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT id,documento,nombres,apellidos,edad,materia,telefono,grado FROM docentes WHERE id = ? ORDER BY id ASC"
            );
            sql.setInt(1,docenteId);
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Docente Por Id: "+docenteId);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Director De Curso|: "+resultado.getString("grado")+" |Materia: "+resultado.getString("materia"));
                System.out.println("Id Docente: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Edad: "+resultado.getInt("edad"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorDocumento()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET documento = ? WHERE id = ?"
            );
            sql.setString(1,documento);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Documento Actualizado Correctamente Para Docente Id: "+docente_id);
            h.pausa();
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorNombres()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET nombres = ? WHERE id = ?"
            );
            sql.setString(1,nombres);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Nombres Actualizados Correctamente Para Docente Id: "+docente_id);
            h.pausa();
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorApellidos()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET apellidos = ? WHERE id = ?"
            );
            sql.setString(1,apellidos);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Apellidos Actualizados Correctamente Para Docente Id: "+docente_id);
            h.pausa();
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorEdad()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        edad = entrada.pedirEdad();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET edad = ? WHERE id = ?"
            );
            sql.setInt(1,edad);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Edad Actualizada Correctamente Para Docente Id: "+docente_id);
            h.pausa();
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorMateria()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = entrada.pedirMateria();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET materia = ? WHERE id = ?"
            );
            sql.setString(1,materia);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Materia Actualizada Correctamente Para Docente Id: "+docente_id);
            h.pausa();
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorGrado()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET grado = ? WHERE id = ?"
            );
            sql.setString(1,grado);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Grado Actualizado Correctamente Para Docente Id: "+docente_id);
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();        
        }
    }
    public void actualizarInformacionDocentePorTelefono()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        telefono = entrada.pedirTelefono();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "UPDATE docentes SET telefono = ? WHERE id = ?"
            );
            sql.setString(1,telefono);
            sql.setInt(2,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Telefono Actualizado Correctamente Para Docente Id: "+docente_id);
            buscarDocentePorId(docente_id);
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDocentePorContraseña()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            try{
                Herramientas.limpiarPantalla();
                System.out.println("Acontinuacion Digite La Nueva Contraseña De El Docente: ");
                h.pausa();
                contraseña = entrada.pedirContraseña();
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE docentes SET contraseña = ? WHERE id = ?"
                );
                sql.setString(1,contraseña);
                sql.setInt(2,docente_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Docente Actualizada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña De Docente Incorrecta ");
            h.pausa();
        }
    }
    public void eliminarDocente()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Eliminar Al Docente Se Necesita Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "DELETE FROM docentes WHERE id = ?"
                );
                sql.setInt(1,docente_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Docente Eliminado Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        }
    }
    public String obtenerMateriaDocente(int docenteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        String texto="";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT materia FROM docentes WHERE id=?"
            );
            sql.setInt(1,docenteId);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                texto = resultado.getString("materia");
            }
            if(texto.length() > 0){
                materia = texto;
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return materia;
    }
    public void mostrarDirectivos()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT id,documento,cargo,nombres,apellidos,telefono FROM directivos ORDER BY id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Cargo Directivo|: "+resultado.getString("cargo"));
                System.out.println("Diretivo Id: "+resultado.getInt("id"));
                System.out.println("Documento: "+resultado.getString("documento"));
                System.out.println("Nombres: "+resultado.getString("nombres"));
                System.out.println("Apellidos: "+resultado.getString("apellidos"));
                System.out.println("Telefono: "+resultado.getString("telefono"));
                Herramientas.separador();
            }        
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void actualizarInformacionDirectivoPorDocumento()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Actualizar La Informacion De EL Directivo Deberas Digitar Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,directivo_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            Herramientas.limpiarPantalla();
            documento = entrada.pedirDocumento();
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE directivos SET documento = ? WHERE id = ?"
                );
                sql.setString(1,documento);
                sql.setInt(2,directivo_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Documento Actualizado Correctamente Para Directivo Con Id: "+directivo_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void actualizarInformacionDirectivoPorNombres()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Actualizar La Informacion De EL Directivo Deberas Digitar Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña, directivo_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            nombres = entrada.pedirNombres();
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE directivos SET nombres = ? WHERE id = ?"
                );
                sql.setString(1,nombres);
                sql.setInt(2,directivo_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nombres Actualizados Correctamente Para Directivo Con Id: "+directivo_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }   
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        } 
    }
    public void actualizarInformacionDirectivoPorApellidos()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Actualizar La Informacion De EL Directivo Deberas Digitar Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,directivo_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            apellidos = entrada.pedirApellidos();
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE directivos SET apellidos = ? WHERE id = ?"
                );
                sql.setString(1,apellidos);
                sql.setInt(2,directivo_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Apellidos Actualizados Correctamente Para Directivo id: "+directivo_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void actualizarInformacionDirectivoPorTelefono()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Actualizar La Informacion De EL Directivo Deberas Digitar Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña, directivo_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            telefono = entrada.pedirTelefono();
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE directivos SET telefono = ? WHERE id = ?"
                );
                sql.setString(1,telefono);
                sql.setInt(2,directivo_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Telefono Actualizado Correctamente Para Directivo id: "+directivo_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void actualizarInformacionDirectivoPorContraseña()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("Para Poder Actualizar La Informacion De EL Directivo Deberas Digitar Su Contraseña");
        h.pausa();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,directivo_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            Herramientas.limpiarPantalla();
            System.out.println("Acontinuacion Digite La Nueva Contraseña");
            h.pausa();
            contraseña = entrada.pedirContraseña();
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "UPDATE directivos SET contraseña = ? WHERE id = ?"
                );
                sql.setString(1,contraseña);
                sql.setInt(2,directivo_id);
                sql.executeUpdate();
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Actualizada Correctamente Para Directivo Id: "+directivo_id);
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void agregarNotaMatematicas()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("matematicas")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO matematicas(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }   
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaFisicaM()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("fisicaMateria")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO fisicaM(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            } 
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaFilosofia()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        if(desbloqueado && materia.equals("filosofia")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO filosofia(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }   
    }
    public void agregarNotaEduFisica()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        if(desbloqueado && materia.equals("educacionFisica")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO eduFisica(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaIngles()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("ingles")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement("");
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaReligion()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("religion")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO religion(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregrada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaEtica()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        if(desbloqueado && materia.equals("etica")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO etica(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(1,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("NOta Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaSociales()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        if(desbloqueado && materia.equals("sociales")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO sociales(nota,docente_id,estudiante_id) VALUES(?,?,?"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaCastallano()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("castellano")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO castellano(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaConstitucion()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("constitucion")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO constitucion(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Nota Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaTecnologia()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("tecnologia")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO tecnologia(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(2,docente_id);
                sql.setInt(3,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("NOta Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void agregarNotaCienciasNaturales()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("cienciasNaturales")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            nota = entrada.pedirNota();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO cienciasNaturales(nota,docente_id,estudiante_id) VALUES(?,?,?)"
                );
                sql.setDouble(1,nota);
                sql.setInt(1,docente_id);
                sql.setInt(2,estudiante_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("NOta Agregada Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO Se Pudo Agregar Nota Debido A Contraseña Incorrecta");
            System.out.println("O Docente De Otra Area");
            h.pausa();
        }
    }
    public void mostrarNotas()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT estudiantes.id AS estudianteId, estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS gradoE,docentes.id AS docenteId,docentes.documento AS docD,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materiaD,docentes.grado AS gradoD, matematicas.nota AS notaMatematicas,fisicaM.nota AS notaFisicaM,filosofia.nota AS notaFilosofia,eduFisica.nota AS notaEduF,ingles.nota AS notaIngles,religion.nota AS notaReligion,etica.nota AS notaEtica,sociales.nota AS notaSociales,castellano.nota AS notaCastellano,constitucion.nota AS notaC,tecnologia.nota AS notaTecnologia,cienciasNaturales.nota AS notaCienciasN FROM estudiantes INNER JOIN docentes ON estudiantes.grado=docentes.grado LEFT JOIN matematicas ON estudiantes.id=matematicas.estudiante_id AND docentes.id=matematicas.docente_id LEFT JOIN fisicaM ON estudiantes.id=fisicaM.estudiante_id AND docentes.id=fisicaM.docente_id LEFT JOIN filosofia ON estudiantes.id=filosofia.estudiante_id AND docentes.id=filosofia.docente_id LEFT JOIN eduFisica ON estudiantes.id=eduFisica.estudiante_id AND docentes.id=fisicaM.docente_id LEFT JOIN ingles ON estudiantes.id=ingles.estudiante_id AND docentes.id=ingles.docente_id LEFT JOIN religion ON estudiantes.id=religion.estudiante_id AND docentes.id=religion.docente_id LEFT JOIN etica ON estudiantes.id=etica.estudiante_id AND docentes.id=etica.docente_id LEFT JOIN sociales ON estudiantes.id=sociales.estudiante_id AND docentes.id=sociales.docente_id LEFT JOIN castellano ON estudiantes.id=castellano.estudiante_id AND docentes.id=castellano.docente_id LEFT JOIN constitucion ON estudiantes.id=constitucion.estudiante_id AND docentes.id=constitucion.docente_id LEFT JOIN tecnologia ON estudiantes.id=tecnologia.estudiante_id AND docentes.id=tecnologia.docente_id LEFT JOIN cienciasNaturales ON estudiantes.id=cienciasNaturales.estudiante_id AND docentes.id=cienciasNaturales.docente_id ORDER BY estudiantes.apellidos ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" Grado|: "+resultado.getString("gradoE"));
                System.out.println("Nota Matematicas: "+resultado.getDouble("notaMatematicas"));
                System.out.println("Nota Fisica Materia: "+resultado.getDouble("notaFisicaM"));
                System.out.println("Nota Filosofia: "+resultado.getDouble("notaFilosofia"));
                System.out.println("Nota EduFisica: "+resultado.getDouble("notaEduF"));
                System.out.println("Nota Ingles: "+resultado.getDouble("notaIngles"));
                System.out.println("Nota Religion: "+resultado.getDouble("notaReligion"));
                System.out.println("Nota Etica: "+resultado.getDouble("notaEtica"));
                System.out.println("Nota Sociales: "+resultado.getDouble("notaSociales"));
                System.out.println("Nota Castellano: "+resultado.getDouble("notaCastellano"));
                System.out.println("Nota Constitucion: "+resultado.getDouble("notaC"));
                System.out.println("Nota Tecnologia: "+resultado.getDouble("notaTecnologia"));
                System.out.println("Nota Ciencias Naturales: "+resultado.getDouble("notaCienciasN"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarNota()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId, estudiantes.nombres AS nombreE,
                estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado, 
                matematicas.nota AS matematicas,fisicaM.nota AS fisicaM,
                filosofia.nota AS filosofia,eduFisica.nota AS eduFisica,
                ingles.nota AS ingles,religion.nota AS religion,
                etica.nota AS etica,sociales.nota AS sociales,
                castellano.nota AS castellano,constitucion.nota AS constitucion,
                tecnologia.nota AS tecnologia,cienciasNaturales.nota AS cienciasNaturales 
                FROM estudiantes 
                LEFT JOIN matematicas ON estudiantes.id=matematicas.estudiante_id 
                LEFT JOIN fisicaM ON estudiantes.id=fisicaM.estudiante_id 
                LEFT JOIN filosofia ON estudiantes.id=filosofia.estudiante_id 
                LEFT JOIN eduFisica ON estudiantes.id=eduFisica.estudiante_id 
                LEFT JOIN ingles ON estudiantes.id=ingles.estudiante_id 
                LEFT JOIN religion ON estudiantes.id=religion.estudiante_id 
                LEFT JOIN etica ON estudiantes.id=etica.estudiante_id 
                LEFT JOIN sociales ON estudiantes.id=sociales.estudiante_id  
                LEFT JOIN castellano ON estudiantes.id=castellano.estudiante_id 
                LEFT JOIN constitucion ON estudiantes.id=constitucion.estudiante_id 
                LEFT JOIN tecnologia ON estudiantes.id=tecnologia.estudiante_id 
                LEFT JOIN cienciasNaturales ON estudiantes.id=cienciasNaturales.estudiante_id 
                WHERE estudiantes.id=? ORDER BY estudiantes.id 
                ASC
                """   
            );
            sql.setInt(1,estudiante_id);
            Herramientas.limpiarPantalla();
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Nota Matematicas: "+resultado.getDouble("matematicas"));
                System.out.println("Nota Fisica Materia: "+resultado.getDouble("fisicaM"));
                System.out.println("Nota Filosofia: "+resultado.getDouble("filosofia"));
                System.out.println("Nota EduFisica: "+resultado.getDouble("eduFisica"));
                System.out.println("Nota Ingles: "+resultado.getDouble("ingles"));
                System.out.println("Nota Religion: "+resultado.getDouble("religion"));
                System.out.println("Nota Etica: "+resultado.getDouble("etica"));
                System.out.println("Nota Sociales: "+resultado.getDouble("sociales"));
                System.out.println("Nota Castellano: "+resultado.getDouble("castellano"));
                System.out.println("Nota Constitucion: "+resultado.getDouble("constitucion"));
                System.out.println("Nota Tecnologia: "+resultado.getDouble("tecnologia"));
                System.out.println("Nota Ciencias Naturales: "+resultado.getDouble("cienciasNaturales"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarNotaPorIdEstudiante(boolean acudiente, boolean estudiante)
    {
        if(acudiente){
            buscarAcudientePorGradoEstudiante();
            acudiente_id = entrada.pedirIdAcudiente();
            contraseña = entrada.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
            if(desbloqueado){
                estudiante_id = obtenerIdEstudiantePorAcudiente(acudiente_id);
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        """
                        SELECT estudiantes.id AS estudianteId, estudiantes.nombres AS nombreE,
                        estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                        matematicas.nota AS matematicas,fisicaM.nota AS fisicaM,
                        filosofia.nota AS filosofia,eduFisica.nota AS eduFisica,
                        ingles.nota AS ingles,religion.nota AS religion,
                        etica.nota AS etica,sociales.nota AS sociales,
                        castellano.nota AS castellano,constitucion.nota AS constitucion,
                        tecnologia.nota AS tecnologia,cienciasNaturales.nota AS cienciasNaturales 
                        FROM estudiantes 
                        LEFT JOIN matematicas ON estudiantes.id=matematicas.estudiante_id
                        LEFT JOIN filosofia ON estudiantes.id=filosofia.estudiante_id
                        LEFT JOIN fisicaM ON estudiantes.id=fisicaM.estudiante_id 
                        LEFT JOIN eduFisica ON estudiantes.id=eduFisica.estudiante_id
                        LEFT JOIN ingles ON estudiantes.id=ingles.estudiante_id 
                        LEFT JOIN religion ON estudiantes.id=religion.estudiante_id 
                        LEFT JOIN etica ON estudiantes.id=etica.estudiante_id 
                        LEFT JOIN sociales ON estudiantes.id=sociales.estudiante_id 
                        LEFT JOIN castellano ON estudiantes.id=castellano.estudiante_id 
                        LEFT JOIN constitucion ON estudiantes.id=constitucion.estudiante_id 
                        LEFT JOIN tecnologia ON estudiantes.id=tecnologia.estudiante_id 
                        LEFT JOIN cienciasNaturales ON estudiantes.id=cienciasNaturales.estudiante_id 
                        WHERE estudiantes.id=?
                        """
                    );
                    sql.setInt(1,estudiante_id);
                    Herramientas.limpiarPantalla();
                    ResultSet resultado = sql.executeQuery();
                    while(resultado.next()){
                        Herramientas.separador();
                        System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                        System.out.println("Nota Matematicas|: "+resultado.getDouble("matematicas"));
                        System.out.println("Nota Fisica Materia|: "+resultado.getDouble("fisicaM"));
                        System.out.println("Nota Filosofia|: "+resultado.getDouble("filosofia"));
                        System.out.println("Nota EduFisica|: "+resultado.getDouble("eduFisica"));
                        System.out.println("Nota Ingles|: "+resultado.getDouble("ingles"));
                        System.out.println("Nota Religion|: "+resultado.getDouble("religion"));
                        System.out.println("Nota Etica|: "+resultado.getDouble("etica"));
                        System.out.println("Nota Sociales|: "+resultado.getDouble("sociales"));
                        System.out.println("Nota Castellano|: "+resultado.getDouble("castellano"));
                        System.out.println("Nota Constitucion|: "+resultado.getDouble("constitucion"));
                        System.out.println("Nota Tecnologia|: "+resultado.getDouble("tecnologia"));
                        System.out.println("Nota Ciencias Naturales|: "+resultado.getDouble("cienciasNaturales"));
                        Herramientas.separador();
                    }
                    conexion.close();
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("No Se Puede Buscar Nota Estudiante Debido A");
                System.out.println("Contraseña Acudiente Incorrecta");
                h.pausa();
            }
        }
        if(estudiante){
            buscarEstudiantePorGrado();
            estudiante_id = entrada.pedirIdEstudiante();
            contraseña = entrada.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoEstudiante(contraseña, estudiante_id);
            if(desbloqueado){
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        """
                        SELECT estudiantes.id AS estudianteId, estudiantes.nombres AS nombre,
                        estudiantes.apellidos AS apellido, estudiantes.grado AS grado,matematicas.nota AS matematicas,
                        fisicaM.nota AS fisicaM,filosofia.nota AS filosofia,eduFisica.nota AS eduFisica,
                        ingles.nota AS ingles,religion.nota AS religion,etica.nota AS etica,
                        sociales.nota AS sociales,castellano.nota AS castellano,constitucion.nota AS constitucion,
                        tecnologia.nota AS tecnologia,cienciasNaturales.nota AS CienciasNaturales
                        FROM estudiantes
                        LEFT JOIN matematicas ON estudiantes.id=matematicas.estudiante_id
                        LEFT JOIN fisicaM ON estudiantes.id=fisicaM.estudiante_id
                        LEFT JOIN filosofia ON estudiantes.id=filosofia.estudiante_id
                        LEFT JOIN eduFisica ON estudiantes.id=eduFisica.estudiante_id
                        LEFT JOIN ingles ON estudiantes.id=ingles.estudiante_id
                        LEFT JOIN religion ON estudiantes.id=religion.estudiante_id
                        LEFT JOIN etica ON estudiantes.id=etica.estudiante_id
                        LEFT JOIN sociales ON estudiantes.id=sociales.estudiante_id
                        LEFT JOIN castellano ON estudiantes.id=castellano.estudiante_id
                        LEFT JOIN constitucion ON estudiantes.id=constitucion.estudiante_id
                        LEFT JOIN tecnologia ON estudiantes.id=tecnologia.estudiante_id
                        LEFT JOIN cienciasNaturales ON estudiantes.id=cienciasNaturales.estudiante_id
                        WHERE estudiantes.id=?
                        ORDER BY estudiantes.id ASC
                        """
                    );
                    sql.setInt(1,estudiante_id);
                    ResultSet resultado = sql.executeQuery();
                    Herramientas.limpiarPantalla();
                    while(resultado.next()){
                        Herramientas.separador();
                        System.out.println("Estudiante|: "+resultado.getString("nombre")+" "+resultado.getString("apellido")+" |Grado: "+resultado.getString("grado"));
                        System.out.println("Nota Matematicas|: "+resultado.getDouble("matematicas"));
                        System.out.println("Nota FisicaMateria|: "+resultado.getDouble("fisicaM"));
                        System.out.println("Nota Filosofia|: "+resultado.getDouble("filosofia"));
                        System.out.println("Nota Edu Fisica|: "+resultado.getDouble("eduFisica"));
                        System.out.println("Nota Ingles|: "+resultado.getDouble("ingles"));
                        System.out.println("Nota Religion|: "+resultado.getDouble("religion"));
                        System.out.println("Nota Etica|: "+resultado.getDouble("etica"));
                        System.out.println("Nota Sociales|: "+resultado.getDouble("sociales"));
                        System.out.println("Nota Castellano|: "+resultado.getDouble("castellano"));
                        System.out.println("Nota Constitucion|: "+resultado.getDouble("constitucion"));
                        System.out.println("Nota Tecnologia|: "+resultado.getDouble("tecnologia"));
                        System.out.println("Nota Ciencias Naturales|: "+resultado.getDouble("cienciasNaturales"));
                        Herramientas.separador();
                    };
                    conexion.close();
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("No Se Pudo Buscar Nota Estudiante Por Contraseña Incorrecta");
                h.pausa();
            }
        }
    }
    public void agregarAnotacion()
    {
        Herramientas.limpiarPantalla();
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        anotacion = entrada.pedirTextoLargo("La Anotacion");
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO anotacion(anotacion,docente_id,estudiante_id) VALUES(?,?,?)"
            );
            sql.setString(1,anotacion);
            sql.setInt(2,docente_id);
            sql.setInt(3,estudiante_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Anotacion Agregada Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarAnotaciones()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT director.nombres AS nombreD,director.apellidos AS apellidoD,director.materia AS materia,director.grado AS gradoD,autor.nombres AS nombreAutor,autor.apellidos AS apellidoAutor,autor.materia AS materiaAutor,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefonoA,estudiantes.id AS estudianteId,estudiantes.documento AS docE,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS gradoE,anotacion.anotacion AS anotacion FROM estudiantes LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id LEFT JOIN docentes AS director ON estudiantes.grado=director.grado LEFT JOIN anotacion ON estudiantes.id=anotacion.estudiante_id LEFT JOIN docentes AS autor ON autor.id=anotacion.docente_id ORDER BY estudiantes.id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante|: "+resultado.getString("gradoE"));
                System.out.println("Informacion Director De Grupo|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+"|Materia: "+resultado.getString("materia"));
                System.out.println("Informacion Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" | Telefono: "+resultado.getString("telefonoA"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Documento: "+resultado.getString("docE"));
                System.out.println("Nombre: "+resultado.getString("nombreE"));
                System.out.println("Apellido: "+resultado.getString("apellidoE"));
                System.out.println("Informacion Anotacion| Autor: "+resultado.getString("nombreAutor")+" "+resultado.getString("apellidoAutor")+" |Materia: "+resultado.getString("materiaAutor"));
                System.out.println(resultado.getString("anotacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAnotacion()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT director.nombres AS nombreDi,director.apellidos AS apellidoDi, director.materia AS materiaDi,autor.nombres AS nombreAu,autor.apellidos AS apellidoAu,autor.materia AS materiaAu, estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,anotacion.anotacion AS anotacion FROM estudiantes  LEFT JOIN acudientes ON acudientes.estudiante_id=estudiantes.id LEFT JOIN anotacion ON estudiantes.id=anotacion.estudiante_id INNER JOIN docentes AS autor ON autor.id=anotacion.docente_id LEFT JOIN docentes AS director ON estudiantes.grado=director.grado WHERE estudiantes.id=? ORDER BY anotacion.id ASC"
            );
            sql.setInt(1,estudiante_id);
            Herramientas.limpiarPantalla();
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Informacion Estudiante|: "+resultado.getString("grado"));
                System.out.println("Informacion Director De Grupo|: "+resultado.getString("nombreDi")+" "+resultado.getString("apellidoDi")+" |Materia: "+resultado.getString("materiaDi"));
                System.out.println("Informcacion Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Nombres: "+resultado.getString("nombreE"));
                System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                System.out.println("Informacion Anotacion Autor|: "+resultado.getString("nombreAu")+" "+resultado.getString("apellidoAu")+" |Materia: "+resultado.getString("materiaAu"));
                System.out.println("Anotacion|: ");
                System.out.println(resultado.getString("anotacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarAnotacionPorIdEstudiante(boolean acudiente, boolean estudiante)
    {
        if(acudiente){
            buscarAcudientePorGradoEstudiante();
            acudiente_id = entrada.pedirIdAcudiente();
            contraseña = entrada.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
            if(desbloqueado){
                estudiante_id = obtenerIdEstudiantePorAcudiente(acudiente_id);
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "SELECT director.nombres AS nombreDi,director.apellidos AS apellidoDi,director.materia AS materiaDi,autor.nombres AS nombreAu,autor.apellidos AS apellidoAu,autor.materia AS materiaAu,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,anotacion.anotacion AS anotacion FROM estudiantes LEFT JOIN acudientes ON acudientes.estudiante_id=estudiantes.id LEFT JOIN anotacion ON estudiantes.id=anotacion.estudiante_id LEFT JOIN docentes AS director ON estudiantes.grado=director.grado INNER JOIN docentes AS autor ON autor.id=anotacion.docente_id WHERE estudiantes.id=? ORDER BY anotacion.id ASC"
                    );
                    sql.setInt(1,estudiante_id);
                    Herramientas.limpiarPantalla();
                    ResultSet resultado = sql.executeQuery();
                    while(resultado.next()){
                        Herramientas.separador();
                        System.out.println("Informacion Estudiante|: "+resultado.getString("grado"));
                        System.out.println("Informacion Director De Grupo|: "+resultado.getString("nombreDi")+" "+resultado.getString("apellidoDi")+" |Materia: "+resultado.getString("materiaDi"));
                        System.out.println("Informacion Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                        System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                        System.out.println("Nombres: "+resultado.getString("nombreE"));
                        System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                        System.out.println("Informacion Autor Anotacion|: "+resultado.getString("nombreAu")+" "+resultado.getString("apellidoAu")+" |Materia: "+resultado.getString("materiaAu"));
                        System.out.println("Anotacion|: ");
                        System.out.println(resultado.getString("anotacion"));
                        Herramientas.separador();
                    }
                    conexion.close();
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("No Se Pudo Buscar Anotacion Estudiante Debido A Contraseña");
                System.out.println("Acudiente Incorrecta");
                h.pausa();
            }
        }
        if(estudiante){
            buscarEstudiantePorGrado();
            estudiante_id = entrada.pedirIdEstudiante();
            contraseña = entrada.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoEstudiante(contraseña,estudiante_id);
            if(desbloqueado){
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "SELECT director.nombres AS nombreDi,director.apellidos AS apellidoDi,director.materia AS materiaDi,autor.nombres AS nombreAu,autor.apellidos AS apellidoAu,autor.materia AS materiaAu,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono, anotacion.anotacion AS anotacion FROM estudiantes LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id LEFT JOIN docentes AS director ON estudiantes.grado=director.grado LEFT JOIN anotacion ON estudiantes.id=anotacion.estudiante_id INNER JOIN docentes AS autor ON autor.id=anotacion.docente_id WHERE estudiantes.id=? ORDER BY anotacion.id ASC"
                    );
                    sql.setInt(1,estudiante_id);
                    ResultSet resultado = sql.executeQuery();
                    Herramientas.limpiarPantalla();
                    while(resultado.next()){
                        Herramientas.separador();
                        System.out.println("Informacion Estudiante|: "+resultado.getString("grado"));
                        System.out.println("Informacion Director De Grupo|: "+resultado.getString("nombreDi")+" "+resultado.getString("apellidoDi")+" |Materia: "+resultado.getString("materiaDi"));
                        System.out.println("Informacion Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                        System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                        System.out.println("Nombres: "+resultado.getString("nombreE"));
                        System.out.println("Apellidos: "+resultado.getString("apellidoE"));
                        System.out.println("Informacion Autor Anotacion|: "+resultado.getString("nombreAu")+" "+resultado.getString("apellidoAu")+" |Materia: "+resultado.getString("materiaAu"));
                        System.out.println("Anotacion|: ");
                        System.out.println(resultado.getString("anotacion"));
                        Herramientas.separador();
                    }
                    conexion.close();
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("No Se Pudo Buscar Anotacion Estudiante Debido A Contraseña");
                System.out.println("Estudiante Incorrecta");
                h.pausa();
            }
        }
    }
    public void agregarSolicitudDocente()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        solicitud = entrada.pedirTextoLargo("La Solicitud Docente");
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO solicitudes(solicitud,autor_id,tipo_autor) VALUES(?,?,?)"
            );
            sql.setString(1,solicitud);
            sql.setInt(2,docente_id);
            sql.setString(3,"docente");
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Solicitud Enviada Correctente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void agregarSolicitudAcudiente()
    {
        buscarAcudientePorGradoEstudiante();
        acudiente_id = entrada.pedirIdAcudiente();
        solicitud = entrada.pedirTextoLargo("La Solicitud Acudiente");
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO solicitudes(solicitud,autor_id,tipo_autor) VALUES(?,?,?)"
            );
            sql.setString(1,solicitud);
            sql.setInt(2,acudiente_id);
            sql.setString(3,"acudiente");
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Solicitud Agregada Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarSolicitudDocentes()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT solicitudes.id AS idSolicitud,solicitudes.solicitud AS solicitud, docentes.nombres AS nombre,docentes.apellidos AS apellido, docentes.materia AS materia FROM solicitudes LEFT JOIN docentes ON docentes.id=solicitudes.autor_id AND tipo_autor='docente' WHERE solicitudes.tipo_autor='docente' ORDER BY solicitudes.id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Id Solicitud: "+resultado.getInt("idSolicitud"));
                System.out.println("Autor: "+resultado.getString("nombre")+" "+resultado.getString("apellido")+"| Materia: "+resultado.getString("materia"));
                System.out.println("Solicitud|: ");
                System.out.println(resultado.getString("solicitud"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarSolicitudAcudiente()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT solicitudes.id AS idSolicitud,solicitudes.solicitud AS solicitud, acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA, estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado FROM solicitudes LEFT JOIN acudientes ON acudientes.id=autor_id AND solicitudes.tipo_autor='acudiente' LEFT JOIN estudiantes ON estudiantes.id=acudientes.id WHERE solicitudes.tipo_autor='acudiente' ORDER BY solicitudes.id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Id Solicitud: "+resultado.getInt("idSolicitud"));
                System.out.println("Autor: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA"));
                System.out.println("Acudiente De: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Solicitud|: ");
                System.out.println(resultado.getString("solicitud"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void agregarRespuestaSolicitud()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        Herramientas.limpiarPantalla();
        System.out.println("1. Responder Solicitud Docente");
        System.out.println("2. Responder Solicitud Acudiente");
        opcion = entrada.entradaCadena.nextLine();
        if(opcion.equals("1")){
            mostrarSolicitudDocentes();
        }
        else{
            if(opcion.equals("2")){
                mostrarSolicitudAcudiente();
            }
        }
        solicitud_id = entrada.pedirIdSolicitud();
        respuesta = entrada.pedirTextoLargo("La Respuesta Solicitud");
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "INSERT INTO respuestaSolicitud(respuesta,solicitud_id,directivo_id) VALUES(?,?,?)"
            );
            sql.setString(1,respuesta);
            sql.setInt(2,solicitud_id);
            sql.setInt(3,directivo_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Respuesta Solicitud Agregada Correctamente");
            h.pausa();
        } 
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarRespuestaSolicitudDocente()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "SELECT respuestaSolicitud.id AS respuestaId,respuestaSolicitud.respuesta AS respuesta,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia as materia, directivos.cargo AS cargoDi,directivos.nombres AS nombreDi,directivos.apellidos AS apellidoDi,solicitudes.solicitud AS solicitud, solicitudes.id AS solicitudId FROM docentes LEFT JOIN solicitudes ON solicitudes.autor_id=docentes.id AND solicitudes.tipo_autor='docente' LEFT JOIN respuestaSolicitud ON respuestaSolicitud.solicitud_id=solicitudes.id LEFT JOIN directivos ON directivos.id=respuestaSolicitud.directivo_id WHERE solicitudes.tipo_autor='docente'  AND solicitudes.autor_id = ? ORDER BY respuestaSolicitud.id ASC"
                );
                sql.setInt(1,docente_id);
                ResultSet resultado = sql.executeQuery();
                Herramientas.limpiarPantalla();
                while(resultado.next()){
                    Herramientas.separador();
                    System.out.println("Id Respuesta Solicitud: "+resultado.getInt("respuestaId"));
                    System.out.println("Directivo: "+resultado.getString("cargoDi")+" "+resultado.getString("nombreDi")+" "+resultado.getString("apellidoDi"));
                    System.out.println("Respuesta Dirigida A: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" Materia: "+resultado.getString("materia"));
                    System.out.println("Id Solicitud: "+resultado.getInt("solicitudId"));
                    System.out.println("Solicitud Enviada: ");
                    System.out.println(resultado.getString("solicitud"));
                    System.out.println("Respuesta Solicitud:: ");
                    System.out.println(resultado.getString("respuesta"));
                    Herramientas.separador();
                }
                conexion.close();
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("No Se Pudo Buscar NI Mostrar Las Respuestas De Solicitud");
            System.out.println("Debido A que Se Ingreso Una Contraseña Erronea");
            h.pausa();
        }
    }
    public void mostrarRespuestaSolicitudAcudiente()
    {
        buscarAcudientePorGradoEstudiante();
        acudiente_id = entrada.pedirIdAcudiente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
        url = "jdbc:sqlite:sistemaEscolar.db";
        if(desbloqueado){
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "SELECT respuestaSolicitud.id AS respuestaSolicitudId,respuestaSolicitud.respuesta AS respuesta,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,solicitudes.id AS solicitudId,solicitudes.solicitud AS solicitud,directivos.cargo AS cargoDi,directivos.nombres AS nombreDi,directivos.apellidos AS apellidoDi FROM acudientes LEFT JOIN estudiantes ON estudiantes.id=acudientes.id LEFT JOIN solicitudes ON acudientes.id=solicitudes.autor_id AND solicitudes.tipo_autor='acudiente' INNER JOIN directivos ON directivos.id=respuestaSolicitud.directivo_id INNER JOIN respuestaSolicitud ON solicitudes.id=respuestaSolicitud.solicitud_id WHERE solicitudes.tipo_autor='acudiente' AND acudientes.id=? ORDER BY respuestaSolicitud.id ASC"
                );
                sql.setInt(1,acudiente_id);
                Herramientas.limpiarPantalla();
                ResultSet resultado = sql.executeQuery();
                while(resultado.next()){
                    Herramientas.separador();
                    System.out.println("Id Respuesta Solicitud: "+resultado.getInt("respuestaSolicitudId"));
                    System.out.println("Directivo: "+resultado.getString("nombreDi")+" "+resultado.getString("apellidoDi")+" Cargo: "+resultado.getString("cargoDi"));
                    System.out.println("Respueesta Dirigida A: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA"));
                    System.out.println("Acudiente De: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" Grado: "+resultado.getString("grado"));
                    System.out.println("Id Solicitud: "+resultado.getInt("solicitudId"));
                    System.out.println("Solicitud Enviada|: ");
                    System.out.println(resultado.getString("solicitud"));
                    System.out.println("Respuesta Solicitud|: ");
                    System.out.println(resultado.getString("respuesta"));
                    Herramientas.separador();
                }
                conexion.close();
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("No Se Pudo Buscar Ni Mostrar La Respuesta");
            System.out.println("Debido A Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void eliminarSolicitud()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña, directivo_id);
        if(desbloqueado){
            Herramientas.limpiarPantalla();
            System.out.println("1. Eliminar Solicitud Docente");
            System.out.println("2. Eliminar Solicitud Acudiente");
            opcion = entrada.entradaCadena.nextLine();
            if(opcion.equals("1")){
                mostrarSolicitudDocentes();
                solicitud_id = entrada.pedirIdSolicitud();
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "DELETE FROM solicitudes WHERE id=?"
                    );
                    sql.setInt(1,solicitud_id);
                    sql.executeUpdate();
                    conexion.close();
                    Herramientas.limpiarPantalla();
                    System.out.println("Solicitud Enviada Correctamente");
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
            else{
                mostrarSolicitudAcudiente();
                solicitud_id = entrada.pedirIdSolicitud();
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "DELETE FROM solicitudes WHERE id=?"
                    );
                    sql.setInt(1,solicitud_id);
                    sql.executeUpdate();
                    conexion.close();
                    Herramientas.limpiarPantalla();
                    System.out.println("Solicitud Eliminada Correctamente");
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("No se Pudo Entrar Al Menu De Borrado Debido A Contraseña Incorrecta");
            h.pausa();
        }
    }
    public void eliminarRespuestaSolicitud()
    {
        mostrarDirectivos();
        directivo_id = entrada.pedirIdDirectivo();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,directivo_id);
        if(desbloqueado){
            Herramientas.limpiarPantalla();
            System.out.println("1. Eliminar Respuesta Solicitud Docente");
            System.out.println("2. Eliminar Respuesta Solicitud Acudiente");
            opcion = entrada.entradaCadena.nextLine();
            if(opcion.equals("1")){
                mostrarRespuestaSolicitudDocente();
                respuesta_id = entrada.pedirIdRespuesta();
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "DELETE FROM respuestaSolicitud WHERE id=?"
                    );
                    sql.setInt(1,respuesta_id);
                    sql.executeUpdate();
                    conexion.close();
                    Herramientas.limpiarPantalla();
                    System.out.println("Respuesta Eliminada Corractemente");
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
            else{
                mostrarRespuestaSolicitudAcudiente();
                respuesta_id = entrada.pedirIdRespuesta();
                url = "jdbc:sqlite:sistemaEscolar.db";
                try{
                    Connection conexion = DriverManager.getConnection(url);
                    PreparedStatement sql = conexion.prepareStatement(
                        "DELETE FROM respuestaSolicitud WHERE id=?"
                    );
                    sql.setInt(1,respuesta_id);
                    sql.executeUpdate();
                    conexion.close();
                    Herramientas.limpiarPantalla();
                    System.out.println("Respuesta Solicitud Eliminada Corractemente");
                    h.pausa();
                }
                catch(Exception e){
                    System.out.println("Error Actual: "+e.getMessage());
                    h.pausa();
                }
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO se Puede Buscar Ni Borrar Respuesta Solicitud Debido A ontraseña Incorrecta");
            h.pausa();
        }
    }
    public void añadirSeguimientoEscolar()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equalsIgnoreCase("psicologia")){
            mostrarEstudiantes();
            estudiante_id = entrada.pedirIdEstudiante();
            motivoAtencion = entrada.pedirTextoLargo("El Motivo Atencion");
            observacionSeguimiento = entrada.pedirTextoLargo("La Observacion");
            recomendacionSeguimiento = entrada.pedirTextoLargo("Recomendacion");
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO orientacionEscolar(estudiante_id,orientador_id,motivo_atencion,observacion,recomendacion) VALUES(?,?,?,?,?)"
                );
                sql.setInt(1,estudiante_id);
                sql.setInt(2,docente_id);
                sql.setString(3,motivoAtencion);
                sql.setString(4,observacionSeguimiento);
                sql.setString(5,recomendacionSeguimiento);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Seguimiento Escolar Añadido Corrtamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("No Se Pudo Ingresar AL Menu:");
            h.pausa();
        }
    }
    public void mostrarSeguimientoEscolar()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT orientacionEscolar.id AS orientacionEscolarId,orientacionEscolar.motivo_atencion AS motivo, orientacionEscolar.observacion AS observacion, orientacionEscolar.recomendacion AS recomendacion, estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS gradoE,acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA, acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionEscolar RIGHT JOIN docentes ON docentes.id=orientacionEscolar.orientador_id AND docentes.materia='psicologia' LEFT JOIN estudiantes ON estudiantes.id=orientacionEscolar.estudiante_id INNER JOIN acudientes ON acudientes.estudiante_id=estudiantes.id ORDER BY orientacionEscolar.id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Seguimiento Escolar Id: "+resultado.getInt("orientacionEscolarId"));
                System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Area: "+resultado.getString("materia"));
                Herramientas.separador();
                System.out.println("Estudiante De Seguimiento: ");
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("gradoE"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoe")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Motivo Seguimiento|: ");
                System.out.println(resultado.getString("motivo"));
                System.out.println("Observacion|: ");
                System.out.println(resultado.getString("observacion"));
                System.out.println("Recomendaciono|: ");
                System.out.println(resultado.getString("recomendacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarSeguimientoEscolar()
    {
        mostrarEstudiantes();
        estudiante_id = entrada.pedirIdEstudiante();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT orientacionEscolar.id AS orientacionId,orientacionEscolar.motivo_atencion AS motivo,orientacionEscolar.observacion AS observacion,orientacionEscolar.recomendacion AS recomendacion,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionEscolar LEFT JOIN docentes ON docentes.id=orientacionEscolar.orientador_id AND docentes.materia='psicologia' LEFT JOIN estudiantes ON estudiantes.id=orientacionEscolar.estudiante_id INNER JOIN acudientes ON acudientes.estudiante_id=estudiantes.id WHERE estudiantes.id=? ORDER BY orientacionEscolar.id ASC"
            );
            sql.setInt(1,estudiante_id);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Seguimiento Escolar Id: "+resultado.getInt("orientacionId"));
                System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
                System.out.println("Estudiante De Seguimiento: ");
                System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Motivo Seguimiento|: ");
                System.out.println(resultado.getString("motivo"));
                System.out.println("Observacion|: ");
                System.out.println(resultado.getString("observacion"));
                System.out.println("Recomendacion|: ");
                System.out.println(resultado.getString("recomendacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarSeguimientoEscolarPorIdEstudiante()
    {
        buscarAcudientePorGradoEstudiante();
        acudiente_id = entrada.pedirIdAcudiente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña, acudiente_id);
        if(desbloqueado){
            estudiante_id = obtenerIdEstudiantePorAcudiente(acudiente_id);
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "SELECT orientacionEscolar.id AS orientacionId,orientacionEscolar.motivo_atencion AS motivo, orientacionEscolar.observacion AS observacion,orientacionEscolar.recomendacion AS recomendacion,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionEscolar LEFT JOIN docentes ON docentes.id=orientacionEscolar.orientador_id AND docentes.materia='psicologia' LEFT JOIN estudiantes ON estudiantes.id=orientacionEscolar.estudiante_id INNER JOIN acudientes ON acudientes.estudiante_id=estudiantes.id WHERE estudiantes.id=? ORDER BY orientacionEscolar.id ASC"
                );
                sql.setInt(1,estudiante_id);
                Herramientas.limpiarPantalla();
                ResultSet resultado = sql.executeQuery();
                while(resultado.next()){
                    Herramientas.separador();
                    System.out.println("Seguimiento Escolar Id: "+resultado.getInt("orientacionId"));
                    System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                    System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                    Herramientas.separador();
                    System.out.println("Estudiante De Seguimiento: ");
                    System.out.println("Id Estudiante: "+resultado.getInt("estudianteId"));
                    System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                    System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                    System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                    System.out.println("Motivo Atencion|: ");
                    System.out.println(resultado.getString("motivo"));
                    System.out.println("Observacion|: ");
                    System.out.println(resultado.getString("observacion"));
                    System.out.println("Recomendacion|: ");
                    System.out.println(resultado.getString("recomendacion"));
                    Herramientas.separador();
                }
                conexion.close();
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Error No se Pudo Mostrar  Seguimiento Escolar");
            h.pausa();
        }
    }
    public void añadirSeguimientoFamiliar()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
        if(desbloqueado && materia.equalsIgnoreCase("psicologia")){
            mostrarAcudientes();
            acudiente_id = entrada.pedirIdAcudiente();
            motivoAtencion = entrada.pedirTextoLargo("El MOtivo Atencion");
            observacionSeguimiento = entrada.pedirTextoLargo("La Observacion");
            recomendacionSeguimiento = entrada.pedirTextoLargo("Recomendacion: ");
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "INSERT INTO orientacionFamiliar(acudiente_id,orientador_id,motivo_atencion,observacion,recomendacion) VALUES(?,?,?,?,?)"
                );
                sql.setInt(1,acudiente_id);
                sql.setInt(2,docente_id);
                sql.setString(3,motivoAtencion);
                sql.setString(4,observacionSeguimiento);
                sql.setString(5,recomendacionSeguimiento);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Orientacion Familiar Agregado Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("No Se Pudo Ingresar Al Menu");
            h.pausa();
        }
    }
    public void mostrarSeguimientoFamiliar()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                "SELECT orientacionFamiliar.id AS orientacionId,orientacionFamiliar.motivo_atencion AS motivo, orientacionFamiliar.observacion AS observacion,orientacionFamiliar.recomendacion AS recomendacion, estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado, acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionFamiliar RIGHT JOIN docentes ON docentes.id=orientacionFamiliar.orientador_id AND docentes.materia='psicologia' LEFT JOIN acudientes ON acudientes.id=orientacionFamiliar.acudiente_id INNER JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id ORDER BY orientacionFamiliar.id ASC"
            );
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Seguimiento Familiar Id: "+resultado.getInt("orientacionId"));
                System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
                System.out.println("Acudiente Segumiento: ");
                System.out.println("Id Acudiente: "+resultado.getString("acudienteId"));
                System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Id Estudiante A cargo De Acudiente: "+resultado.getInt("estudianteId"));
                System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Motivo Seguimiento|: ");
                System.out.println(resultado.getString("motivo"));
                System.out.println("Observacion|: ");
                System.out.println(resultado.getString("observacion"));
                System.out.println("Recomendacion|: ");
                System.out.println(resultado.getString("recomendacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarSeguimientoFamiliar()
    {
        mostrarAcudientes();
        acudiente_id = entrada.pedirIdAcudiente();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                "SELECT orientacionFamiliar.id AS orientacionId,orientacionFamiliar.motivo_atencion AS motivo,orientacionFamiliar.observacion AS observacion,orientacionFamiliar.recomendacion AS recomendacion,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionFamiliar LEFT JOIN docentes ON docentes.id=orientacionFamiliar.orientador_id AND docentes.materia='psicologia' LEFT JOIN acudientes ON acudientes.id=orientacionFamiliar.acudiente_id INNER JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.id=? ORDER BY orientacionFamiliar.id ASC"
            );
            sql.setInt(1,acudiente_id);
            ResultSet resultado = sql.executeQuery();
            Herramientas.limpiarPantalla();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Seguimiento Familiar Id: "+resultado.getInt("orientacionId"));
                System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
                System.out.println("Acudiente Seguimiento: ");
                System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Id Estudiante A Cargo De Acudiente: "+resultado.getInt("estudianteId"));
                System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Motivo Seguimiento|: ");
                System.out.println(resultado.getString("motivo"));
                System.out.println("Observacion|: ");
                System.out.println(resultado.getString("observacion"));
                System.out.println("Recomendacion|: ");
                System.out.println(resultado.getString("recomendacion"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarSeguimientoFamiliarPorIdAcudiente()
    {
        buscarAcudientePorGradoEstudiante();
        acudiente_id = entrada.pedirIdAcudiente();
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
        if(desbloqueado){
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "SELECT orientacionFamiliar.id AS orientacionId,orientacionFamiliar.motivo_atencion AS motivo,orientacionFamiliar.observacion AS observacion,orientacionFamiliar.recomendacion AS recomendacion,estudiantes.id AS estudianteId,estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,acudientes.id AS acudienteId,acudientes.nombres AS nombreA,acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia FROM orientacionFamiliar LEFT JOIN docentes ON docentes.id=orientacionFamiliar.orientador_id AND docentes.materia='psiologia' LEFT JOIN acudientes ON acudientes.id=orientacionFamiliar.acudiente_id INNER JOIN estudiantes ON estudiantes.id=acudientes.estudiante_id WHERE acudientes.id=? ORDER BY orientacionFamiliar.id ASC"
                );
                sql.setInt(1,acudiente_id);
                Herramientas.limpiarPantalla();
                ResultSet resultado = sql.executeQuery();
                while(resultado.next()){
                    Herramientas.separador();
                    System.out.println("Seguimiento Familiar Id: "+resultado.getInt("orientacionId"));
                    System.out.println("Docente Encargado Id: "+resultado.getInt("docenteId"));
                    System.out.println("Informacion Docente: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                    Herramientas.separador();
                    System.out.println("Acudiente De Seguimiento: ");
                    System.out.println("Id Acudiente: "+resultado.getInt("acudienteId"));
                    System.out.println("Informacion Acudiente: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                    System.out.println("Id Estudiante A Cargo De Acudiente: "+resultado.getInt("estudianteId"));
                    System.out.println("Informacion Estudiante: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                    System.out.println("Motivo Atencion|: ");
                    System.out.println(resultado.getString("motivo"));
                    System.out.println("Observacion|: ");
                    System.out.println(resultado.getString("observacion"));
                    System.out.println("Recomendacion|: ");
                    System.out.println(resultado.getString("recomendacion"));
                    Herramientas.separador();
                }
                conexion.close();
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("NO se Pudo Mostrar Seguimiento Familiar");
            h.pausa();
        }
    }
    public void eliminarSeguimientoEscolar()
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        materia = obtenerMateriaDocente(docente_id);
        contraseña = entrada.pedirContraseña();
        desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
        if(desbloqueado && materia.equals("psicologia")){
            mostrarSeguimientoEscolar();
            seguimientoEscolar_id = entrada.pedirIdSeguimiento();
            url = "jdbc:sqlite:sistemaEscolar.db";
            try{
                Connection conexion = DriverManager.getConnection(url);
                PreparedStatement sql = conexion.prepareStatement(
                    "DELETE FROM orientacionEscolar WHERE id=?"
                );
                sql.setInt(1,seguimientoEscolar_id);
                sql.executeUpdate();
                conexion.close();
                Herramientas.limpiarPantalla();
                System.out.println("Seguimiento Escolar Eliminado Correctamente");
                h.pausa();
            }
            catch(Exception e){
                System.out.println("Error Actual: "+e.getMessage());
                h.pausa();
            }
        }
        else{
            Herramientas.limpiarPantalla();
            System.out.println("Error Al Entrar");
            h.pausa();
        }
    }
    public String obtenerGradoEstudiantePorId(int estudianteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT grado 
                FROM estudiantes
                WHERE id=?
                """
            );
            sql.setInt(1,estudianteId);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                grado = resultado.getString("grado");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
        }
        return grado;
    }
    public boolean verificarServicioSocial(int estudianteId)
    {
        String gradoEstudiante = obtenerGradoEstudiantePorId(estudianteId);
        if(gradoEstudiante.equals("1001") || gradoEstudiante.equals("1002") || gradoEstudiante.equals("1101") || gradoEstudiante.equals("1102")){
            servicioSocial = true;
        }
        else{
            servicioSocial = false;
        }
        return servicioSocial;
    }
    public void agregarHorasServicioSocial(int estudianteId)
    {
        mostrarDocentes();
        docente_id = entrada.pedirIdDocente();
        horasServicio = entrada.pedirHoras();
        actividadServicio = entrada.pedirTextoLargo("Actividad Estudiante en Servicio Social: ");
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(                
            """
            INSERT INTO servicioSocial(horas,actividad,estudiante_id,docente_id) VALUES(?,?,?,?)
            """
            );
            sql.setInt(1,horasServicio);
            sql.setString(2,actividadServicio);
            sql.setInt(3,estudianteId);
            sql.setInt(4,docente_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Horas Agregadas Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarHorasDeServicioSocial()
    {  
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            Herramientas.limpiarPantalla();
            ResultSet resultado = sql.executeQuery(
                """
                SELECT estudiantes.id AS estudianteId, estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                ORDER BY estudiantes.id 
                ASC
                """
            );
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad Id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado"+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividada|: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarHorasDeSerivicioSocialPorIdEstudiante(int estudianteId)
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId,estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                WHERE estudiantes.id=?
                """
            );
            sql.setInt(1,estudianteId);
            Herramientas.limpiarPantalla();
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad Id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividaad1: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarHorasServicioPorGradoEstudiante()
    {  
        grado = entrada.pedirGrado();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId,estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                WHERE estudiantes.grado LIKE ?
                ORDER BY estudiantes.id
                ASC
                """
            );
            sql.setString(1,"%"+grado+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultados Para Busqueda De Horas Servicio Social Para");
            System.out.println("Estudiantes Con Grado: "+grado);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+ " |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividad|: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
        }
    }
    public void buscarHorasServicioPorNombreEstudiante()
    {  
        nombres = entrada.pedirNombres();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId,estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                WHERE estudiantes.nombres LIKE ?
                ORDER BY estudiantes.id
                ASC
                """
            );
            sql.setString(1,"%"+nombres+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultado Para Busqueda De Horas De Servicio Social");
            System.out.println("Para Estudiante Con Nombre: "+nombres);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad Id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiantes|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividad|: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarHorasServicioPorApellidoEstudiante()
    {  
        apellidos = entrada.pedirApellidos();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId,estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                WHERE estudiantes.apellidos LIKE ?
                ORDER BY estudiantes.id 
                ASC
                """
            );
            sql.setString(1,"%"+apellidos+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultado Para Busqueda De Horas De Servicio Social");
            System.out.println("Para Estudiante Con Apellido: "+apellidos);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad Id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividad|: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void buscarHorasServicioPorDocumentoEstudiante()
    {
        documento = entrada.pedirDocumento();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT estudiantes.id AS estudianteId,estudiantes.documento AS docE,
                estudiantes.nombres AS nombreE,estudiantes.apellidos AS apellidoE,estudiantes.grado AS grado,
                acudientes.id AS acudienteId,acudientes.documento AS docA,acudientes.nombres AS nombreA,
                acudientes.apellidos AS apellidoA,acudientes.telefono AS telefono,docentes.id AS docenteId,
                docentes.nombres AS nombreD,docentes.apellidos AS apellidoD,docentes.materia AS materia,
                servicioSocial.id AS servicioId,servicioSocial.horas AS horas,servicioSocial.actividad AS actividad
                FROM estudiantes 
                LEFT JOIN acudientes ON estudiantes.id=acudientes.estudiante_id
                INNER JOIN docentes ON docentes.id=servicioSocial.docente_id
                LEFT JOIN servicioSocial ON estudiantes.id=servicioSocial.estudiante_id
                WHERE estudiantes.documento LIKE ?
                ORDER BY estudiantes.id 
                ASC
                """
            );
            sql.setString(1,"%"+documento+"%");
            Herramientas.limpiarPantalla();
            System.out.println("Resultado Para Busquedad De Horas De Servicio Social");
            System.out.println("Para Estudiante Con Documento: "+documento);
            ResultSet resultado = sql.executeQuery();
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Actividad Id|: "+resultado.getInt("servicioId"));
                System.out.println("Acudiente|: "+resultado.getString("nombreA")+" "+resultado.getString("apellidoA")+" |Telefono: "+resultado.getString("telefono"));
                System.out.println("Estudiante|: "+resultado.getString("nombreE")+" "+resultado.getString("apellidoE")+" |Grado: "+resultado.getString("grado"));
                System.out.println("Horas|: "+resultado.getInt("horas"));
                System.out.println("Actividad|: ");
                System.out.println(resultado.getString("actividad"));
                System.out.println("Docente Encargado|: "+resultado.getString("nombreD")+" "+resultado.getString("apellidoD")+" |Materia: "+resultado.getString("materia"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void eliminarHorasServicioSocial()
    {
        mostrarHorasDeServicioSocial();
        servicio_id = entrada.pedirIdServicio();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                DELETE FROM servicioSocial WHERE id = ?
                """
            );
            sql.setInt(1,servicio_id);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Horas De Servicio Social ELiminadas Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
}

class InformacionVersion
{
    EntradaUsuario entrada = new EntradaUsuario();
    Herramientas h = new Herramientas();
    protected String url;
    protected String novedad;
    protected String fecha;
    protected String version;
    protected String numeroVersion;
    protected int idMaximo;
    protected int version_id;
    public void agregarInformacionVersionSistemaEscolar()
    {
        fecha = entrada.pedirFecha();
        novedad = entrada.pedirTextoLargo("Novedades Version: ");
        numeroVersion = entrada.pedirNumeroVersion();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                INSERT INTO informacionVersion(fecha,novedades,numeroVersion) VALUES(?,?,?)
                """
            );
            sql.setString(1,fecha);
            sql.setString(2,novedad);
            sql.setString(3,numeroVersion);
            sql.executeUpdate();
            conexion.close();
            Herramientas.limpiarPantalla();
            System.out.println("Info Version Agregada Correctamente");
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public void mostrarInformacionVersion()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            Herramientas.limpiarPantalla();
            ResultSet resultado = sql.executeQuery(
                """
                SELECT id,fecha,novedades,numeroVersion
                FROM informacionVersion
                ORDER BY id 
                ASC
                """
            );
            while(resultado.next()){
                Herramientas.separador();
                System.out.println("Version Id|: "+resultado.getInt("id"));
                System.out.println("Numero Version|: "+resultado.getString("numeroVersion")+" |Fecha: "+resultado.getString("fecha"));
                System.out.println("Novedades|: ");
                System.out.println(resultado.getString("novedades"));
                Herramientas.separador();
            }
            conexion.close();
            h.pausa();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
    }
    public int obtenerNumeroMayorDeVersion()
    {
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            Statement sql = conexion.createStatement();
            ResultSet resultado = sql.executeQuery(
                """
                SELECT MAX(id) AS id
                FROM informacionVersion
                """
            );
            if(resultado.next()){
                idMaximo = resultado.getInt("id");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
        }
        return idMaximo;
    }
    public String obtenerNumeroVersion()
    {
        idMaximo = obtenerNumeroMayorDeVersion();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT numeroVersion
                FROM informacionVersion
                WHERE id = ?
                """
            );
            sql.setInt(1,idMaximo);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                version = resultado.getString("numeroVersion");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return version;
    }
    public String obtenerFechaVersion()
    {
        idMaximo = obtenerNumeroMayorDeVersion();
        url = "jdbc:sqlite:sistemaEscolar.db";
        try{
            Connection conexion = DriverManager.getConnection(url);
            PreparedStatement sql = conexion.prepareStatement(
                """
                SELECT fecha
                FROM informacionVersion
                WHERE id=?
                """
            );
            sql.setInt(1,idMaximo);
            ResultSet resultado = sql.executeQuery();
            if(resultado.next()){
                fecha = resultado.getString("fecha");
            }
            conexion.close();
        }
        catch(Exception e){
            System.out.println("Error Actual: "+e.getMessage());
            h.pausa();
        }
        return fecha;
    }
}
class Menu extends SistemaEscolar
{
    String[] materias = 
    {
        "Matematicas","Fisica Materia",
        "Filosofia","Edu Fisica",
        "Ingles","Religion",
        "Etica","Sociales",
        "Castellano","Constitucion",
        "Tecnologia","Ciencias Naturales"
    };
    protected String opcion;
    protected boolean desbloqueado;
    Scanner entrada = new Scanner(System.in);
    GestorDeBloqueo gestorDeBloqueo = new GestorDeBloqueo();
    EntradaUsuario entradaContraseña = new EntradaUsuario();
    InformacionVersion informacionSistema = new InformacionVersion();
    protected String version = informacionSistema.obtenerNumeroVersion();
    protected String fecha = informacionSistema.obtenerFechaVersion();
    public void menuPrincipal()
    {
        while(true){
            Herramientas.limpiarPantalla();
            Herramientas.separador();
            System.out.println("       Sistema Escolar");
            System.out.println(" Version|: "+version+" |Fecha: "+fecha);
            Herramientas.separador();
            System.out.println("1. Menu Directivos | 4. Menu Acudiente          ");
            System.out.println("2. Menu Docentes   | 5. Psicologia");
            System.out.println("3. Menu Estudiantes| 6. Informacion Versiones");
            opcion = entrada.nextLine();
            if(opcion.equals("1")){
                subMenuDirectivos();
            }
            else{
                if(opcion.equals("2")){
                    subMenuDocentes(false);
                }
                else{
                    if(opcion.equals("3")){
                        subMenuEstudiantes();
                    }
                    else{
                        if(opcion.equals("4")){
                            subMenuAcudientes();
                        }
                        else{
                            if(opcion.equals("5")){
                                subMenuDocentes(true);
                            }
                            else{
                                if(opcion.equals("6")){
                                    informacionSistema.mostrarInformacionVersion();
                                }
                                else{
                                    if(opcion.equals("--version")){
                                        informacionSistema.agregarInformacionVersionSistemaEscolar();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuDirectivos()
    {
        while(true){
            Herramientas.limpiarPantalla();
            System.out.println("1. Rector");
            System.out.println("2. Coordinador");
            System.out.println("3. Volver");
            opcion = entrada.nextLine();
            if(opcion.equals("3")){
                break;
            }
            else{
                if(opcion.equals("1")){
                    subMenuRector();
                }
                else{
                    if(opcion.equals("2")){
                        subMenuCoordinador();
                    }
                }
            }
        }
    }
    public void subMenuRector()
    {
        while(true){
            contraseña = entradaContraseña.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,1);
            if(desbloqueado){
                while(true){
                    Herramientas.limpiarPantalla();
                    System.out.println("====== RECTOR ======");
                    System.out.println("1. Gestionar Estudiantes");
                    System.out.println("2. Gestionar Acudientes");
                    System.out.println("3. Gestionar Docentes");
                    System.out.println("4. Gestionar Datos Rector");
                    System.out.println("5. Gestionar Solicitudes");
                    System.out.println("6. Volver");
                    opcion = entrada.nextLine();
                    if(opcion.equals("6")){
                        break;
                    }
                    else{
                        if(opcion.equals("1")){
                            subMenuGestionarEstudiantes(true,false,false,false,false);
                        }
                        else{
                            if(opcion.equals("2")){
                                subMenuGestionarAcudientes(true,false);
                            }
                            else{
                                if(opcion.equals("3")){
                                    subMenuGestionarDocentes(true);
                                }
                                else{
                                    if(opcion.equals("4")){
                                        subMenuGestionarDatosDirectivo("Rector");
                                    }
                                    else{
                                        if(opcion.equals("5")){
                                            subMenuGestionarSolicitudes(true,false,false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else{
                break;
            }
            break;
        }
    }
    public void subMenuCoordinador()
    {
        while(true){
            contraseña = entradaContraseña.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoDirectivo(contraseña,2);
            if(desbloqueado){
                while(true){
                    Herramientas.limpiarPantalla();
                    System.out.println("======= COORDINADOR =====");
                    System.out.println("1. Gestionar Estudiantes");
                    System.out.println("2. Gestionar Acudientes");
                    System.out.println("3. Gestionar Datos Coordinador");
                    System.out.println("4. Gestionar Solicitudes");
                    System.out.println("5. Volver");
                    opcion = entrada.nextLine();
                    if(opcion.equals("5")){
                        break;
                    }
                    else{
                        if(opcion.equals("1")){
                            subMenuGestionarEstudiantes(true,false,false,false,false);
                        }
                        else{
                            if(opcion.equals("2")){
                                subMenuGestionarAcudientes(true,false);
                            }
                            else{
                                if(opcion.equals("3")){
                                    subMenuGestionarDatosDirectivo("Coordinador");
                                }
                                else{
                                    if(opcion.equals("4")){
                                        subMenuGestionarSolicitudes(true,false,false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Error Al Entrar AL Menu Coordinador");
                h.pausa();
            }
            break;
        }
    }
    public void subMenuDocentes(boolean psicologa)
    {
        if(psicologa){
            while(true){
                this.mostrarDocentes();
                docente_id = entradaContraseña.pedirIdDocente();
                materia = obtenerMateriaDocente(docente_id);
                contraseña = entradaContraseña.pedirContraseña();
                desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña,docente_id);
                if(desbloqueado && materia.equalsIgnoreCase("psicologia")){
                    while(true){
                        Herramientas.limpiarPantalla();
                        System.out.println("====== PSICOLOGA =====");
                        System.out.println("1. Estudiantes");
                        System.out.println("2. Acudientes");
                        System.out.println("3. Docentes");
                        System.out.println("4. Solicitudes");
                        System.out.println("5. Volver");
                        opcion = entrada.nextLine();
                        if(opcion.equals("5")){
                            break;
                        }
                        else{
                            if(opcion.equals("1")){
                                subMenuGestionarEstudiantes(false, false, true, false,false);
                            }
                            else{
                                if(opcion.equals("2")){
                                    subMenuGestionarAcudientes(false, true);
                                }
                            }
                        }
                    }
                }
                else{
                    Herramientas.limpiarPantalla();
                    System.out.println("No Se Pudo Entrar al menu Debido A Contraseña Incorrecta");
                    h.pausa();
                }
                break;
            }
        }
        else{
            while(true){
                this.mostrarDocentes();
                docente_id = entradaContraseña.pedirIdDocente();
                contraseña = entradaContraseña.pedirContraseña();
                desbloqueado = gestorDeBloqueo.bloqueoDocente(contraseña, docente_id);
                if(desbloqueado){
                    while(true){
                        Herramientas.limpiarPantalla();
                        System.out.println("==== DOCENTES ====");
                        System.out.println("1. Estudiantes");
                        System.out.println("2. Acudientes");
                        System.out.println("3. Docentes");
                        System.out.println("4. Solicitudes");
                        System.out.println("5. Volver");
                        opcion = entrada.nextLine();
                        if(opcion.equals("5")){
                            break;
                        }
                        else{
                            if(opcion.equals("1")){
                                subMenuGestionarEstudiantes(false,true,false,false,false);
                            }
                            else{
                                if(opcion.equals("2")){
                                    subMenuGestionarAcudientes(false,false);
                                }
                                else{
                                    if(opcion.equals("3")){
                                        subMenuGestionarDocentes(false);
                                    }
                                    else{
                                        if(opcion.equals("4")){
                                            subMenuGestionarSolicitudes(false,true,false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else{
                    Herramientas.limpiarPantalla();
                    System.out.println("Error Al Entrar Al Menu Docente");
                    h.pausa();
                }   
                break;
            }
        }
    }
    public void subMenuAcudientes()
    {   
        while(true){
            this.buscarAcudientePorGradoEstudiante();
            acudiente_id = entradaContraseña.pedirIdAcudiente();
            contraseña = entradaContraseña.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoAcudiente(contraseña,acudiente_id);
            if(desbloqueado){
                while(true){
                    Herramientas.limpiarPantalla();
                    System.out.println("===== ACUDIENTES =====");
                    System.out.println("1. Estudiantes");
                    System.out.println("2. Docentes");
                    System.out.println("3. Acudientes");
                    System.out.println("4. Solicitudes");
                    System.out.println("5. Volver");
                    opcion = entrada.nextLine();
                    if(opcion.equals("5")){
                        break;
                    }
                    else{
                        if(opcion.equals("1")){
                            subMenuGestionarEstudiantes(false,false,false,true,false);
                        }
                        else{
                            if(opcion.equals("2")){
                                subMenuGestionarDocentes(false);
                            }
                            else{
                                if(opcion.equals("3")){
                                    subMenuGestionarAcudientes(false,false);
                                }
                                else{
                                    if(opcion.equals("4")){
                                        subMenuGestionarSolicitudes(false,false,true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Error Al Entrar Al Menu Acudiente");
                h.pausa();
            }
            break;
        }
    }
    public void subMenuEstudiantes()
    {
        while(true){
            Herramientas.limpiarPantalla();
            this.mostrarEstudiantes();
            estudiante_id = entradaContraseña.pedirIdEstudiante();
            contraseña = entradaContraseña.pedirContraseña();
            desbloqueado = gestorDeBloqueo.bloqueoEstudiante(contraseña, estudiante_id);
            if(desbloqueado){
                while(true){
                    Herramientas.limpiarPantalla();
                    System.out.println("===== ESTUDIANTES ======");
                    System.out.println("1. Estudiantes");
                    System.out.println("2. Acudientes");
                    System.out.println("3. Docentes");
                    System.out.println("4. Volver");
                    opcion = entrada.nextLine();
                    if(opcion.equals("4")){
                        break;
                    }
                    else{
                        if(opcion.equals("1")){
                            subMenuGestionarEstudiantes(false, false, false, false,true);
                        }
                        else{
                            if(opcion.equals("2")){
                                subMenuGestionarAcudientes(false,false);
                            }
                            else{
                                if(opcion.equals("3")){
                                    subMenuGestionarDocentes(false);
                                }
                            }
                        }
                    }
                }
            }
            else{
                Herramientas.limpiarPantalla();
                System.out.println("Contraseña Estudiante Incorrecta");
                h.pausa();
            }
            break;
        }
    }
    public void subMenuGestionarEstudiantes(boolean directivo,boolean docente,boolean psicologia,boolean acudiente,boolean estudiante)
    {
        if(directivo){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Agregar Estudiante");
                System.out.println("2. Mostrar Estudiante");
                System.out.println("3. Buscar Estudiante");
                System.out.println("4. Agregar Nota Estudiante");
                System.out.println("5. Mostrar Notas");
                System.out.println("6. Buscar Nota");
                System.out.println("7. Agregar Anotacion");
                System.out.println("8. Mostrar Anotaciones");
                System.out.println("9. Buscar Anotacion");
                System.out.println("10. Actualizar Estudiante");
                System.out.println("11. Mostrar Seguimiento Escolar");
                System.out.println("12. Buscar Seguimiento Escolar");
                System.out.println("13. Servicio Social");
                System.out.println("14. Borrar Estudiante");
                System.out.println("15. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("15")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.agregarEstudiante();
                    }
                    else{
                        if(opcion.equals("2")){
                            this.mostrarEstudiantes();
                        }
                        else{
                            if(opcion.equals("3")){
                                subMenuBuscarEstudiantes();
                            }
                            else{
                                if(opcion.equals("4")){
                                    subMenuAgregarNotaEstudiante();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.mostrarNotas();
                                    }
                                    else{
                                        if(opcion.equals("6")){
                                            this.buscarNota();
                                        }
                                        else{
                                            if(opcion.equals("7")){
                                                this.agregarAnotacion();
                                            }
                                            else{
                                                if(opcion.equals("8")){
                                                    this.mostrarAnotaciones();
                                                }
                                                else{
                                                    if(opcion.equals("9")){
                                                        this.buscarAnotacion();        
                                                    }
                                                    else{
                                                        if(opcion.equals("10")){
                                                            subMenuActualizarInformacionEstudiante();
                                                        }
                                                        else{
                                                            if(opcion.equals("11")){
                                                                this.mostrarSeguimientoEscolar();
                                                            }
                                                            else{
                                                                if(opcion.equals("12")){
                                                                    this.buscarSeguimientoEscolar();
                                                                }
                                                                else{
                                                                    if(opcion.equals("13")){
                                                                        this.mostrarEstudiantes();
                                                                        int estudianteId = entradaContraseña.pedirIdEstudiante();
                                                                        servicioSocial = verificarServicioSocial(estudianteId);
                                                                        grado = this.obtenerGradoEstudiantePorId(estudianteId);
                                                                        if(servicioSocial){
                                                                            subMenuGestionarServicioSocial(true, estudianteId);
                                                                        }
                                                                        else{
                                                                            Herramientas.limpiarPantalla();
                                                                            System.out.println("El Estudiante Actual No Tiene");
                                                                            System.out.println("El Grado Necesario Para Servicio Social");
                                                                            System.out.println("Grado De Estudiante Seleccionado: "+grado+" Se Requiere un grado Superior A Noveno");
                                                                            h.pausa();
                                                                        }
                                                                    }
                                                                    else{
                                                                        if(opcion.equals("14")){
                                                                            this.eliminarEstudiante();
                                                                        }
                                                                    }
                                                                }
                                                            }   
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if(docente){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Estudiantes");
                System.out.println("2. Buscar Estudiantes");
                System.out.println("3. Agregar Nota Estudiante");
                System.out.println("4. Mostrar Nota Estudiante");
                System.out.println("5. Buscar Nota");
                System.out.println("6. Agregar Anotacion");
                System.out.println("7. Mostrar Anotacion");
                System.out.println("8. Buscar Anotacion");
                System.out.println("9. Servicio Social");
                System.out.println("10. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("10")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarEstudiantes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarEstudiantes();
                        }
                        else{
                            if(opcion.equals("3")){
                                subMenuAgregarNotaEstudiante();
                            }
                            else{
                                if(opcion.equals("4")){
                                    this.mostrarNotas();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.buscarNota();
                                    }
                                    else{
                                        if(opcion.equals("6")){
                                            this.agregarAnotacion();
                                        }
                                        else{
                                            if(opcion.equals("7")){
                                            this.mostrarAnotaciones();
                                            }
                                            else{
                                                if(opcion.equals("8")){
                                                    this.buscarAnotacion();
                                                }
                                                else{
                                                    if(opcion.equals("9")){
                                                        this.mostrarEstudiantes();
                                                        int estudianteId = entradaContraseña.pedirIdEstudiante();
                                                        servicioSocial = verificarServicioSocial(estudianteId);
                                                        grado = this.obtenerGradoEstudiantePorId(estudianteId);
                                                        if(servicioSocial){
                                                            subMenuGestionarServicioSocial(true,estudianteId);
                                                        }
                                                        else{
                                                            Herramientas.limpiarPantalla();
                                                            System.out.println("El Estudiante Actual No Tiene");
                                                            System.out.println("El Grado Necesario Para Servicio Social");
                                                            System.out.println("Grado De Estudiante Seleccionado: "+grado+" Se Requiere un grado Superior A Noveno");
                                                            h.pausa();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if(psicologia){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Estudiantes");
                System.out.println("2. Buscar Estudiantes");
                System.out.println("3. Nuevo Seguimiento Escolar");
                System.out.println("4. Mostrar Seguimiento Escolar");
                System.out.println("5. Buscar Seguimiento Escolar");
                System.out.println("6. Servicio Social");
                System.out.println("7. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("7")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarEstudiantes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarEstudiantes();
                        }
                        else{
                            if(opcion.equals("3")){
                                this.añadirSeguimientoEscolar();
                            }
                            else{
                                if(opcion.equals("4")){
                                    this.mostrarSeguimientoEscolar();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.buscarSeguimientoEscolar();
                                    }
                                    else{
                                        if(opcion.equals("6")){
                                            this.mostrarEstudiantes();
                                            int estudianteId = entradaContraseña.pedirIdEstudiante();
                                            servicioSocial = verificarServicioSocial(estudianteId);
                                            grado = this.obtenerGradoEstudiantePorId(estudianteId);
                                            if(servicioSocial){
                                                subMenuGestionarServicioSocial(true,estudianteId);
                                            }
                                            else{
                                                Herramientas.limpiarPantalla();
                                                System.out.println("El Estudiante Actual No Tiene");
                                                System.out.println("El Grado Necesario Para Servicio Social");
                                                System.out.println("Grado De Estudiante Seleccionado: "+grado+" Se Requiere un grado Superior A Noveno");
                                                h.pausa();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if(acudiente || estudiante){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Estudiantes");
                System.out.println("2. Buscar Estudiantes");
                System.out.println("3. Ver Notas");
                System.out.println("4. Buscar Nota");
                System.out.println("5. Ver Anotaciones");
                System.out.println("6. Buscar Anotacion");
                System.out.println("7. Buscar Seguimiento Escolar");
                System.out.println("8. Servicio Social");
                System.out.println("9. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("9")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarEstudiantes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarEstudiantes();
                        }
                        else{
                            if(opcion.equals("3")){
                                this.mostrarNotas();
                            }
                            else{
                                if(opcion.equals("4")){
                                    this.buscarNotaPorIdEstudiante(acudiente, estudiante);
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.mostrarAnotaciones();
                                    }
                                    else{
                                        if(opcion.equals("6")){
                                            this.buscarAnotacionPorIdEstudiante(acudiente,estudiante);
                                        }
                                        if(opcion.equals("7")){
                                            this.buscarSeguimientoEscolarPorIdEstudiante();
                                        }
                                        else{
                                            if(opcion.equals("8")){
                                                int estudianteId;
                                                if(acudiente){
                                                    estudianteId = this.obtenerIdEstudiantePorAcudiente(acudiente_id);
                                                }
                                                else{
                                                    estudianteId = estudiante_id;
                                                }
                                                servicioSocial = this.verificarServicioSocial(estudianteId);
                                                grado = this.obtenerGradoEstudiantePorId(estudianteId);
                                                if(servicioSocial){
                                                    subMenuGestionarServicioSocial(false,estudianteId);
                                                }
                                                else{
                                                    Herramientas.limpiarPantalla();
                                                    System.out.println("El Estudiante Actual No Tiene");
                                                    System.out.println("El Grado Necesario Para Servicio Social");
                                                    System.out.println("Grado De Estudiante Seleccionado: "+grado+" Se Requiere un grado Superior A Noveno");
                                                    h.pausa();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuBuscarEstudiantes()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Buscar Estudiante Por Documento");
        System.out.println("2. Buscar Estudiante Por Nombre");
        System.out.println("3. Buscar Estudiante Por Apellido");
        System.out.println("4. Buscar Estudiante Edad");
        System.out.println("5. Buscar Estudiante Por Grado");
        System.out.println("6. Buscar Estudiante Por Documento De Acudiente");
        System.out.println("7. Buscar Estudiante Por Nombre Acudiente");
        System.out.println("8. Buscar Estudiante Por Apellido Acudiente");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.buscarEstudiantePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.buscarEstudiantePorNombre();
            }
            else{
                if(opcion.equals("3")){
                    this.buscarEstudiantePorApellido();
                }
                else{
                    if(opcion.equals("4")){
                        this.buscarEstudiantePorEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.buscarEstudiantePorGrado();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.buscarEstudiantePorDocumentoAcudiente();
                            }
                            else{
                                if(opcion.equals("7")){
                                    this.buscarEstudiantePorNombreAcudiente();
                                }
                                else{
                                    if(opcion.equals("8")){
                                        this.buscarEstudiantePorApellidoAcudiente();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuActualizarInformacionEstudiante()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Actualizar El Documento De El Estudiante");
        System.out.println("2. Actualizar Nombres De El Estudiante");
        System.out.println("3. Actualizar Apellidos De El estudiante");
        System.out.println("4. Actualizar Edad De Estudiante");
        System.out.println("5. Actualizar Grado De El Estudiante");
        System.out.println("6. Actualizar Contraseña De El Estudiante");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.actualizarInformacionEstudiantePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.actualizarInformacionEstudiantePorNombre();
            }
            else{
                if(opcion.equals("3")){
                    this.actualizarInformacionEstudiantePorApellidos();
                }
                else{
                    if(opcion.equals("4")){
                        this.actualizarInformacionEstudiantePorEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.actualizarInformacionEstudiantePorGrado();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.actualizarInformacionEstudiantePorContraseña();
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuAgregarNotaEstudiante()
    {
        while(true){
            Herramientas.limpiarPantalla();
            for(int i=0;i<12;i++){
                int numero = i+1;
                System.out.println(numero +". "+materias[i]);
            }
            System.out.print("Numero Materia: ");
            opcion = entrada.nextLine();
            if(opcion.equals("1")){
                this.agregarNotaMatematicas();
            }
            else{
                if(opcion.equals("2")){
                    this.agregarNotaFisicaM();
                }
                else{
                    if(opcion.equals("3")){
                        this.agregarNotaFilosofia();
                    }
                    else{
                        if(opcion.equals("4")){
                            this.agregarNotaEduFisica();
                        }
                        else{
                            if(opcion.equals("5")){
                                this.agregarNotaIngles();
                            }
                            else{
                                if(opcion.equals("6")){
                                    this.agregarNotaReligion();
                                }
                                else{
                                    if(opcion.equals("7")){
                                        this.agregarNotaEtica();
                                    }
                                    else{
                                        if(opcion.equals("8")){
                                            this.agregarNotaSociales();
                                        }
                                        else{
                                            if(opcion.equals("9")){
                                                this.agregarNotaCastallano();
                                            }
                                            else{
                                                if(opcion.equals("10")){
                                                    this.agregarNotaConstitucion();
                                                }
                                                else{
                                                    if(opcion.equals("11")){
                                                        this.agregarNotaTecnologia();
                                                    }
                                                    else{
                                                        if(opcion.equals("12")){
                                                            this.agregarNotaCienciasNaturales();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            break;
        }
    }
    public void subMenuGestionarServicioSocial(boolean personalEducativo,int estudianteId)
    {
        if(personalEducativo){
            while(true){
                if(servicioSocial){
                    Herramientas.limpiarPantalla();
                    System.out.println("1. Agregar Horas De Servicio Social");
                    System.out.println("2. Mostrar Horas De Servicio Social");
                    System.out.println("3. Buscar Horas De Servicio Social");
                    System.out.println("4. Eliminar Hora De Servicio Social");
                    System.out.println("5. Volver");
                    opcion = entrada.nextLine();
                    if(opcion.equals("5")){
                        break;
                    }
                    else{
                        if(opcion.equals("1")){
                            this.agregarHorasServicioSocial(estudianteId);
                        }
                        else{
                            if(opcion.equals("2")){
                                this.mostrarHorasDeServicioSocial();
                            }
                            else{
                                if(opcion.equals("3")){
                                    subMenuBuscarHorasDeServicioSocial();
                                }
                                else{
                                    if(opcion.equals("4")){
                                        this.eliminarHorasServicioSocial();
                                    }
                                }
                            }
                        }
                    }
                }
                else{
                    Herramientas.limpiarPantalla();
                    System.out.println("El Estudiante Actual No Tiene");
                    System.out.println("El Grado Necesario Para Servicio Social");
                    h.pausa();
                    break;
                }
            }
        }
        else{
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Horas De Servicio Social");
                System.out.println("2. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("2")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarHorasDeSerivicioSocialPorIdEstudiante(estudianteId);
                    }
                }
            }
        }
    }
    public void subMenuBuscarHorasDeServicioSocial()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Buscar Horas Por Grado");
        System.out.println("2. Buscar Horas Por Nombre");
        System.out.println("3. Buscar Horas Por Apellido");
        System.out.println("4. Buscar Horas Por Documento");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.buscarHorasServicioPorGradoEstudiante();
        }
        else{
            if(opcion.equals("2")){
                this.buscarHorasServicioPorNombreEstudiante();
            }
            else{
                if(opcion.equals("3")){
                    this.buscarHorasServicioPorApellidoEstudiante();
                }
                else{
                    if(opcion.equals("4")){
                        this.buscarHorasServicioPorDocumentoEstudiante();
                    }
                }
            }
        }
    }
    public void subMenuGestionarAcudientes(boolean directivo,boolean psicologia)
    {
        if(directivo){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Agregar Acudiente");
                System.out.println("2. Mostrar Acudientes");
                System.out.println("3. Buscar Acudientes");
                System.out.println("4. Actualizar Informacion Acudientes");
                System.out.println("5. Mostrar Seguimiento Familiar");
                System.out.println("6. Buscar Seguimiento Familiar");
                System.out.println("7. Eliminar Acudiente");
                System.out.println("8. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("8")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.agregarAcudiente();
                    }
                    else{
                        if(opcion.equals("2")){
                            this.mostrarAcudientes();
                        }
                        else{
                            if(opcion.equals("3")){
                                subMenuBuscarAcudientes();
                            }
                            else{
                                if(opcion.equals("4")){
                                    subMenuActualizarInformacionAcudiente();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.mostrarSeguimientoFamiliar();
                                    }
                                    else{
                                        if(opcion.equals("6")){
                                            this.buscarSeguimientoFamiliar();
                                        }
                                        else{
                                            if(opcion.equals("7")){
                                                this.eliminarAcudiente();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if(psicologia){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Acudientes");
                System.out.println("2. Buscar Acudientes");
                System.out.println("3. Nuevo Seguimiento Familiar");
                System.out.println("4. Mostrar Seguimiento Familiar");
                System.out.println("5. Buscar Seguimiento Familiar");
                System.out.println("6. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("6")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarAcudientes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarAcudientes();
                        }
                        else{
                            if(opcion.equals("3")){
                                this.añadirSeguimientoFamiliar();
                            }
                            else{
                                if(opcion.equals("4")){
                                    this.mostrarSeguimientoFamiliar();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.buscarSeguimientoFamiliar();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else{
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Acudientes");
                System.out.println("2. Buscar Acudientes");
                System.out.println("3. Buscar Seguimiento Familiar");
                System.out.println("4. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("4")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarAcudientes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarAcudientes();
                        }
                        else{
                            if(opcion.equals("3")){
                                this.buscarSeguimientoFamiliarPorIdAcudiente();
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuBuscarAcudientes()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Buscar Por Documento");
        System.out.println("2. Buscar Por Nombre");
        System.out.println("3. Buscar Por Apellido");
        System.out.println("4. Buscar Por Edad");
        System.out.println("5. Buscar Por Telefono");
        System.out.println("6. Buscar Por Nombre Acudido");
        System.out.println("7. Buscar Por Apellido Acudido");
        System.out.println("8. Buscar Por Grado Acudido");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.buscarAcudientePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.buscarAcudientePorNombre();
            }
            else{
                if(opcion.equals("3")){
                    this.buscarAcudientePorApellido();
                }
                else{
                    if(opcion.equals("4")){
                        this.buscarAcudientePorEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.buscarAcudientePorTelefono();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.buscarEstudiantePorNombre();
                            }
                            else{
                                if(opcion.equals("7")){
                                    this.buscarEstudiantePorApellido();
                                }
                                else{
                                    if(opcion.equals("8")){
                                        this.buscarEstudiantePorGrado();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuActualizarInformacionAcudiente()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Actualizar Informacion Acudiente Por Documento");
        System.out.println("2. Actualizar Informacion Acudiente Por Nombre");
        System.out.println("3. Actualizar Informacion Acudiente Por Apellido");
        System.out.println("4. Actualizar Informacion Acudiente Por Edad");
        System.out.println("5. Actualizar Informacion Acudiente Por Telefono");
        System.out.println("6. Actualizar Informacion Acudiente Por Contraseña");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.actualizarInformacionAcudientePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.actualizarInformacionAcudientePorNombre();
            }
            else{
                if(opcion.equals("3")){
                    this.actualizarInformacionAcudientePorApellido();
                }
                else{
                    if(opcion.equals("4")){
                        this.actualizarInformacionAcudientePorEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.actualizarInformacionAcudientePorTelefono();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.actualizarInformacionAcudientePorContraseña();
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuGestionarDocentes(boolean directivo)
    {
        if(directivo){
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Agregar Docente");
                System.out.println("2. Mostrar Docentes");
                System.out.println("3. Buscar Docentes");
                System.out.println("4. Actualizar Docentes");
                System.out.println("5. Borrar Docente");
                System.out.println("6. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("6")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.agregarDocente();
                    }
                    else{
                        if(opcion.equals("2")){
                            this.mostrarDocentes();
                        }
                        else{
                            if(opcion.equals("3")){
                                subMenuBuscarDocentes();
                            }
                            else{
                                if(opcion.equals("4")){
                                    subMenuActualizarInformacionDocente();
                                }
                                else{
                                    if(opcion.equals("5")){
                                        this.eliminarDocente();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else{
            while(true){
                Herramientas.limpiarPantalla();
                System.out.println("1. Mostrar Docentes");
                System.out.println("2. Buscar Docentes");
                System.out.println("3. Volver");
                opcion = entrada.nextLine();
                if(opcion.equals("3")){
                    break;
                }
                else{
                    if(opcion.equals("1")){
                        this.mostrarDocentes();
                    }
                    else{
                        if(opcion.equals("2")){
                            subMenuBuscarDocentes();
                        }
                    }
                }
            }
        }
    }
    public void subMenuBuscarDocentes()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Buscar Docente Por Documento");
        System.out.println("2. Buscar Docente Por Nombre");
        System.out.println("3. Buscar Docente Por Apellidos");
        System.out.println("4. Buscar Docente Por Edad");
        System.out.println("5. Buscar Docente Por Materia");
        System.out.println("6. Buscar Docente Por Grado");
        System.out.println("7. Buscar Docente Por Telefono");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.buscarDocentePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.buscarDocentePorNombres();
            }
            else{
                if(opcion.equals("3")){
                    this.buscarDocentesPorApellidos();
                }
                else{
                    if(opcion.equals("4")){
                        this.buscarDocenteEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.buscarDocentePorMateria();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.buscarDocentePorGrado();
                            }
                            else{
                                if(opcion.equals("7")){
                                    this.buscarDocentePorTelefono();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuActualizarInformacionDocente()
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Actualizar Informacion Docente Por Documento");
        System.out.println("2. Actualizar Informacion Docente Por Nombres");
        System.out.println("3. Actualizar Informacion Docente Por Apellidos");
        System.out.println("4. Actualizar Informacion Docente Por Edad");
        System.out.println("5. Actualizar Informacion Docente Por Materia");
        System.out.println("6. Actualizar Informacion Docente Por Grado");
        System.out.println("7. Actualizar Informacion Docente Por Telefono");
        System.out.println("8. Actualizar Informacion Docente Por Contraseña");
        String opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.actualizarInformacionDocentePorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.actualizarInformacionDocentePorNombres();
            }
            else{
                if(opcion.equals("3")){
                    this.actualizarInformacionDocentePorApellidos();
                }
                else{
                    if(opcion.equals("4")){
                        this.actualizarInformacionDocentePorEdad();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.actualizarInformacionDocentePorMateria();
                        }
                        else{
                            if(opcion.equals("6")){
                                this.actualizarInformacionDocentePorGrado();
                            }
                            else{
                                if(opcion.equals("7")){
                                    this.actualizarInformacionDocentePorTelefono();
                                }
                                else{
                                    if(opcion.equals("8")){
                                        this.actualizarInformacionDocentePorContraseña();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void subMenuGestionarSolicitudes(boolean directivo,boolean docente,boolean acudiente)
    {
        if(directivo){
            Herramientas.limpiarPantalla();
            System.out.println("1. Ver Solicitud Docentes");
            System.out.println("2. Ver Solicitud Acudientes");
            System.out.println("3. Eliminar Solicitud");
            System.out.println("4. Responder Solicitud");
            System.out.println("5. Eliminar Respuesta Solicitud");
            opcion = entrada.nextLine();
            if(opcion.equals("1")){
                this.mostrarSolicitudDocentes();
            }
            else{
                if(opcion.equals("2")){
                    this.mostrarSolicitudAcudiente();
                }
                else{
                    if(opcion.equals("3")){
                        this.eliminarSolicitud();
                    }
                    else{
                        if(opcion.equals("4")){
                            this.agregarRespuestaSolicitud();
                        }
                        else{
                            if(opcion.equals("5")){
                                this.eliminarRespuestaSolicitud();
                            }
                        }
                    }
                }
            }
        }
        if(docente){
            Herramientas.limpiarPantalla();
            System.out.println("1. Agregar Solicitud");
            System.out.println("2. Mostrar Respuestas");
            opcion = entrada.nextLine();
            if(opcion.equals("1")){
                this.agregarSolicitudDocente();
            }
            else{
                if(opcion.equals("2")){
                    this.mostrarRespuestaSolicitudDocente();
                }
            }
        }
        if(acudiente){
            Herramientas.limpiarPantalla();
            System.out.println("1. Agregar Solicitud");
            System.out.println("2. Ver Respuesta");
            opcion = entrada.nextLine();
            if(opcion.equals("1")){
                this.agregarSolicitudAcudiente();
            }
            else{
                if(opcion.equals("2")){
                    this.mostrarRespuestaSolicitudAcudiente();
                }
            }
        }
    }
    public void subMenuGestionarDatosDirectivo(String cargo)
    {
        Herramientas.limpiarPantalla();
        System.out.println("1. Actualizar Informacion "+cargo+" Por Documento");
        System.out.println("2. Actualizar Informacion "+cargo+" Por Nombres");
        System.out.println("3. Actualizar Informacion "+cargo+" Por Apellidos");
        System.out.println("4. Actualizar Informacion "+cargo+" Por Telefono");
        System.out.println("5. Actualizar Informacion "+cargo+" Por Contraseña");
        opcion = entrada.nextLine();
        if(opcion.equals("1")){
            this.actualizarInformacionDirectivoPorDocumento();
        }
        else{
            if(opcion.equals("2")){
                this.actualizarInformacionDirectivoPorNombres();
            }
            else{
                if(opcion.equals("3")){
                    this.actualizarInformacionDirectivoPorApellidos();
                }
                else{
                    if(opcion.equals("4")){
                        this.actualizarInformacionDirectivoPorTelefono();
                    }
                    else{
                        if(opcion.equals("5")){
                            this.actualizarInformacionDirectivoPorContraseña();
                        }
                    }
                }
            }
        }
    }
}

public class Main
{
    public static void main(String[] args){
        Menu obj = new Menu();
        obj.menuPrincipal();
    }
}