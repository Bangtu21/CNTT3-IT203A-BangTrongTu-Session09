package ex04;

public class Dog extends Animal{
    @Override
    public void sound() {
        super.sound();
        System.out.println("Chó kêu: Gâu gâu");
    }

    //Phương thức riêng
    public void dogCatch(){
        System.out.printf("Chó đang làm việc nhà");
    }
}
