// Name: OKUMKO NICHOLAS TEYE-MENSAH
// Student ID: 22456125
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, registration closes on Friday. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("kofi.ug.edu.gh", "This address is invalid."));
        service.add(new PushNotification("tok_abc123456", "New assignment posted."));
        service.add(new PushNotification("tok_1", "This token is invalid."));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("\n--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2027-01-15 09:00");
    }
}
