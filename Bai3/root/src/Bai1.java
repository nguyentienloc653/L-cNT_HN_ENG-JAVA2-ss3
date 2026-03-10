import java.util.List;

enum Status {
    ACTIVE,
    INACTIVE
}

record User(String username, String email, Status status) {}

public class Bai1 {
    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com", Status.ACTIVE),
                new User("bob", "bob@gmail.com", Status.INACTIVE),
                new User("charlie", "charlie@gmail.com", Status.ACTIVE)
        );
        users.forEach(user -> System.out.println(user.username() + " - " +
                user.email() + " - " +
                user.status())
        );
    }
}
