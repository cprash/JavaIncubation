package Practice.LunchMenuBuilderPattern;

public class TestBuilder {
    public static void main(String[] args) {

        LunchMenu.Builder builder = new LunchMenu.Builder();
        LunchMenu lunchMenu = builder.starter("Tikka").mainCourse("Roti & Chicken Curry").desert("IceCream").buildMenu();
        System.out.println("Lunch Menu........");
        System.out.println(lunchMenu.getStarter()+"\n"+lunchMenu.getMainCourse()+"\n"+lunchMenu.getDesert());
    }
}
