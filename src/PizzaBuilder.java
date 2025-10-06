
public class PizzaBuilder {



    public PizzaBuilder setSize(String size){
        this.size = size;
        return this;
    }
    public PizzaBuilder setChain(String chain){
        this.chain=chain;
        return this;
    }
    public PizzaBuilder setToppings(String[] toppings){
        this.toppings = toppings;
        return this;
    }

    public Pizza makePizza(){
        return new Pizza(chain, size, toppings);
    };

    private String chain;
    private String size;
    private String[] toppings;
}