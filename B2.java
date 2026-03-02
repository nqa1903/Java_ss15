import java.util.LinkedList;
import java.util.Queue;

class Patient {
    private String id;
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}

class PatientQueue {
    private Queue<Patient> queue = new LinkedList<>();

    public void addPatient(Patient p) {
        queue.offer(p);
    }

    public Patient callNextPatient() {
        return queue.poll();
    }

    public Patient peekNextPatient() {
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}

public class B2 {
    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();

        pq.addPatient(new Patient("BN01", "An", 25));
        pq.addPatient(new Patient("BN02", "Bình", 30));
        pq.addPatient(new Patient("BN03", "Chi", 22));

        System.out.println(pq.peekNextPatient());
        System.out.println(pq.callNextPatient());
        pq.displayQueue();
    }
}