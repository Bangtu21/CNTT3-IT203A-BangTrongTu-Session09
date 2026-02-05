package ex02;

public class Cat extends Animals{
    @Override
    public void sound() {
        super.sound();
        System.out.println("Mèo kêu: Meo meo");
    }
}
