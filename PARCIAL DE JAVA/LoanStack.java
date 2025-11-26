public class LoanStack {

    private LinkedList<Book> stack = new LinkedList<>();

    public void registerLoan(Book book) {
        stack.add(book);
    }

    public Book undoLastLoan() {
        if (stack.isEmpty()) return null;

        Book last = stack.get(stack.size() - 1);
        stack.remove(last);
        last.returnBook();  // Deshacer préstamo
        return last;
    }

    public Book viewLastLoan() {
        if (stack.isEmpty()) return null;
        return stack.get(stack.size() - 1);
    }
}
