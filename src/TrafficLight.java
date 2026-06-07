public class TrafficLight {
    private State TrafficLightState = State.OFF;
    private String faultReason = "";
    public enum State
    {
    OFF,
    RED,
    YELLOW,
    GREEN,
    FAULT
    }


    
    public void turnOn(){   //Event
        if(TrafficLightState==State.OFF){ //Transition
            TrafficLightState=State.RED;
        }
    }
    public void turnOff(){
        if(TrafficLightState!=State.OFF){ //Transition
            TrafficLightState=State.OFF;
        }
    }
    public State returnState(){
        return TrafficLightState;
    }
    public void startGoing(){
        if(TrafficLightState==State.RED){
            TrafficLightState=State.GREEN;
        }
    }
    public void startSlowingDown(){
        if(TrafficLightState==State.GREEN){
            TrafficLightState=State.YELLOW;
        }
    }
    public void startStopping(){
        if(TrafficLightState==State.YELLOW){
            TrafficLightState=State.RED;
        }
    }
    public void disconnect(){
        if(TrafficLightState!=State.OFF){
            TrafficLightState=State.FAULT;
            faultReason = "Disconnected from power source";
        }
    }
    public void printState(){
        System.out.println(TrafficLightState);
        if(TrafficLightState==State.FAULT){
            System.out.println("Fault reason: " + faultReason);
        }
    }
    public static void main(String[] args){
        TrafficLight trafficLight = new TrafficLight();
        trafficLight.printState();
        trafficLight.turnOn();
        trafficLight.printState();
        trafficLight.startGoing();
        trafficLight.printState();
        trafficLight.startSlowingDown();
        trafficLight.printState();
        trafficLight.startStopping();
        trafficLight.printState();
        trafficLight.disconnect();
        trafficLight.printState();
    }
}