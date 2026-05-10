package br.com.blog.service;

import br.com.blog.dto.BlogDto;
import br.com.blog.model.BlogModel;
import br.com.blog.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public void createPost(BlogDto dto){
        BlogModel postBlog = new BlogModel();

        postBlog.setTitle(dto.getTitle());
        postBlog.setSubtitle(dto.getSubtitle());
        postBlog.setCategory(dto.getCategory());
        postBlog.setContent(dto.getContent());
        postBlog.setPublicationDate(dto.getPublicationDate());

        blogRepository.save(postBlog);
    }

    public BlogDto viewPost(Long id){
        BlogModel model = blogRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Publicação não encontrada!"));

        BlogDto blogDto = new BlogDto();

        blogDto.setTitle(model.getTitle());
        blogDto.setSubtitle(model.getSubtitle());
        blogDto.setCategory(model.getCategory());
        blogDto.setContent(model.getContent());
        blogDto.setPublicationDate(model.getPublicationDate());

        return blogDto;
    }

    public List<BlogModel> searchPost(String title, String category, LocalDateTime publicationDate){
        if (title != null && category != null && publicationDate != null){
            return blogRepository.findByTitleAndCategoryAndPublicationDate(title, category,publicationDate);
        }

        if (title != null){
            return blogRepository.findByTitle(title);
        }

        if (category != null){
            return blogRepository.findByCategory(category);
        }

        if (publicationDate != null){
            return blogRepository.findByPublicationDate(publicationDate);
        }

        return blogRepository.findAll();
    }
}
