import java.util.*;

interface IManagement<T> {
    void add(T t);
    void display();
    List<T> search(String keyword);
    void sort(Comparator<T> comparator);
}

abstract class Person {
    protected String id;
    protected String fullName;
    protected int age;

    public Person(String id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public int getAge() { return age; }

    public abstract void showInfo();
}

class Patient extends Person {
    protected String medicalCondition;
    protected Stack<String> history = new Stack<>();

    public Patient(String id, String fullName, int age, String medicalCondition) {
        super(id, fullName, age);
        this.medicalCondition = medicalCondition;
    }

    public void addHistory(String record) {
        history.push(record);
    }

    public String undoHistory() {
        if (history.isEmpty()) return null;
        return history.pop();
    }

    public void displayHistory() {
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

    @Override
    public void showInfo() {
        System.out.println(id + " | " + fullName + " | " + age + " | " + medicalCondition);
    }
}

class EmergencyPatient extends Patient {
    private int priorityLevel;

    public EmergencyPatient(String id, String fullName, int age, String medicalCondition, int priorityLevel) {
        super(id, fullName, age, medicalCondition);
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityLevel() { return priorityLevel; }

    @Override
    public void showInfo() {
        System.out.println(id + " | " + fullName + " | " + age + " | " + medicalCondition + " | priority=" + priorityLevel);
    }
}

class ClinicManagement implements IManagement<Patient> {
    private Queue<Patient> queue = new LinkedList<>();

    @Override
    public void add(Patient p) {
        if (p instanceof EmergencyPatient) {
            LinkedList<Patient> temp = (LinkedList<Patient>) queue;
            int index = 0;
            for (Patient patient : temp) {
                if (!(patient instanceof EmergencyPatient)) break;
                EmergencyPatient ep = (EmergencyPatient) patient;
                if (((EmergencyPatient) p).getPriorityLevel() < ep.getPriorityLevel()) break;
                index++;
            }
            temp.add(index, p);
        } else {
            queue.offer(p);
        }
    }

    public Patient callNext() {
        return queue.poll();
    }

    @Override
    public void display() {
        for (Patient p : queue) p.showInfo();
    }

    @Override
    public List<Patient> search(String keyword) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : queue) {
            if (p.getId().equalsIgnoreCase(keyword) ||
                    p.getFullName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public void sort(Comparator<Patient> comparator) {
        List<Patient> list = new ArrayList<>(queue);
        list.sort(comparator);
        queue.clear();
        queue.addAll(list);
    }

    public Patient findById(String id) {
        for (Patient p : queue) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

public class BTTH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClinicManagement manager = new ClinicManagement();

        while (true) {
            System.out.println("\n1.Add 2.Call 3.Display 4.Search 5.Sort 6.History 7.Exit");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.print("Emergency? (y/n): ");
                String type = sc.nextLine();
                System.out.print("ID: ");
                String id = sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Age: ");
                int age = Integer.parseInt(sc.nextLine());
                System.out.print("Condition: ");
                String condition = sc.nextLine();

                if (type.equalsIgnoreCase("y")) {
                    System.out.print("Priority (1 high): ");
                    int pr = Integer.parseInt(sc.nextLine());
                    manager.add(new EmergencyPatient(id, name, age, condition, pr));
                } else {
                    manager.add(new Patient(id, name, age, condition));
                }
            }

            else if (choice == 2) {
                if (manager.isEmpty()) {
                    System.out.println("Empty queue");
                } else {
                    Patient p = manager.callNext();
                    System.out.println("Examining:");
                    p.showInfo();
                    System.out.print("Diagnosis/update: ");
                    String record = sc.nextLine();
                    p.addHistory(record);
                    System.out.println("Saved to history");
                }
            }

            else if (choice == 3) {
                manager.display();
            }

            else if (choice == 4) {
                System.out.print("Keyword: ");
                List<Patient> result = manager.search(sc.nextLine());
                for (Patient p : result) p.showInfo();
            }

            else if (choice == 5) {
                System.out.println("1.Age 2.Priority");
                int s = Integer.parseInt(sc.nextLine());
                if (s == 1) {
                    manager.sort(Comparator.comparingInt(Patient::getAge));
                } else {
                    manager.sort((a, b) -> {
                        if (a instanceof EmergencyPatient && b instanceof EmergencyPatient) {
                            return ((EmergencyPatient) a).getPriorityLevel()
                                    - ((EmergencyPatient) b).getPriorityLevel();
                        }
                        if (a instanceof EmergencyPatient) return -1;
                        if (b instanceof EmergencyPatient) return 1;
                        return 0;
                    });
                }
            }

            else if (choice == 6) {
                System.out.print("Patient ID: ");
                Patient p = manager.findById(sc.nextLine());
                if (p == null) System.out.println("Not found");
                else p.displayHistory();
            }

            else if (choice == 7) {
                break;
            }
        }
    }
}