interface dog{
    void bark();
    void meow();
}
interface cat{
    void bark();
    void meow();
}
class animal implements dog,cat{
    @Override
    public void bark() {
        System.out.println("the dog barks!");
    }

    @Override
    public void meow() {
        System.out.println("the cat meows!");
    }
}
public class multilevelINH {
    public static void main(String[] args) {
        animal an= new animal();
        an.bark();
        an.meow();
    }
}
