package com.devforge.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;

@Entity
@Table(name = "tool_history")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ToolHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_firebase_uid", nullable = false)
    private User user;

    @Column(name = "tool_name", nullable = false, length = 50)
    private String toolName;

    @Column(name = "input_summary", columnDefinition = "TEXT")
    private String inputSummary;

    @CreationTimestamp
    @Column(name = "used_at", updatable = false)
    private Instant usedAt;
}
