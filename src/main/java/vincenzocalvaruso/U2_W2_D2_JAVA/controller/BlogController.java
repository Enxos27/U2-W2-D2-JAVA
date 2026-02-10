package vincenzocalvaruso.U2_W2_D2_JAVA.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vincenzocalvaruso.U2_W2_D2_JAVA.entities.Blog;
import vincenzocalvaruso.U2_W2_D2_JAVA.payload.NewBlogPostPayload;
import vincenzocalvaruso.U2_W2_D2_JAVA.service.BlogService;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping
    public List<Blog> getAllBlog() {
        return this.blogService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Blog createBlog(@RequestBody NewBlogPostPayload payload) {
        return this.blogService.save(payload);
    }

    @GetMapping("/{blogId}")
    public Blog getBlogById(@PathVariable long blogId) {
        return this.blogService.findById(blogId);

    }

    @PutMapping("/{blogId}")
    public Blog findBlogAndUpdate(@PathVariable long blogId, @RequestBody NewBlogPostPayload payload) {
        return this.blogService.findByIdAndUpdate(blogId, payload);
    }

    @DeleteMapping("/{blogId}")
    public void deleteBlog(@PathVariable long blogId) {
        this.blogService.findByIdAndDelete(blogId);
    }
}
