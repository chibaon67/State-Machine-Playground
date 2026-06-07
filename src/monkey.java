import java.util.PrimitiveIterator.OfDouble;

public class monkey {
    private int height;
    private String species;
    private String color;
    private String nose;
    public monkey(){
        height=0;
        species="";
        color="";
        nose="";
    }
    public monkey(int howTall, String racialHierarchy, String racialVisibility, String jewishness){
        height=howTall;
        species=racialHierarchy;
        color=racialVisibility;
        nose=jewishness;
}
    public void changeHeight(int newHeight){
        height=newHeight;
    }
    public String getColor(){
        return color;
    }
}