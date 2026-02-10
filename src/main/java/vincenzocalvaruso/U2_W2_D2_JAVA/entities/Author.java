package vincenzocalvaruso.U2_W2_D2_JAVA.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
public class Author {
    private long id;
    private String name;
    private String surname;
    private String email;
    private int age;
    private String avatar;

    public Author(String name, String surname, String email, int age) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.age = age;
        Random rndm = new Random();
        this.id = rndm.nextLong(1, 1000);
        this.avatar = "https://ui-avatars.com/api/?name=" + name + "+" + surname;
    }
}
