package sigeas;

import java.util.ArrayList;
import java.util.Scanner;




public class Sigeas {
    // ALUMNOS
    static ArrayList<ArrayList<Integer>> boletas = new ArrayList<>();   
    static ArrayList<ArrayList<String>> nombres = new ArrayList<>();   
    static ArrayList<ArrayList<String>> apellidosPaterno = new ArrayList<>();   
    static ArrayList<ArrayList<String>> apellidosMaterno = new ArrayList<>();   
    static ArrayList<ArrayList<String>> grupos = new ArrayList<>();   
    // PROFESORES
    static ArrayList<String> profesores = new ArrayList<>();
    static ArrayList<String> contrasenas = new ArrayList<>();
    // ADMINISTRADOR
    static final String CONTRASENA_ADMINISTRADOR = "MeiMei2077";
            
    static void crearAlumno(int boleta, String nombre, String apellidoPaterno, String apellidoMaterno, String grupo, int indiceProfesor){
        boletas.get(indiceProfesor).add(boleta);
        nombres.get(indiceProfesor).add(nombre);
        apellidosPaterno.get(indiceProfesor).add(apellidoPaterno);
        apellidosMaterno.get(indiceProfesor).add(apellidoMaterno);
        grupos.get(indiceProfesor).add(grupo);

    }
    
    static void crearProfesor(String usuario, String contrasena){
        profesores.add(usuario);
        contrasenas.add(contrasena);
        
        boletas.add(new ArrayList<Integer>());
        nombres.add(new ArrayList<String>());
        apellidosPaterno.add(new ArrayList<String>());
        apellidosMaterno.add(new ArrayList<String>());
        grupos.add(new ArrayList<String>());
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        
        String opcionMenuInicioDeSesion, usuario, contrasena;
        
        // NOTE: Este usuario es de testeo, una vez implementada la logica de creacion de profesores hay que quitarlo
        crearProfesor("pablo", "tacos_de_carnitas");
        
        // INICIO DE SESION
        do{
            
//            System.out.println("INICIO DE SESION");
//            System.out.println("a) Iniciar sesion como profesor");
//            System.out.println("b) Iniciar sesion como administrador");
//            System.out.println("c) Salir");
            mostrarMenu("INICIO DE SESION",
                    "a) Iniciar sesion como profesor",
                    "b) Iniciar sesion como administrador",
                    "c) Salir"
                    );
            System.out.print("Elige una opcion > ");
            opcionMenuInicioDeSesion = escaner.nextLine().toLowerCase();
            
            switch(opcionMenuInicioDeSesion){
                case "a": {
                    int indiceProfesor;
                    
                    System.out.print("Usuario > ");
                    usuario = escaner.nextLine();
                    System.out.print("Contraseña > ");
                    contrasena = escaner.nextLine();
                    indiceProfesor = iniciarSesion(usuario, contrasena);
                    
                    if(indiceProfesor != -1){ // Si si existe el usuario y su contraseña coincide con la contraseña dada
                        limpiar();  // Limpiar consola
                        mensajeExito("Acceso permitido"); 
                        menuProfesores(escaner, indiceProfesor); // Menu profesores
                    }else{
                        mensajeError("Usuario y/o contraseña incorrectos");
                    }
                    break;
                }
                
                case "b": {
                    System.out.print("Contraseña > ");
                    contrasena = escaner.nextLine();
                    if(contrasena.equals(CONTRASENA_ADMINISTRADOR)){
                        limpiar();
                        mensajeExito("Acceso permitido");
                        menuAdministrador(escaner); // Menu administrador
                    }else{
                        mensajeError("Acceso denegado");
                    }
                    break;
                }
                
                case "c": {
                    escaner.close();
                    break;
                }
                default:
                    System.out.println("Opcion desconocida");
            }
        }while(!opcionMenuInicioDeSesion.equals("c"));
    }
    
    static void menuAdministrador(Scanner escaner){
        String opcionMenuAdministrador;
        do{ 
            mostrarMenu("MENU ADMINISTRADOR",
                    "a) Consultar lista de profesores",
                    "b) Agregar profesores",
                    "c) Modificar datos de un profesor",
                    "d) Eliminar un profesor",
                    "e) Salir al menu de inicio de sesion"
                    );
            System.out.print("Elige una opcion > ");
            opcionMenuAdministrador = escaner.nextLine().toLowerCase();
            
            switch(opcionMenuAdministrador){
                case "a":{
                    menuVerProfesores(escaner);
                    break;
                }
                case "b":{
                    menuCrearProfesor(escaner);
                    break;
                }
                case "c":{
                    // TODO: Modificar profesor
                    break;
                }
                case "d": {
                    // TODO: Eliminar profesor
                    break;
                }
                case "e": break; // Salir
                default: {
                    mensajeError("Opcion invalida");
                    pausar(escaner);
                }
                limpiar();
            }
        }while(!opcionMenuAdministrador.equals("e"));
        
    }
    
    //Funciones como administrador
    //Funcion de VerProfesores
    static void menuVerProfesores(Scanner escaner){
        mostrarTitulo("PROFESORES");
        if(profesores.size() <= 0){
            System.out.println("No hay profesores registrados");
            pausar(escaner);
            return;
        }
        System.out.println("======================================================");   
        for (int i =0; i < profesores.size(); i++){
            System.out.println("Usuario: " + profesores.get(i));
            System.out.println("Alumnos registrados en su clase: " + boletas.get(i).size());
            System.out.println("======================================================");   
        }
        System.out.println("Total: " + profesores.size() + " profesores");
        pausar(escaner);
    }
    
    static void menuProfesores(Scanner escaner, int indiceProfesor){
        String opcionMenuProfesores;
        do {
            mostrarMenu("MENU PROFESORES",
                    "a) Consultar lista de alumnos",
                    "b) Añadir alumno",
                    "c) Modificar datos de un alumno",
                    "d) Eliminar alumno",
                    "e) Iniciar pase de asistencia",
                    "f) Volver al menu de inicio de sesion"
                    );
            System.out.print("Elige una opcion > ");
            opcionMenuProfesores = escaner.nextLine().toLowerCase();
            
            switch(opcionMenuProfesores){
                case "a": {
                    menuVerAlumnos(indiceProfesor, escaner);
                    break;
                }
                case "b": {
                    menuCrearAlumno(escaner, indiceProfesor);
                    break;
                }
                case "c": {
                    // TODO: Modificar datos de un alumno
                    break;
                }
                case "d": {
                    //TODO: Eliminar alumno
                    break;
                }
                case "e": {
                    //TODO: Pase de asistencia
                    break;
                }
                case "f": break; // Salida
                default: {
                    mensajeError("Opcion desconocida");
                    pausar(escaner);
                }
            }
            limpiar();
        }while(!opcionMenuProfesores.equals("f"));
    }
    
    // MENU CREAR ALUMNOS
    static void menuCrearAlumno(Scanner escaner, int indiceProfesor){
        int boletaAlumno;
        String nombreAlumno, apellidoPaternoAlumno, apellidoMaternoAlumno, grupoAlumno, opcionCrearAlumno;
        mostrarTitulo("REGISTRAR ALUMNO");
        do{
            boolean esBoletaValida;
            do { // Validamos que la boleta recibida sea un entero mayor a cero
                esBoletaValida = true;
                System.out.print("Boleta > ");
                boletaAlumno = validarBoleta(escaner.nextLine()); // Llamamos a la funcion para validar boleta
                if(boletaAlumno < 1){ // Si la boleta es invalida, lo notificamos
                    mensajeError("Boleta invalida");
                    esBoletaValida = false;
                }
                for(int i = 0; i < boletas.size(); i++){
                    if(boletas.get(i).contains(boletaAlumno)){
                        mensajeError("Esa boleta ya esta registrada");
                        esBoletaValida = false;
                    }
                }
            }while(!esBoletaValida);
            
            do{
                System.out.print("Nombres (Maximo 3) > ");
                nombreAlumno = escaner.nextLine().trim();
                if(!esNombreValido(nombreAlumno)){
                    mensajeError("Nombre invalido");
                }
            }while(!esNombreValido(nombreAlumno));
            
            do{
                System.out.print("Apellido paterno > ");
                apellidoPaternoAlumno = escaner.nextLine().trim();
                if(!esApellidoValido(apellidoPaternoAlumno)){
                    mensajeError("Apellido paterno invalido");
                }
            }while(!esApellidoValido(apellidoPaternoAlumno));
            
            
            do{System.out.print("Apellido materno > ");
                apellidoMaternoAlumno = escaner.nextLine().trim();
                if(!esApellidoValido(apellidoMaternoAlumno)){
                    mensajeError("Apellido materno invalido");
                }
            }while(!esApellidoValido(apellidoMaternoAlumno));
            do{
                System.out.print("Grupo > ");
                grupoAlumno = escaner.nextLine().trim();
                if(!esGrupoValido(grupoAlumno)){
                    mensajeError("Grupo invalido");
                }
            }while(!esGrupoValido(grupoAlumno));
            
            System.out.println("Datos capturados, elija una accion: ");
            System.out.println("a) Guardar datos y salir");
            System.out.println("b) Guardar datos y agregar un nuevo alumno");
            System.out.println("c) Salir sin guardar datos");
            System.out.println("d) Reingresar datos del alumno");
            
            do{
                System.out.print("Elige una accion: ");
                opcionCrearAlumno = escaner.nextLine().toLowerCase();
                if (!("a".equals(opcionCrearAlumno) || "b".equals(opcionCrearAlumno) || "c".equals(opcionCrearAlumno) || "d".equals(opcionCrearAlumno))) {
                    mensajeError("Opcion invalida. Elige a, b, c o d.");
                }
            }while(!("a".equals(opcionCrearAlumno) || "b".equals(opcionCrearAlumno) || "c".equals(opcionCrearAlumno) || "d".equals(opcionCrearAlumno)));
            if(opcionCrearAlumno.equals("a") || opcionCrearAlumno.equals("b")){ // Si se desea guardar los datos
                crearAlumno(boletaAlumno, nombreAlumno, apellidoPaternoAlumno, apellidoMaternoAlumno, grupoAlumno, indiceProfesor); 
            }
        
        }while(!(opcionCrearAlumno.equals("a") || opcionCrearAlumno.equals("c"))); // Si se desea salir
    }
    
    //Funcion VER ALUMNOS
    static void menuVerAlumnos(int indiceProfesor, Scanner escaner){
        mostrarTitulo("ALUMNOS");
        if(boletas.get(indiceProfesor).size() <= 0){
            System.out.println("No hay alumnos registrados");
            pausar(escaner);
            return;
        }
        System.out.println("======================================================");                
        for(int i = 0; i < boletas.get(indiceProfesor).size(); i++){
            
            System.out.println("Boleta: " + boletas.get(indiceProfesor).get(i)); 
            System.out.println("Nombre: " + nombres.get(indiceProfesor).get(i));  
            System.out.println("Apellido Paterno: "+ apellidosPaterno.get(indiceProfesor).get(i));
            System.out.println("Apellido Materno: "+ apellidosMaterno.get(indiceProfesor).get(i));
            System.out.println("Grupo: " + grupos.get(indiceProfesor).get(i));
            System.out.println("======================================================");                
        }
        System.out.println("Total: " + boletas.get(indiceProfesor).size() + " alumnos");
        pausar(escaner);
    }
    
    // MENU CREAR PROFESORES
    static void menuCrearProfesor(Scanner escaner){
        String profesor, contrasena, opcionCrearProfesor;
        
        mostrarTitulo("REGISTRAR PROFESORES");
        do{
            do{
                System.out.print("Usuario (Minimo 5 caracteres) > ");
                profesor = escaner.nextLine();
                if(!esUsuarioValido(profesor)){
                    mensajeError("Usuario invalido");
                }else if(profesores.contains(profesor)){
                    mensajeError("Ese usuario ya existe");
                }
            }while(!esUsuarioValido(profesor) || profesores.contains(profesor));
            do{
                System.out.print("Contraseña (Minimo 5 caracteres) > ");
                contrasena = escaner.nextLine();
                if(!esContrasenaValida(contrasena)){
                    mensajeError("Contraseña invalida");
                }
            }while(!esContrasenaValida(contrasena));

            System.out.println("Datos capturados, elija una accion: ");
            System.out.println("a) Guardar datos y salir");
            System.out.println("b) Guardar datos y agregar un nuevo profesor");
            System.out.println("c) Salir sin guardar datos");
            System.out.println("d) Reingresar datos del profesor");

            do{
                System.out.print("Elige una accion > ");
                opcionCrearProfesor = escaner.nextLine().toLowerCase();
                if (!("a".equals(opcionCrearProfesor) || "b".equals(opcionCrearProfesor) || "c".equals(opcionCrearProfesor) || "d".equals(opcionCrearProfesor))) {
                    mensajeError("Opcion invalida. Elige a, b, c o d.");
                }
            }while(!("a".equals(opcionCrearProfesor) || "b".equals(opcionCrearProfesor) || "c".equals(opcionCrearProfesor) || "d".equals(opcionCrearProfesor)));
            if(opcionCrearProfesor.equals("a") || opcionCrearProfesor.equals("b")){ // Si se desea guardar los datos
                crearProfesor(profesor, contrasena);
            }
        }while(!(opcionCrearProfesor.equals("a") || opcionCrearProfesor.equals("c")));
    }
    
    // Valida si la boleta es valida, retorna un int de la boleta si es valida, y -1 si es invalida
    static int validarBoleta(String boleta){
        int boletaAlumno;
        try {
           boletaAlumno = Integer.parseInt(boleta);
        }catch(NumberFormatException e){
            return -1;
        }
        
        return boletaAlumno;
    }
    
    // Obtener el indice del profesor segun el inicio de sesion, retorna -1 si no se encuentra un usuario con esas caracteristicas
    static int iniciarSesion(String usuario, String contrasena){
       int indiceProfesor = profesores.indexOf(usuario);
       if(indiceProfesor == -1 || !contrasenas.get(indiceProfesor).equals(contrasena)) return -1;
       return indiceProfesor;
    }
    
    static boolean esNombreValido(String nombre){
        String regexNombre = "^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]+( [a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]+){0,2}$";
        
        return nombre.matches(regexNombre);
    }
    
    static boolean esApellidoValido(String apellido){
        String regexApellido = "^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]+( [a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]+){0,2}$";
        
        return apellido.matches(regexApellido);
    }
    
    static boolean esGrupoValido(String grupo){
        String regexGrupo = "^[1-6]I[MV](?:[1-9]|1[0-9]|20)$";
        return grupo.matches(regexGrupo);
    }
    
    static boolean esUsuarioValido(String usuario){
        String regexUsuario= "^\\S{5,}$";
        return usuario.matches(regexUsuario);
    }
    
    static boolean esContrasenaValida(String contrasena){
        String regexContrasena = "^\\S{5,}$";
        return contrasena.matches(regexContrasena);
    }
    
    // FUNCIONES DECORATIVAS
    
    static final String RESET = "\u001B[0m";
    static final String ROJO = "\u001B[31m";
    static final String VERDE = "\u001B[32m";
    static final String AMARILLO = "\u001B[33m";
    static final String CIAN = "\u001B[36m";
    
    static void mostrarTitulo(String titulo){
        String linea = "";
        for(int i = 0; i < titulo.length() + 4 ; i++){
            linea += "=";
        }
        System.out.println(CIAN + "╔" + linea + "╗");
        System.out.println("║  " + titulo + "  ║");
        System.out.println("╚" + linea + "╝" + RESET);
    }
    
    static void mensajeError(String mensaje){
        System.out.println(ROJO + "❌️ ERROR: " + mensaje + RESET);
    }
    static void mensajeExito(String mensaje){
        System.out.println(VERDE + "✅️ " + mensaje + RESET);
    }
    
    static void pausar(Scanner escaner){
        System.out.println("\nPresiona ENTER para continuar...");
        escaner.nextLine();
    }
    
    static void mostrarMenu(String titulo, String ...mensajes){
        mostrarTitulo(titulo);
        for(int i = 0; i < mensajes.length; i++){
            System.out.println(mensajes[i]);
        }
    }
    static void limpiar(){
        System.out.print("\033[H\033[2J");
    }
}
