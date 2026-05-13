package Practice.LunchMenuBuilderPattern;

public class LunchMenu {

    private String starter;
    private String mainCourse;
    private String desert;

    public String getStarter() {
        return starter;
    }

    public String getMainCourse() {
        return mainCourse;
    }

    public String getDesert() {
        return desert;
    }

    public LunchMenu(Builder builder) {
        this.starter = builder.starter;
        this.mainCourse = builder.mainCourse;
        this.desert = builder.desert;
    }

    public static class Builder {
        private String starter;
        private String mainCourse;
        private String desert;

        public Builder() {

        }

        public Builder starter(String starter) {
            this.starter = starter;
            return this;
        }

        public Builder mainCourse(String mainCourse) {
            this.mainCourse = mainCourse;
            return this;
        }

        public Builder desert(String desert) {
            this.desert = desert;
            return this;
        }

        public LunchMenu buildMenu() {
            return new LunchMenu(this);
        }


    }
}
