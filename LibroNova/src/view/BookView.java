package view;

import model.BookModel;

import javax.swing.*;
import java.util.List;

public class BookView {

    // Helper para mostrar un listado de libros en formato de tabla
    public String formatBooksToTable(List<BookModel> books) {
        if (books == null || books.isEmpty()) {
            return "--- No hay libros registrados. ---";
        }

        StringBuilder sb = new StringBuilder();
        // Encabezado de la tabla (alineación fija)
        sb.append(String.format("%-10s | %-30s | %-20s | %-15s | %-8s\n", "ISBN", "TÍTULO", "AUTOR", "CATEGORÍA", "ACTIVO"));
        sb.append("------------------------------------------------------------------------------------------------------\n");

        for (BookModel book : books) {
            String status = book.isActive() ? "[ACTIVO]" : "[INACTIVO]";
            sb.append(String.format("%-10d | %-30s | %-20s | %-15s | %-8s\n",
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    status));
        }
        return sb.toString();
    }

    // Muestra un listado de libros
    public void displayBookList(List<BookModel> books) {
        String table = formatBooksToTable(books);
        JOptionPane.showMessageDialog(null, table, "Catálogo de Libros", JOptionPane.PLAIN_MESSAGE);
    }

    // Muestra un mensaje de éxito/error
    public void displayMessage(String message, boolean isError) {
        int type = isError ? JOptionPane.ERROR_MESSAGE : JOptionPane.INFORMATION_MESSAGE;
        JOptionPane.showMessageDialog(null, message, isError ? "Error" : "Información", type);
    }

    // Solicita todos los datos para registrar un nuevo libro
    public BookModel getNewBookData() {
        try {
            String isbnStr = JOptionPane.showInputDialog("Ingrese ISBN:");
            if (isbnStr == null) return null; // Cancelado
            int isbn = Integer.parseInt(isbnStr);

            String title = JOptionPane.showInputDialog("Ingrese Título:");
            String author = JOptionPane.showInputDialog("Ingrese Autor:");
            String category = JOptionPane.showInputDialog("Ingrese Categoría:");

            String copiesStr = JOptionPane.showInputDialog("Ingrese Ejemplares Totales (Stock Inicial):");
            int copiesAvailable = Integer.parseInt(copiesStr);

            String priceStr = JOptionPane.showInputDialog("Ingrese Precio de Referencia:");
            double referencePrice = Double.parseDouble(priceStr);

            // Retorna un objeto con isActive=true (la lógica de registro asume activo)
            return new BookModel(isbn, title, author, category, copiesAvailable, referencePrice, true);

        } catch (NumberFormatException e) {
            displayMessage("Error: ISBN, Copias y Precio deben ser valores numéricos.", true);
            return null;
        } catch (Exception e) {
            return null; // Cancelado o error inesperado
        }
    }

    // Solicita datos para la actualización. Retorna el BookModel completo
    public BookModel getUpdateBookData(BookModel currentBook) {
        if (currentBook == null) return null;

        try {
            // El ISBN es la clave, no se cambia.
            int isbn = currentBook.getIsbn();

            String title = JOptionPane.showInputDialog("Nuevo Título (Actual: " + currentBook.getTitle() + "):", currentBook.getTitle());
            String author = JOptionPane.showInputDialog("Nuevo Autor (Actual: " + currentBook.getAuthor() + "):", currentBook.getAuthor());
            String category = JOptionPane.showInputDialog("Nueva Categoría (Actual: " + currentBook.getCategory() + "):", currentBook.getCategory());

            String copiesStr = JOptionPane.showInputDialog("Nuevo Stock Disponible (Actual: " + currentBook.getCopiesAvailable() + "):", String.valueOf(currentBook.getCopiesAvailable()));
            int copiesAvailable = Integer.parseInt(copiesStr);

            String priceStr = JOptionPane.showInputDialog("Nuevo Precio (Actual: " + currentBook.getReferencePrice() + "):", String.valueOf(currentBook.getReferencePrice()));
            double referencePrice = Double.parseDouble(priceStr);

            // Pregunta por el estado de actividad
            int isActiveOption = JOptionPane.showConfirmDialog(null, "¿El libro está activo?", "Estado", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            boolean isActive = (isActiveOption == JOptionPane.YES_OPTION);

            return new BookModel(isbn, title, author, category, copiesAvailable, referencePrice, isActive);

        } catch (NumberFormatException e) {
            displayMessage("Error de formato en stock o precio.", true);
            return null;
        } catch (Exception e) {
            return null; // Cancelado
        }
    }

    // Solicita un ISBN (usado para buscar, actualizar o eliminar)
    public int getIsbnFromUser(String action) {
        String isbnStr = JOptionPane.showInputDialog("Ingrese el ISBN del libro para " + action + ":");
        if (isbnStr == null || isbnStr.trim().isEmpty()) {
            return -1; // Usar -1 o lanzar excepción para indicar cancelación
        }
        try {
            return Integer.parseInt(isbnStr);
        } catch (NumberFormatException e) {
            displayMessage("Error: El ISBN debe ser un número entero.", true);
            return -1;
        }
    }

}
