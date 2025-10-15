package view;

import service.BookService;
import service.LoanService;
import service.UserService;

import javax.swing.*;
import java.awt.print.Book;
import java.util.List;

public class LibraryView {

    private BookService bookService = new BookService();
    private LoanService loanService = new LoanService();
    private UserService userService = new UserService();



    public void start() {
        int option;
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog("""
                === LIBRONOVA ===
                1. Crear Libro
                2. Ver Libros
                3. Actualizar Libro
                2. Ver prestamos
                3. Ver usuarios
                4. Ver préstamos
                0. Salir
                """));

            switch (option) {
                case 1 -> bookService.registerNewBook();
                case 2 -> bookService.getAllBooks();
                case 3 -> bookService.updateBookDetails();
                case 4 -> loanService.;
            }
        } while (option != 0);
    }


}
