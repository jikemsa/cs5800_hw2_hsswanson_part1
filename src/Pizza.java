import java.util.Arrays;

public class Pizza {
    public String[] getToppings() {
        return toppings;
    }

    public void setToppings(String[] toppings) {
        this.toppings = toppings;
    }


    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getChain() {
        return chain;
    }

    public void setChain(String chain) {
        this.chain = chain;
    }

    protected Pizza(String chain, String size, String[] toppings){
        if(size == null){
            throw new IllegalStateException("Pizza requires a size.");
        }
        setChain(chain);
        setSize(size);
        setToppings(toppings);
    }


    @Override
    public String toString() {
        return "Pizza from "+getChain()+", size:"+getSize() +", toppings:"+ Arrays.toString(getToppings())+".";
    }

    public void eat(){
        System.out.println("Eating a " +toString());
    }


    private String[] toppings;
    private String size;
    private String chain;


}
