public class Banana {
    private State bananaState = State.UNPEELED;
    public enum State{
        PEELED, UNPEELED
    }

    public Banana(){
        bananaState = State.UNPEELED;
    }
    public void peelBanana(){
        bananaState = State.PEELED;
    }
    public void printState(){
        System.out.println(bananaState);
    }
public static void main(String[] args){
    Banana banana = new Banana();
    banana.printState();
    banana.peelBanana();
    banana.printState();
    }
} 