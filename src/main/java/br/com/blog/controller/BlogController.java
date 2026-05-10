package br.com.blog.controller;

import br.com.blog.dto.BlogDto;
import br.com.blog.model.BlogModel;
import br.com.blog.service.BlogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping ("/blog")
public class BlogController {

    @Autowired
    BlogService blogService;

    @PostMapping
    public String createPost(@Valid BlogDto blogDto){
        blogService.createPost(blogDto);
        return "redirect:/blog/sucess";
    }

    @GetMapping ("/{id}")
    public String viewPost(@PathVariable Long id, Model model){
        BlogDto postBlog = blogService.viewPost(id);
        model.addAttribute("post", postBlog);
        return "blog/details";
    }

    @GetMapping ("/search")
    public String searchPost(BlogDto blogDto, Model model){
        List<BlogModel> results = blogService.searchPost(
                blogDto.getTitle(),
                blogDto.getCategory(),
                blogDto.getPublicationDate());

        model.addAttribute("posts", results);
        return "blog/search-results";
    }
}
