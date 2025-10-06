public class NutlessFactory extends AbstractFactory{
    private String[] carbs ={"Cheese","Bread","Lentils"};
    private String[] proteins={"Fish", "Chicken","Beef","Tofu"};
    private String[] fats ={"Avocado","Sour Cream","Tuna"};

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
