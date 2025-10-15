package service;

import dao.BookDao;
import model.BookModel;

import java.sql.SQLException;
import java.util.List;

public class BookService {

    // El Service se comunica con el DAO
    private final BookDao bookDao;
    BookModel book;

    public BookService() {
        this.bookDao = new BookDao();
    }

    // --- CREATE/SAVE (Incluye validación de stock inicial) ---
    public String registerNewBook(int isbn, String title, String author, String category, int copiesAvailable, double referencePrice) {
        // Validación de lógica de negocio: stock inicial no puede ser negativo
        if (copiesAvailable < 0) {
            return "Error: El número de ejemplares disponibles no puede ser negativo.";
        }

        // Asignar ejemplaresDisponibles igual a ejemplaresTotales y activo por defecto
        try {
            // El DAO asume que copiesAvailable = ejemplaresTotales en el registro inicial.
            // Asumimos que isActive es true al registrar.
            bookDao.createBook(isbn, title, author, category, copiesAvailable, referencePrice, true);
            return "Libro registrado con éxito (ISBN: " + isbn + ").";
        } catch (SQLException e) {
            // Se puede hacer validación de ISBN duplicado aquí si el DAO la lanza.
            return "Error al registrar el libro en la base de datos: " + e.getMessage();
        }
    }

    // --- READ/FIND ALL (Coordinación) ---
    public List<BookModel> getAllBooks() {
        return bookDao.getAll();
    }

    // --- READ/FIND BY ID (Coordinación) ---
    public BookModel getBookById(int id) {
        return bookDao.findById(id);
    }

    // --- UPDATE (Validación + Coordinación) ---
    public String updateBookDetails() {
        // Validación: El stock disponible no debe ser menor a cero.
        if (book.getCopiesAvailable() < 0) {
            return "Error de validación: El stock disponible no puede ser negativo.";
        }

        boolean updated = bookDao.updateBookById(book);

        if (updated) {
            return "Libro con ISBN " + book.getIsbn() + " actualizado con éxito.";
        } else {
            return "Error: No se encontró el libro o no se pudo actualizar.";
        }
    }

    // --- DELETE (Coordinación) ---
    public String deleteBook(int isbn) {
        try {
            bookDao.delete(isbn);
            return "Libro con ISBN " + isbn + " eliminado correctamente.";
        } catch (Exception e) {
            return "Error al eliminar el libro: " + e.getMessage();
        }
    }
}
