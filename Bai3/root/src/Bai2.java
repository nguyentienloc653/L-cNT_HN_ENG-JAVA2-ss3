import java.util.List;

enum Status {
    ACTIVE,
    INACTIVE
}

record User(String username, String email, Status status) {}

public class Bai2 {
    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com", Status.ACTIVE),
                new User("bob", "bob@yahoo.com", Status.INACTIVE),
                new User("charlie", "charlie@gmail.com", Status.ACTIVE)
        );

        users.stream()
                .filter(u -> u.email().endsWith("@gmail.com"))
                .forEach(u -> System.out.println(u.username()));
    }
}
