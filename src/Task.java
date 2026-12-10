// Task.java
// One task the user wants to finish. This is the PARENT class.
public class Task {

    protected String title;
    protected int days;
    protected boolean done;

    public Task(String title, int days) {
        this.title = title;
        this.days = days;
        this.done = false;
    }

    // Longer task = more XP
    public int getXp() {
        if (days <= 1) {
            return 5;
        } else if (days <= 7) {
            return 10;
        } else {
            return 20;
        }
    }

    public void markDone() {
        done = true;
    }

    public boolean isDone() {
        return done;
    }

    // How the task appears in the list
    @Override
    public String toString() {
        String box = done ? "[x]" : "[ ]";
        return box + "   " + title + "   (" + days + " day(s), " + getXp() + " XP)";
    }
}
