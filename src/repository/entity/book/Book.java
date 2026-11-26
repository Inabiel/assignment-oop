package repository.entity.book;

public class Book {
    private final String title;
    private int stockLeft;

    public Book(String title, int stockLeft) {
        if (stockLeft < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }

        this.title = title;
        this.stockLeft = stockLeft;
    }

    public String getTitle() {
        return title;
    }

    public int getStockLeft() {
        return stockLeft;
    }

    public void setStockLeft(int stockLeft) {
        if (stockLeft < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        this.stockLeft = stockLeft;
    }
}
