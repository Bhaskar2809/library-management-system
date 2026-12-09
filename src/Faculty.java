public class Faculty extends Member {
    public Faculty(String id, String name) { super(id, name); }
    @Override public String getRole() { return "FACULTY"; }
    @Override public int getBorrowLimit() { return 5; }
}
