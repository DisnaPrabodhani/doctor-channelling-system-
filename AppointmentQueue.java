public class AppointmentQueue {
    private String[] queue;
    private int front;
    private int rear;
    private int capacity;
    private int count;

    public AppointmentQueue(int size) {
        queue = new String[size];
        capacity = size;
        front = 0;
        rear = -1;
        count = 0;
    }

    // Book appointment (enqueue)
    public void bookAppointment(String patientName) {
        if (isFull()) {
            System.out.println("All appointment slots are full. Cannot book: " + patientName);
            return;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = patientName;
        count++;
        System.out.println("Appointment booked for: " + patientName);
    }

    // Cancel appointment (dequeue)
    public void cancelAppointment() {
        if (isEmpty()) {
            System.out.println("No appointments to cancel.");
            return;
        }
        String cancelled = queue[front];
        front = (front + 1) % capacity;
        count--;
        System.out.println("Appointment cancelled for: " + cancelled);
    }

    // View next patient
    public String nextPatient() {
        if (isEmpty()) {
            return "No upcoming appointments.";
        }
        return queue[front];
    }

    public boolean isFull() {
        return count == capacity;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}