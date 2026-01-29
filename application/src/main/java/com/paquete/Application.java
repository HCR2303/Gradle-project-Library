package com.paquete;

import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.User;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Optional;


public class Application{
    public static LibaryService service=LibaryService.getInstance();


    public static void main(String[] args) throws Exception {
        System.out.println("Bienvenido a la Biblioteca JAVA by HCR");
        boolean continuar=true;
        boolean r;
        r=questionYN("¿Eres usuario registrado?");
        // Asegúrate de que 'continuar' empiece en true
        while (continuar) {

            if (r) { // r = true significa "Quiero hacer Login"
                String nickName = stringSolicitude("Ingrese su NickName");
                String password = stringSolicitude("Introduzca su Password");
                Optional<User> currentUser = service.signInUser(nickName, password);

                if (currentUser.isPresent()) {
                    // --- LOGIN EXITOSO ---
                    System.out.println("¡Bienvenido " + nickName + "!");
                    boolean sesionActiva = true; // Bucle interno para el menú del usuario

                    while (sesionActiva) {
                        int selection = printOptions("MENU PRINCIPAL",
                                "Opciones para usuario",
                                "Gestión de usuarios",
                                "Gestión de libros",
                                "Cerrar Sesión",   // Opción 4 explícita
                                "Salir de la App"); // Opción 0

                        switch (selection) {
                            case 1:
                                menuUsuarios(currentUser.get());
                                break;
                            case 2:
                                gestionUsuarios(currentUser.get());
                                break;
                            case 3:
                                gestionLibros();
                                break;
                            case 4: // Cerrar Sesión
                                System.out.println("Cerrando sesión...");
                                sesionActiva = false;
                                r = true;
                                break;
                            case 0: // Salir de la App
                                service.shutdown();
                                sesionActiva = false;
                                continuar = false;
                                break;
                            default:
                                System.out.println("Opción no válida");
                        }
                    }

                } else {
                    // --- LOGIN FALLIDO ---
                    System.out.println("Usuario o contraseña incorrectos.");


                    boolean intentarDeNuevo = questionYN("¿Deseas intentar ingresar nuevamente?");

                    if (!intentarDeNuevo) {

                        r = false;
                    }
                }

            } else {
                // --- BLOQUE DE REGISTRO (r = false) ---
                boolean deseaRegistrarse = questionYN("¿Desea registrarse en el sistema?");

                if (deseaRegistrarse) {
                    String name = stringSolicitude("Nombre");
                    String userName = stringSolicitude("NickName");
                    String email = stringSolicitude("e-mail");
                    String password = stringSolicitude("Password");

                    service.registerUser(name, userName, email, password);



                    System.out.println("¡Registro exitoso! Ahora inicia sesión.");
                    r = true; // IMPORTANTE: Después de registrar, lo mandamos al Login automáticamente
                } else {

                    continuar = false;
                }
            }
        }
        System.out.println("Hasta luego, vuelva pronto");

    }
    public static boolean questionYN(String question) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        boolean result=false;
        boolean salir=true;
        while (salir){
            String response="";

            System.out.print(question + " (S/N): ");
            response = reader.readLine();
            response= String
                    .valueOf(response.charAt(0))
                    .toLowerCase();
            System.out.println("\n");
            if (response.equals("s") || response.equals("n")){
                salir=false;
                if (response.equals("s")){
                    result=true;
                }
            }
        }
        return result;
    }
    //Se utiliza para realizar peticiones y guardar respuesta
    private static String stringSolicitude(String solicitude) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        Optional<String> response=Optional.empty();
        while (response.isEmpty()){

            System.out.print(solicitude + ": ");
            response = Optional.of(String.valueOf(reader.readLine()));
        }
        return response.get().toLowerCase().trim();
    }
    public static int printOptions(String menuTitle, String... options) throws IOException {
        System.out.println("\n--- " + menuTitle + " ---");


        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.println("0. Cancelar / Regresar");

        while (true) {
            try {
                String entrada= stringSolicitude("Elige una opción").trim();
                int selection = Integer.parseInt(entrada);
                if (selection == 0) {
                    return 0;
                }
                if (selection > 0 && selection <= options.length) {
                    return selection;
                }
                System.out.println("Opción fuera de rango. Intenta de nuevo.");

            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
            }
        }
    }

    public static void menuUsuarios(User user) throws IOException {
        int opcion= printOptions("MENU PARA USUARIOS",
                "Préstamo de libro",   //1
                "Devolver libro",               //2
                "Buscar libro por titulo",       //3
                "Ver préstamos");               //4
        int id;
        switch (opcion) {
            case 1:
                id=Integer.parseInt(stringSolicitude("Ingresa el ID del libro que deseas").trim());
                service.borrowBooktoUser(user,id);
                break;
            case 2:
                id =Integer.parseInt(stringSolicitude("Ingresa el ID del libro que deseas devolver").trim());
                service.returnBook(user,id);
                break;
            case 3:
                String r=stringSolicitude("Introduzca el título del libro");
                List<Book> books1=service.booksByTitle(r);
                if (books1.size()>0){
                    for(Book book:books1){
                        System.out.println(book.toString());
                    }
                }else {
                    System.out.println("No se encontraron coincidencias");
                }
                break;
            case 4:
                List<Book> books2=service.borrowedUserBooks(user.getId());
                if(books2.size()>0){
                    for(Book book:books2){
                        System.out.println(book.toString());
                    }
                }else {
                    System.out.println("No tiene adeudos pendientes");
                }
                break;
        }
    }
    public static void gestionUsuarios(User user) throws Exception {
        int opcion = printOptions("MENU PARA USUARIOS",
                "Eliminar cuenta",         //1
                "Cambiar contraseña",               //2
                "Cambiar nombre de usuario");       //3

        switch (opcion) {
            case 1:
                service.deleteUser(user.getId());
                break;
            case 2:
                String newPass=stringSolicitude("Introduzca nuevo password");
                service.setUserPassword(user,newPass);
                break;
            case 3:
                String newNick=stringSolicitude("Introduzca nuevo nombre de usuario");
                service.setUserPassword(user,newNick);
                break;
        }
    }

    public static void gestionLibros() throws Exception {
        int opcion = printOptions("MENU PARA USUARIOS",
                "Eliminar Libro",  //1
                "Agregar Libro",            //2
                "Modificar datos");         //3
        int idBook;
        switch (opcion) {
            case 1:
                idBook=Integer.parseInt(stringSolicitude("Ingresa el ID del libro"));
                if (service.deleteBook(idBook)){
                    System.out.println("Se eliminó exitosamente");
                }else {
                    System.out.println("Error: el libro no existe");
                }
                break;
            case 2:
                String name=stringSolicitude("Introduzca el título de libro");
                String nameAuthor=stringSolicitude("Introduzca el nombre de autor");
                String LNameAuthor=stringSolicitude("Introduzca el apellido de la autor");
                Author author=new Author(nameAuthor,LNameAuthor);
                int year=Integer.parseInt(stringSolicitude("Introduzca el año de publicación"));
                String isbn=stringSolicitude("Introduzca el ISBN");
                int stock=Integer.parseInt(stringSolicitude("Introduzca el stock de libros"));
                Book book=new Book(name,author,year,isbn,stock);
                if (service.registerBook(book)){
                    System.out.println("Libro registrado exitosamente");
                }else {
                    System.out.println("Ocurrió un error o el libro ya existe");
                }
                break;
            case 3:
                idBook=Integer.parseInt(stringSolicitude("Ingresa el ID del libro"));
                service.deleteBook(idBook);
                opcion=2;
                break;
        }
    }
}
