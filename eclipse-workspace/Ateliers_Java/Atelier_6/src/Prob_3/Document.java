package Prob_3;


public class Document {
    private static int counter = 0;
    protected int numEnreg;
    protected String title;

    public Document(String title) {
        this.numEnreg = ++counter;
        this.title = title;
    }

    public int getNumEnreg() {
        return numEnreg;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Document [numEnreg=" + numEnreg + ", title=" + title + "]";
    }
}