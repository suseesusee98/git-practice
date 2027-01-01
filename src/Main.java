public class Main {
    static final String APP_NAME = "Task Tracker";

    public static void main(String[] args) {
        boolean pendingOnly = false;
        boolean showSummary = true;

        for (String arg : args) {
            if ("--pending".equalsIgnoreCase(arg)) {
                pendingOnly = true;
            } else if ("--no-summary".equalsIgnoreCase(arg)) {
                showSummary = false;
            }
        }

        TaskService service = new TaskService();

        service.add("Learn git init");
        service.add("Learn branching");
        service.add("Learn git commit");
        service.add("Practice git merge and conflict resolution");
        service.add("Review GitHub workflow & CI/CD basics");

        service.complete(1);
        service.complete(2);

        System.out.println("=== " + APP_NAME + " ===");

        int total = 0;
        int completed = 0;

        for (Task t : service.all()) {
            total++;
            if (t.isDone()) {
                completed++;
            }
            if (pendingOnly && t.isDone()) {
                continue;
            }
            System.out.println((t.isDone() ? "[x] " : "[ ] ") + t.getTitle());
        }

        if (showSummary) {
            System.out.println("Completed: " + completed + "/" + total);
            System.out.println("Pending: " + service.pendingCount());
        }

        System.out.println("Learning Git and DevOps!");
    }
}
