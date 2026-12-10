
public class ImportantTask extends Task {

    public ImportantTask(String title, int days) {
        super(title, days);   // call the Task constructor
    }

    // Overriding: same method as in Task, new behaviour
    @Override
    public int getXp() {
        return super.getXp() * 2;
    }

    @Override
    public String toString() {
        return super.toString() + "   * Important";
    }
}
