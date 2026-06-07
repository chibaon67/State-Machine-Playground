public class Microwave {

    
    private State currentState = State.IDLE;     //field
    public enum State{
        IDLE,
        COOKING,
        DOOR_OPEN,
        FINISHED,
    }

    public void startCooking(){
      if(currentState==State.IDLE){            //Event
        currentState= State.COOKING;          //Transition
      }
    }

    public void doneCooking(){
        if(currentState==State.COOKING){  //Event
            currentState= State.FINISHED;  //Transition
        }
    }

    public void openDoor(){
        if(currentState==State.FINISHED){
            currentState=State.DOOR_OPEN;
        }
    }


    public void printState(){
        System.out.println(currentState);
    }
    public static void main(String[] args){
        Microwave dyson = new Microwave();
        dyson.startCooking();
        dyson.doneCooking();
        dyson.openDoor();
        dyson.printState();


        Banana chiquita = new Banana();
        chiquita.peelBanana();
        chiquita.printState();
}
}


