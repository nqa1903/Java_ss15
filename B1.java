import java.util.Stack;

class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public String getTime() {
        return time;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTime(String time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Edit: " + description + " | Time: " + time;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
    }

    public EditAction undoEdit() {
        if (history.isEmpty()) return null;
        return history.pop();
    }

    public EditAction getLatestEdit() {
        if (history.isEmpty()) return null;
        return history.peek();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) return;
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}

public class B1 {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật chẩn đoán", "10:00"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "10:15"));
        history.addEdit(new EditAction("Chỉnh sửa đơn thuốc", "10:30"));

        System.out.println(history.getLatestEdit());
        System.out.println(history.undoEdit());
        history.displayHistory();
    }
}