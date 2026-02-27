import java.util.ArrayList;
import java.io.Serializable;

class Member implements Serializable {
    private int memberId;
    private String name;
    private ArrayList<Integer> borrowedBookIds;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBookIds = new ArrayList<>();
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public ArrayList<Integer> getBorrowedBookIds() { return borrowedBookIds; }
}