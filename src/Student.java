public class Student extends Member {
    public Student(String id, String name) { super(id, name); }
    @Override public String getRole() { return "STUDENT"; }
    @Override public int getBorrowLimit() { return 3; }
}
