// Name: Wilson Oparebea Kumi | Student ID: 22467842 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0559876543", "Reminder: submit your work. ".repeat(7)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your exam timetable is now available online."));
        service.add(new PushNotification("tok_abc12345", "New notice posted."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("student.ug@edu", "This one should fail."));
        service.add(new PushNotification("tok_1", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
