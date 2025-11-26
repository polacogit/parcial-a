public class Main {
    public static void main(String[] args) {

        Library library = new Library("Biblioteca Central");

        Book book1 = new Book("El Quijote", "111", "Cervantes", 1605);
        Book book2 = new Book("Cien Años de Soledad", "222", "García Márquez", 1967);
        Book book3 = new Book("1984", "333", "George Orwell", 1949);

        library.addBook(book1);
        library.addBook(book2);

        System.out.println(library);

        System.out.println("\nPréstamo:");
        library.loanBook("111");

        System.out.println("\nÚltimo préstamo: ");
        System.out.println(library.viewLastLoan());

        System.out.println("\nDeshacer préstamo: ");
        System.out.println(library.undoLastLoan());

        System.out.println("\nAdquisiciones:");
        library.addNewBookToQueue(book3);
        library.processNextNewBook();

        System.out.println(library.getStatistics());
    }
}
