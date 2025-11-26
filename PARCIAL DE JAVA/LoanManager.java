public class LoanManager {

    private Stack<String> loanHistory = new Stack<>();

    public void registerLoan(String loan) {
        loanHistory.push(loan);
        System.out.println("Préstamo registrado: " + loan);
    }

    public void undoLoan() {
        String undone = loanHistory.pop();
        if (undone != null) {
            System.out.println("Préstamo deshecho: " + undone);
        } else {
            System.out.println("No hay préstamos para deshacer.");
        }
    }

    public void viewLastLoan() {
        String last = loanHistory.peek();
        if (last != null) {
            System.out.println("Último préstamo: " + last);
        } else {
            System.out.println("No hay préstamos registrados.");
        }
    }
}
