package taskmanagement.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@JsonPropertyOrder({"id", "title", "description", "status", "author"})
@NoArgsConstructor
public class Task {
    @Id
    @GeneratedValue
    private Integer id;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private TaskStatus status;
    private String author;

    public Task(String title, String description, String author) {
        this.title = title;
        this.description = description;
        this.status = TaskStatus.CREATED;
        this.author = author;
    }

    enum TaskStatus {
        CREATED
    }
}