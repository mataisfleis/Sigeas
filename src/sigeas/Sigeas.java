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
    static ArrayList<ArrayList<String>> asistencia = new ArrayList<>();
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
        asistencia.get(indiceProfesor).add("");

    }
    
    static void crearProfesor(String usuario, String contrasena){
        profesores.add(usuario);
        contrasenas.add(contrasena);
        
        boletas.add(new ArrayList<Integer>());
        nombres.add(new ArrayList<String>());
        apellidosPaterno.add(new ArrayList<String>());
        apellidosMaterno.add(new ArrayList<String>());
        grupos.add(new ArrayList<String>());
        asistencia.add(new ArrayList<String>());
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        
        String opcionMenuInicioDeSesion, usuario, contrasena;
        
        // NOTE: Este usuario es de testeo, una vez implementada la logica de creacion de profesores hay que quitarlo
        crearProfesor("pablo", "tacos_de_carnitas");
        crearAlumno(2026090080, "Pablito", "Garcia", "Diaz", "3IM8", 0);
        crearAlumno(2026090081, "Pablito2", "Garcia2", "Diaz2", "3IM9", 0);
       
        
        // INICIO DE SESION
        do{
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
                    menuModificarProfesor(escaner);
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
                    menuEliminarAlumno(escaner, indiceProfesor);
                    break;
                }
                case "e": {
                    paseDeLista(escaner, indiceProfesor);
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
    
    
    static void menuEliminarAlumno(Scanner escaner, int indiceProfesor){
        String confirmacion, otroAlumno;
        int boletaIngresada, indiceAlumno;
        
        mostrarTitulo("ELIMINAR ALUMNO");
        do{
            if(boletas.get(indiceProfesor).isEmpty()){
                // Si ya no hay alumnos, no hay nada que eliminar
                mensajeError("No hay alumnos registrados.");
                pausar(escaner);
                return;
            }
            
            do{ // Pedimos la boleta hasta que exista en la lista del profesor
                System.out.print("Boleta del alumno a eliminar > ");
                boletaIngresada = validarBoleta(escaner.nextLine());
                indiceAlumno = boletas.get(indiceProfesor).indexOf(boletaIngresada); // -1 si no existe
                if(indiceAlumno == -1){
                    mensajeError("La boleta no existe, intentalo otra vez");
                }
            }while(indiceAlumno == -1);
            
            System.out.println("Boleta: " + boletas.get(indiceProfesor).get(indiceAlumno));
            System.out.println("Nombre: " + nombres.get(indiceProfesor).get(indiceAlumno));
            System.out.println("Apellido Paterno: " + apellidosPaterno.get(indiceProfesor).get(indiceAlumno));
            System.out.println("Apellido Materno: " + apellidosMaterno.get(indiceProfesor).get(indiceAlumno));
            System.out.println("Grupo: " + grupos.get(indiceProfesor).get(indiceAlumno));
            System.out.print("¿Esta seguro que desea eliminar este alumno? (S/N) > ");
            
            do{
                confirmacion = escaner.nextLine().toLowerCase();
                if(!(confirmacion.equals("s") || confirmacion.equals("n"))){
                    mensajeError("Esta opcion no es valida, intente nuevamente");
                }
            }while(!(confirmacion.equals("s") || confirmacion.equals("n")));
            
            if(confirmacion.equals("s")){
                // Quitamos al alumno de todas las listas, los demas se recorren solos
                boletas.get(indiceProfesor).remove(indiceAlumno);
                nombres.get(indiceProfesor).remove(indiceAlumno);
                apellidosPaterno.get(indiceProfesor).remove(indiceAlumno);
                apellidosMaterno.get(indiceProfesor).remove(indiceAlumno);
                grupos.get(indiceProfesor).remove(indiceAlumno);
                
                mensajeExito("Alumno eliminado");
                menuVerAlumnos(indiceProfesor, escaner); // Mostramos como quedo la lista
            }else{
                mensajeExito("Accion cancelada...");
            }
            
            System.out.println("¿Desea eliminar otro alumno? (S/N)");
            do{
                otroAlumno = escaner.nextLine().toLowerCase();
                if(!(otroAlumno.equals("s") || otroAlumno.equals("n"))){
                    mensajeError("Esta opcion no es valida, intente nuevamente");
                }
            }while(!(otroAlumno.equals("s") || otroAlumno.equals("n")));
        }while(otroAlumno.equals("s"));
    }
    
    static void paseDeLista(Scanner escaner, int indiceProfesor){
        String confirmacion, usuarioIngresado = "", contrasenaIngresada = "", cerrarPase = "n";
        int boletaIngresada, indiceAlumno, intentos;
        
        mostrarTitulo("PASE DE LISTA");
        if(boletas.get(indiceProfesor).isEmpty()){
            System.out.println("No hay alumnos registrados.");
            return;
        }
        
        // Una posicion de asistencia por alumno, en el mismo orden que la lista del profesor
        /*
        for(int i = 0; i < boletas.get(indiceProfesor).size(); i++){
            asistencia.add("");
        }
        asistencia
        */
        System.out.print("¿Deseas iniciar el pase de lista? (S/N) > ");
        do{
            confirmacion = escaner.nextLine().toLowerCase();
            if(!(confirmacion.equals("s") || confirmacion.equals("n"))){
                mensajeError("Esta opcion no es valida, intente nuevamente");
            }
        }while(!(confirmacion.equals("s") || confirmacion.equals("n")));
        
        if(confirmacion.equals("n")){
            return;
        }
        
        System.out.println("Para finalizar el pase de asistencia presione 0");
        do{
            cerrarPase = "n";
            
            do{ // Cada alumno coloca su boleta hasta que se escriba 0
                System.out.print("Coloque su boleta para contar su asistencia > ");
                boletaIngresada = validarBoleta(escaner.nextLine());
                if(boletaIngresada != 0){
                    indiceAlumno = boletas.get(indiceProfesor).indexOf(boletaIngresada); // -1 si no existe
                    if(indiceAlumno == -1){
                        mensajeError("La boleta no existe, intentalo otra vez");
                    }else{
                        asistencia.get(indiceProfesor).set(indiceAlumno, "PRESENTE");
                        mensajeExito("Asistencia registrada");
                    }
                }
            }while(boletaIngresada != 0);
            
            // Para cerrar el pase se confirma con el usuario y contraseña del profesor
            System.out.println("Coloque su usuario o presione 0 para cancelar");
            intentos = 0;
            do{
                usuarioIngresado = escaner.nextLine();
                if(!usuarioIngresado.equals("0")){
                    if(!usuarioIngresado.equals(profesores.get(indiceProfesor))){
                        mensajeError("Usuario incorrecto, intente de nuevo");
                        intentos++;
                        if(intentos >= 3){
                            mensajeError("Demasiados intentos");
                        }
                    }else{
                        intentos = 0;
                        System.out.println("Coloque su contraseña para confirmar la accion");
                        do{
                            contrasenaIngresada = escaner.nextLine();
                            if(!contrasenaIngresada.equals(contrasenas.get(indiceProfesor))){
                                mensajeError("Contraseña incorrecta, intente de nuevo");
                                intentos++;
                                if(intentos == 3){
                                    mensajeError("Demasiados intentos");
                                }
                            }else{
                                System.out.print("¿Seguro que quiere finalizar el pase de lista? (S/N) > ");
                                do{
                                    cerrarPase = escaner.nextLine().toLowerCase();
                                    if(!(cerrarPase.equals("s") || cerrarPase.equals("n"))){
                                        mensajeError("Esta opcion no es valida, intente nuevamente");
                                    }
                                }while(!(cerrarPase.equals("s") || cerrarPase.equals("n")));
                            }
                        }while(!contrasenaIngresada.equals(contrasenas.get(indiceProfesor)) && intentos < 3);
                    }
                }
            }while(!usuarioIngresado.equals("0") && !usuarioIngresado.equals(profesores.get(indiceProfesor)) && intentos < 3);
            // Si cancelo, se equivoco 3 veces o dijo que no, se vuelve a pasar lista
        }while(!cerrarPase.equals("s"));
        
        // Todo el que no quedo como presente se marca como ausente
        for(int i = 0; i < boletas.get(indiceProfesor).size(); i++){
            if(!asistencia.get(indiceProfesor).get(i).equals("PRESENTE")){
                asistencia.get(indiceProfesor).set(i, "AUSENTE");
            }
        }
        
        // Mostramos la lista final con la asistencia de cada alumno
        for(int i = 0; i < boletas.get(indiceProfesor).size(); i++){
            System.out.println("Boleta: " + boletas.get(indiceProfesor).get(i));
            System.out.println("Nombre: " + nombres.get(indiceProfesor).get(i));
            System.out.println("Apellido Paterno: " + apellidosPaterno.get(indiceProfesor).get(i));
            System.out.println("Apellido Materno: " + apellidosMaterno.get(indiceProfesor).get(i));
            System.out.println("Grupo: " + grupos.get(indiceProfesor).get(i));
            System.out.println("Asistencia: " + asistencia.get(indiceProfesor).get(i));
            System.out.println("-------------------");
        }
        // TODO: Generar reporte de asistencias
        
        for(int i = 0; i < asistencia.get(indiceProfesor).size(); i++){
            
        }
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
    
    static void menuModificarProfesor(Scanner escaner){
        String profesor = "", contrasena = "", opcionModificarProfesor = "";
        int indiceProfesor = -1, numeroProfesor;
        
        mostrarTitulo("MODIFICAR PROFESOR");
        if(profesores.isEmpty()){
            System.out.println("No hay profesores registrados.");
            pausar(escaner);
            return;
        }
        
        do{
            if(!opcionModificarProfesor.equals("d")){ // Si eligio reingresar datos, seguimos con el mismo profesor
                indiceProfesor = -1;
                do{
                    for(int i = 0; i < profesores.size(); i++){
                        System.out.println("   No. de profesor: #" + (i + 1));
                        System.out.println("   Usuario: " + profesores.get(i));
                        System.out.println("   Contraseña: " + contrasenas.get(i));
                        System.out.println("----------------------");
                    }
                    System.out.print("Ingrese el numero del profesor que desea modificar. Ej. 1 > ");
                    numeroProfesor = validarBoleta(escaner.nextLine()); // Solo la usamos para convertir a entero, -1 si no es numero
                    if(numeroProfesor >= 1 && numeroProfesor <= profesores.size()){
                        indiceProfesor = numeroProfesor - 1;
                        System.out.println("Profesor encontrado:");
                        System.out.println("Usuario: " + profesores.get(indiceProfesor));
                        System.out.println("Contraseña: " + contrasenas.get(indiceProfesor));
                    }else{
                        mensajeError("El profesor no existe, intenta de nuevo");
                    }
                }while(indiceProfesor == -1);
            }
            
            boolean esDatoValido;
            do{ // Si solo presiona ENTER se queda el usuario que ya tenia
                esDatoValido = true;
                System.out.println("Si quiere conservar el mismo dato, solo presione ENTER");
                System.out.print("Nuevo usuario (Minimo 5 caracteres) > ");
                profesor = escaner.nextLine();
                if(profesor.equals("")){
                    profesor = profesores.get(indiceProfesor);
                }else if(!esUsuarioValido(profesor)){
                    mensajeError("Usuario invalido");
                    esDatoValido = false;
                }else if(profesores.contains(profesor) && !profesor.equals(profesores.get(indiceProfesor))){
                    mensajeError("Ese usuario ya existe");
                    esDatoValido = false;
                }
            }while(!esDatoValido);
            
            do{ // Si solo presiona ENTER se queda la contraseña que ya tenia
                esDatoValido = true;
                System.out.println("Si quiere conservar el mismo dato, solo presione ENTER");
                System.out.print("Nueva contraseña (Minimo 5 caracteres) > ");
                contrasena = escaner.nextLine();
                if(contrasena.equals("")){
                    contrasena = contrasenas.get(indiceProfesor);
                }else if(!esContrasenaValida(contrasena)){
                    mensajeError("Contraseña invalida");
                    esDatoValido = false;
                }
            }while(!esDatoValido);
            
            System.out.println("Datos capturados, elija una accion: ");
            System.out.println("a) Guardar datos y salir");
            System.out.println("b) Guardar datos y modificar otro profesor");
            System.out.println("c) Salir sin guardar datos");
            System.out.println("d) Reingresar datos del profesor");
            
            do{
                System.out.print("Elija una accion: ");
                opcionModificarProfesor = escaner.nextLine().toLowerCase();
                if (!("a".equals(opcionModificarProfesor) || "b".equals(opcionModificarProfesor) || "c".equals(opcionModificarProfesor) || "d".equals(opcionModificarProfesor))) {
                    mensajeError("Opcion invalida. Elige a, b, c o d.");
                }
            }while(!("a".equals(opcionModificarProfesor) || "b".equals(opcionModificarProfesor) || "c".equals(opcionModificarProfesor) || "d".equals(opcionModificarProfesor)));
            
            if(opcionModificarProfesor.equals("a") || opcionModificarProfesor.equals("b")){ // Si se desea guardar los datos
                profesores.set(indiceProfesor, profesor);
                contrasenas.set(indiceProfesor, contrasena);
                mensajeExito("Datos guardados exitosamente");
            }else if(opcionModificarProfesor.equals("c")){
                mensajeExito("Los datos ingresados no se guardaran");
            }
        }while(!(opcionModificarProfesor.equals("a") || opcionModificarProfesor.equals("c"))); // Si se desea salir
        
        // Para revisar los cambios
        for(int i = 0; i < profesores.size(); i++){
            System.out.println((i + 1) + ". Usuario: " + profesores.get(i));
            System.out.println("   Contraseña: " + contrasenas.get(i));
            System.out.println("----------------------");
        }
        pausar(escaner);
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
