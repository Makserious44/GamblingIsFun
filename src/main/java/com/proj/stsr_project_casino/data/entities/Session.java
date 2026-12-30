package com.proj.stsr_project_casino.data.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Entity(name = "sessions")
public class Session {
    @Id
    @GeneratedValue
    @Column(name = "sessionKey")
    private String sessionKey;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private User user;

    @Column(name = "removeAfter")
    private LocalDateTime removeAfter;
}
