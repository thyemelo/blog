package br.com.blog.repository;

import br.com.blog.model.BlogModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface BlogRepository extends JpaRepository <BlogModel, Long>{

    List<BlogModel> findByTitle(String title);
    List<BlogModel> findByCategory(String category);
    List<BlogModel> findByPublicationDate(LocalDateTime publicationDate);
    List<BlogModel> findByTitleAndCategoryAndPublicationDate(String title, String category, LocalDateTime publicationDate);
}