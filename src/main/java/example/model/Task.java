package example.model;

import jakarta.persistence.*;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private boolean completed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // Vincula a tarefa a um usuário

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category; // Vincula a tarefa a uma categoria

    // Construtores, Getters e Setters
}