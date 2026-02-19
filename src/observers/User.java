package observers;

public class User implements ShowObserver {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("Notification to " + name + " (" + email + "): " + message);
    }
}
