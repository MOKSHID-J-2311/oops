// overridding


public class sports {
    void play(){
        System.out.println("lets begin !!!");
    }
}
class football extends sports{
    void play(){
        System.out.println("lets play football");
    }
}
class basketball extends sports{
    void play() {
        System.out.println("lets play basket ball");
    }
}
class rubgy extends sports{
    void play(){
        System.out.println("lets play rugby");
    }
}

void main(String[] args) {
    rubgy rb = new rubgy();
    rb.play();

}