public class Main {
    static final String APP_NAME = "Task Tracker";

    public static void main(String[] args) {
        TaskService service = new TaskService();

        service.add("Learn git init");
        service.add("Learn branching");
        service.add("Learn git commit");

        service.complete(1);

        System.out.println(APP_NAME);

        for (Task t : service.all()) {
            System.out.println((t.isDone() ? "[x] " : "[ ] ") + t.getTitle());
        }

        System.out.println("Pending: " + service.pendingCount());
        System.out.println("Learning Git and DevOps!");
    }
}