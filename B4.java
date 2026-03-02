import java.util.PriorityQueue;
import java.util.Queue;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority;
    private long order;

    public EmergencyPatient(String id, String name, int priority, long order) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.order = order;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getOrder() {
        return order;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - priority: " + priority;
    }
}

class EmergencyQueue {
    private Queue<EmergencyPatient> queue = new PriorityQueue<>(
            (a, b) -> {
                if (a.getPriority() != b.getPriority())
                    return a.getPriority() - b.getPriority();
                return Long.compare(a.getOrder(), b.getOrder());
            }
    );

    private long counter = 0;

    public void addPatient(EmergencyPatient p) {
        queue.offer(new EmergencyPatient(
                p.getId(),
                p.getName(),
                p.getPriority(),
                counter++
        ));
    }

    public EmergencyPatient callNextPatient() {
        return queue.poll();
    }

    public void displayQueue() {
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}

public class B4 {
    public static void main(String[] args) {
        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "An", 2, 0));
        eq.addPatient(new EmergencyPatient("BN02", "Bình", 1, 0));
        eq.addPatient(new EmergencyPatient("BN03", "Chi", 1, 0));
        eq.addPatient(new EmergencyPatient("BN04", "Dũng", 2, 0));

        System.out.println(eq.callNextPatient());
        System.out.println(eq.callNextPatient());
        eq.displayQueue();
    }
}