import java.util.Random;

public abstract class AbstractFactory {





    public String getCarb(){
        Random rand = new Random();
        String[] carbs = getCarbs();
        int index = rand.nextInt(carbs.length);
        return carbs[index];
    }
    public String getFat(){
        Random rand = new Random();
        String[] fats = getFats();
        int index = rand.nextInt(fats.length);
        return fats[index];
    }
    public String getProtein(){
        Random rand = new Random();
        String[] proteins = getProteins();
        int index = rand.nextInt(proteins.length);
        return proteins[index];
    }
    public Meal getMeal(){
        String carb = getCarb();
        String fat = getFat();
        String protein = getProtein();
        Meal meal = new Meal(carb, fat, protein);
        return meal;
    }

    protected abstract String[] getCarbs();
    protected abstract String[] getFats();
    protected abstract String[] getProteins();
}
