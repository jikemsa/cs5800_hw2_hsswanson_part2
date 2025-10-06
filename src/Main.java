//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.println("Factory Design Pattern Demo");
    FactoryCreator factory = new FactoryCreator();
    Customer[] customers = new Customer[6];
    customers[0] = new Customer("Steve","No Restriction");
    customers[1] = new Customer("Carl", "No Restriction");
    customers[2] = new Customer("Elizabeth","Vegan");
    customers[3] = new Customer("Lisa","Paleo");
    customers[4] = new Customer("Marge","Nut Allergy" );
    customers[5] = new Customer("Apu", "Vegan");
    for(int i =0; i< customers.length; i++){
        System.out.println(customers[i]);
        //System.out.println(customers[i].getMeal());
        System.out.println(factory.getMeal(customers[i]));
        System.out.println();
    }


}
