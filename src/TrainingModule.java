public class TrainingModule {
    private String title;
    private int durationInHrs;

    public TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationInHrs() {
        return durationInHrs;
    }
}
