public class Customer {


    public String getDietPlan() {
        return dietPlan;
    }

    public void setDietPlan(String dietPlan) {
        this.dietPlan = dietPlan;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public Customer(String name, String dietPlan) {
        this.name = name;
        this.dietPlan = dietPlan;
    }

    /*public Meal getMeal(){
        return FactoryCreator.createFactory(getDietPlan()).getMeal();
    }*/ //doesn't demonstrate singleton, need to refactor

    private String name;
    private String dietPlan;

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", dietPlan='" + dietPlan + '\'' +
                '}';
    }
}
