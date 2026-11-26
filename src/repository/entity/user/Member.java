package repository.entity.user;

public abstract class Member {
    private final String name;
    private int borrowLimit;

    public Member(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    protected final void initializeBorrowLimit(int borrowLimit) {
        this.borrowLimit = borrowLimit;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public void setBorrowLimit(int borrowLimit) {
        if (borrowLimit < 0 || borrowLimit > getMaximumBorrowLimit()) {
            throw new IllegalArgumentException("Batas peminjaman tidak sesuai dengan jenis anggota.");
        }
        this.borrowLimit = borrowLimit;
    }

    public abstract int getMaximumBorrowLimit();
}
