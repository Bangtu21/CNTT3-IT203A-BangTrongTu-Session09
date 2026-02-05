package ex03;

public class Manager extends Employee{
    public String room;

    public Manager(String name, float salary, String room) {
        super(name, salary);
        this.room = room;
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Phòng ban: " + room);
    }
}
