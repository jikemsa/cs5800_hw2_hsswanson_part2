public class PaleoFactory extends AbstractFactory {
    private String[] carbs ={"Pistachio"};
    private String[] proteins={"Fish", "Chicken","Beef"};
    private String[] fats ={"Avocado","Tuna","Peanuts"};

    protected String[] getCarbs(){
        return carbs;
    }
    protected String[] getFats(){
        return fats;
    }
    protected String[] getProteins(){
        return proteins;
    }
}
