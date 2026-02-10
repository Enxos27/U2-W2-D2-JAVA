package vincenzocalvaruso.U2_W2_D2_JAVA.service;

import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W2_D2_JAVA.entities.Author;
import vincenzocalvaruso.U2_W2_D2_JAVA.exceptions.NotFoundException;
import vincenzocalvaruso.U2_W2_D2_JAVA.payload.NewAuthorPayload;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    private List<Author> authorsList = new ArrayList<>();

    // Ritorna tutti gli autori
    public List<Author> findAll() {
        return this.authorsList;
    }

    public Author saveAuthor(NewAuthorPayload payload) {
        Author author = new Author(payload.getName(), payload.getSurname(), payload.getEmail(), payload.getAge());
        this.authorsList.add(author);
        System.out.println("Autore " + author.getId() + " salvato con successo");
        return author;
    }

    public Author findById(long id) {
        Author found = null;
        for (Author a : this.authorsList) {
            if (a.getId() == id) found = a;
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public Author findByIdAndUpdate(long id, NewAuthorPayload payload) {
        Author found = null;
        for (Author author : this.authorsList) {
            if (author.getId() == id) {
                found = author;
                found.setName(payload.getName());
                found.setSurname(payload.getSurname());
                found.setEmail(payload.getEmail());
                found.setAge(payload.getAge());
                found.setAvatar("https://ui-avatars.com/api/?name=" + payload.getName() + "+" + payload.getSurname());
            }
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public void findByIdAndDelete(long id) {
        Author found = null;
        for (Author a : this.authorsList) {
            if (a.getId() == id) found = a;
        }
        if (found == null) throw new NotFoundException(id);
        this.authorsList.remove(found);
    }


}

