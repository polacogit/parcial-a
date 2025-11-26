public class Library {

    private String name;
    private LinkedList<Book> books;
    private LoanStack loanStack;
    private AcquisitionQueue acquisitionQueue;

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
        this.loanStack = new LoanStack();
        this.acquisitionQueue = new AcquisitionQueue();
    }

    public boolean addBook(Book book) {
        if (book != null) {
            books.add(book);
            return true;
        }
        return false;
    }

    public boolean removeBook(Book book) {
        return books.remove(book);
    }

    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> result = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    public LinkedList<Book> findBooksByAuthor(String author) {
        LinkedList<Book> result = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }

    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> available = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loaned = new LinkedList<>();

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (!book.isAvailable()) {
                loaned.add(book);
            }
        }
        return loaned;
    }

    // Préstamos
    public boolean loanBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && book.lend()) {
            loanStack.registerLoan(book);
            return true;
        }
        return false;
    }

    public Book undoLastLoan() {
        return loanStack.undoLastLoan();
    }

    public Book viewLastLoan() {
        return loanStack.viewLastLoan();
    }

    // Adquisiciones
    public void addNewBookToQueue(Book book) {
        acquisitionQueue.addBook(book);
    }

    public void processNextNewBook() {
        Book book = acquisitionQueue.processNextBook();
        if (book != null) {
            addBook(book);
        }
    }

    public String getStatistics() {
        int total = books.size();
        int available = getAvailableBooks().size();
        int loaned = getLoanedBooks().size();

        return "Estadísticas:\n" +
               "Total: " + total + "\n" +
               "Disponibles: " + available + "\n" +
               "Prestados: " + loaned;
    }

    @Override
    public String toString() {
        return "Biblioteca: " + name + " | Libros: " + books.size();
    }
}
