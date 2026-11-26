package repository.entity.user;

public class StudentMember extends Member{
    public StudentMember(String name){
        super(name);
        initializeBorrowLimit(getMaximumBorrowLimit());
    }

    @Override
    public int getMaximumBorrowLimit(){
        return 5;
    }
}
