public class Student extends Person{
    int id;
    int semester;

    Student(String name, int age, Address address,  int id, int semester){
        super(name, age, address);
        this.id = id;
        this.semester = semester; 
    }
    void displayInfo() {
        super.displayInfo();
        System.out.println("ID : " + id);
        System.out.println("Semester: " + semester);
    }

    public static void main(String args[])
    {
        Address address = new Address("Bogura", "Bangladesh");
        Student nahid = new Student("Nahid Hasan", 99, address, 10, 3);
        nahid.displayInfo();
    }
}
