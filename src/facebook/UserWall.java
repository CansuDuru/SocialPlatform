package facebook;

import java.util.ArrayList;
import java.util.List;

public class UserWall {

    private List<String> posts;

    public UserWall() {
        this.posts = new ArrayList<>();
    }

    public void addPost(String message) {
        posts.add(message);
    }

    public List<String> getPosts() {
        return posts;
    }
}
