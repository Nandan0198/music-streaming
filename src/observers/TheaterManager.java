package observers;

public class TheaterManager implements ShowObserver {

    @Override
    public void update(String message) {
        System.out.println("[Manager Alert]: " + message);
    }
}
