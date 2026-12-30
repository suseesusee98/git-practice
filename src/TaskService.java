import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();

    public void add(String title) { tasks.add(new Task(title)); }

    public void complete(int number) { tasks.get(number - 1).markDone(); }

    public List<Task> all() { return tasks; }

    // Practice bug: this should count only tasks that are NOT done
    public long pendingCount() {
        return tasks.size();
    }
}
