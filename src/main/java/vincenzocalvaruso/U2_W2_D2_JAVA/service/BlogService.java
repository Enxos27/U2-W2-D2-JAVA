package vincenzocalvaruso.U2_W2_D2_JAVA.service;

import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W2_D2_JAVA.entities.Blog;
import vincenzocalvaruso.U2_W2_D2_JAVA.exceptions.NotFoundException;
import vincenzocalvaruso.U2_W2_D2_JAVA.payload.NewBlogPostPayload;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {
    private List<Blog> posts = new ArrayList<>();

    public List<Blog> findAll() {
        return this.posts;
    }

    public Blog save(NewBlogPostPayload body) {
        Blog newPost = new Blog(body.getCategoria(), body.getTitolo(), body.getContenuto(), body.getTempoDiLettura());
        this.posts.add(newPost);
        return newPost;
    }

    public Blog findById(long id) {
        Blog found = null;
        for (Blog b : this.posts) {
            if (b.getId() == id) found = b;
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public Blog findByIdAndUpdate(long id, NewBlogPostPayload payload) {
        Blog found = null;
        for (Blog b : this.posts) {
            if (b.getId() == id) {
                found = b;
                found.setCategoria(payload.getCategoria());
                found.setTitolo(payload.getTitolo());
                found.setContenuto(payload.getContenuto());
                found.setTempoDiLettura(payload.getTempoDiLettura());
            }
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public void findByIdAndDelete(long id) {
        Blog found = null;
        for (Blog b : this.posts) {
            if (b.getId() == id) found = b;
        }
        if (found == null) throw new NotFoundException(id);
        this.posts.remove(found);
    }
}