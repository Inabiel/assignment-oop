package repository.entity.user;

public class RegularMember extends Member {
    public RegularMember(String name){
        super(name);
        initializeBorrowLimit(getMaximumBorrowLimit());
    }

    @Override
    public int getMaximumBorrowLimit(){
        return 4;
    }
}
