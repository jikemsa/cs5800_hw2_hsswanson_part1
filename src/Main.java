//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
String[] availableToppings = {
        "Pepperoni",
        "Sausage",
        "Mushrooms",
        "Bacon",
        "Onions",
        "Extra Cheese",
        "Peppers",
        "Chicken",
        "Olives",
        "Spinach",
        "Tomato and Basil",
        "Beef",
        "Ham",
        "Pesto",
        "Spicy Pork",
        "Ham and Pineapple"
};

String[] pizzaSizes = {
        "Small",
        "Medium",
        "Large"
};



void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.println("Pizza Builder");
    System.out.println("Available Sizes:"+pizzaSizes);
    System.out.println("Available Toppings:"+Arrays.toString(availableToppings));
    Pizza pizza1 = new PizzaBuilder()
            .setSize("Small")
            .setChain("Pizza Hut")
            .setToppings(new String[]{"Pepperoni", "Sausage", "Mushrooms"})
            .makePizza();
    pizza1.eat();

    Pizza pizza2 = new PizzaBuilder()
            .setSize("Medium")
            .setChain("Pizza Hut")
            .setToppings(new String[]{"Pepperoni", "Sausage", "Mushrooms", "Bacon", "Onions", "Extra Cheese",})
            .makePizza();
    pizza2.eat();


    Pizza pizza3 = new PizzaBuilder()
            .setSize("Large")
            .setChain("Pizza Hut")
            .setToppings(new String[]{"Pepperoni", "Sausage", "Mushrooms", "Bacon", "Onions", "Extra Cheese","Peppers", "Chicken", "Olives"})
            .makePizza();
    pizza3.eat();

    System.out.print("\nPart 2\n");

    Pizza pizza4 = new PizzaBuilder()
            .setSize("Large")
            .setChain("Pizza Hut")
            .setToppings(new String[]{"Pesto", "Spicy Pork", "Ham and Pineapple"})
            .makePizza();
    pizza4.eat();

    Pizza pizza5 = new PizzaBuilder()
            .setSize("Small")
            .setChain("Pizza Hut")
            .setToppings(new String[]{"Pepperoni", "Sausage"})
            .makePizza();
    pizza5.eat();

    Pizza pizza6 = new PizzaBuilder()
            .setSize("Medium")
            .setChain("Little Caesars")
            .setToppings(new String[]{"Pepperoni", "Sausage", "Mushrooms", "Bacon", "Onions", "Extra Cheese", "Peppers", "Chicken",})
            .makePizza();
    pizza6.eat();

    Pizza pizza7 = new PizzaBuilder()
            .setSize("Small")
            .setChain("Little Caesars")
            .setToppings(new String[]{"Tomato and Basil", "Beef", "Ham", "Pesto", "Spicy Pork", "Ham and Pineapple"})
            .makePizza();
    pizza7.eat();

    Pizza pizza8 = new PizzaBuilder()
            .setSize("Small")
            .setChain("Dominos")
            .setToppings(new String[]{"Extra Cheese"})
            .makePizza();
    pizza8.eat();

    Pizza pizza9 = new PizzaBuilder()
            .setSize("Large")
            .setChain("Dominos")
            .setToppings(new String[]{"Extra Cheese", "Peppers", "Chicken",})
            .makePizza();
    pizza9.eat();

    //Pizza pizza10 = new PizzaBuilder().makePizza();
    //pizza10.eat();
    //test exception



}
