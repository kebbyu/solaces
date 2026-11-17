package com.solaces_rest_gql.connection;

import com.solaces_rest_gql.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Entity
@Table(name="connections")
public class Connection {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    // follower_id is the User who is following
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name="follower_id")
    @ToString.Exclude
    private User follower;

    // following_id is the User who is being followed
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name="following_id")
    @ToString.Exclude
    private User following;

    @Column(name="created_at")
    private LocalDateTime createdAt;
}
