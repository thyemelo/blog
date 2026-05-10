package br.com.blog.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class BlogModel {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String subtitle;
    private String category;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime publicationDate = LocalDateTime.now();

    public BlogModel(String title, String subtitle, String content, LocalDateTime publicationDate, String category){
        setTitle(title);
        setSubtitle(subtitle);
        setContent(content);
        setPublicationDate(publicationDate);
        setCategory(category);
    }

    public BlogModel(){}

    public void setTitle(String title){
        this.title = title;
    }
    public void setSubtitle(String subtitle){
        this.subtitle = subtitle;
    }
    public void setContent(String content){
        this.content = content;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setPublicationDate(LocalDateTime publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getTitle(){
        return title;
    }
    public String getSubtitle() {
        return subtitle;
    }
    public String getContent() {
        return content;
    }
    public LocalDateTime getPublicationDate() {
        return publicationDate;
    }
    public String getCategory() {
        return category;
    }
}
