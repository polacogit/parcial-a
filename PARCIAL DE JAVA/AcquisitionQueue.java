public class AcquisitionQueue {

    private LinkedList<Book> queue;

    public AcquisitionQueue() {
        queue = new LinkedList<>();
    }

    // Agregar libro a la cola de adquisiciones
    public void enqueue(Book book) {
        queue.add(book);
    }

    // Ver el primer libro sin quitarlo
    public Book peek() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.get(0);
    }

    // Procesar y quitar el primer libro
    public Book dequeue() {
        if (queue.isEmpty()) {
            return null;
        }

        Book first = queue.get(0);
        queue.remove(first);
        return first;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    @Override
    public String toString() {
        String result = "📥 Libros en cola de adquisiciones:\n";
        for (int i = 0; i < queue.size(); i++) {
            result += "- " + queue.get(i) + "\n";
        }
        return result;
    }
}
