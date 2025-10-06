public class FactoryCreator {
    public AbstractFactory createFactory(String type){
        if(type.equalsIgnoreCase("Paleo")){
            return new PaleoFactory();
        }else if(type.equalsIgnoreCase("Vegan")){
            return new VeganFactory();
        }else if(type.equalsIgnoreCase("Nut Allergy")){
            return new NutlessFactory();
        }else if(type.equalsIgnoreCase( "No Restriction")){
            return new OmnivoreFactory();
        }else{
            return null;
        }
    }
    public Meal getMeal(Customer customer){
        AbstractFactory factory = createFactory(customer.getDietPlan());
        return factory.getMeal();
    }
    public FactoryCreator(){

    }
}
