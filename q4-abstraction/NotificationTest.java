// Name: Agyeman Tweneboah Simon | Student ID: 22477593 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Exam notice. ".repeat(15)));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results have been released on the portal."));
        service.add(new PushNotification("tok_abc123456", "Library closes at 9pm."));

        double total = service.sendAll();
        System.out.println(String.format("Total cost: GHS %.2f", total));
        service.scheduleAll("2027-01-11 08:00");
    }
}
