public class Meal {
    public String getProtein() {
        return protein;
    }

    public void setProtein(String protein) {
        this.protein = protein;
    }

    public String getFat() {
        return fat;
    }

    public void setFat(String fat) {
        this.fat = fat;
    }

    public String getCarb() {
        return carb;
    }

    public void setCarb(String carb) {
        this.carb = carb;
    }

    public Meal(String carb, String fat, String protein) {
        this.carb = carb;
        this.fat = fat;
        this.protein = protein;
    }

    @Override
    public String toString() {
        return "Meal{" +
                "carb='" + carb + '\'' +
                ", fat='" + fat + '\'' +
                ", protein='" + protein + '\'' +
                '}';
    }

    private String carb;
    private String fat;
    private String protein;
}
