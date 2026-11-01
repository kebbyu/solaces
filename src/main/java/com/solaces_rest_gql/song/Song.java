package com.solaces_rest_gql.song;

import com.solaces_rest_gql.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name="songs")
public class Song {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="album_name")
    private String albumName;

    @Column(name="cover")
    private String cover;

    @Column(name="length")
    private Double length;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @Column(name="time_created")
    private String timeCreated;
}
