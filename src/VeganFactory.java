public class VeganFactory extends AbstractFactory{
    private String[] carbs ={"Bread","Lentils","Pistachio"};
    private String[] proteins={"Tofu"};
    private String[] fats ={"Avocado","Peanuts"};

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
