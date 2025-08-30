import java.io.Serializable;
public class Task implements Serializable {
    private String title;
    private boolean isDone;


    public Task(String title) {
        this.title = title;
        this.isDone = false;
    }

    public void markDone(){
        this.isDone=true;
    }

    @Override
    public String toString() {
        return  (isDone ? "[✔]" : "[ ]") + " " + title;
    }
}
