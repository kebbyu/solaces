package com.solaces_rest_gql.user;

import java.util.ArrayList;
import java.util.List;

import com.solaces_rest_gql.connection.Connection;
import com.solaces_rest_gql.post.Post;
import com.solaces_rest_gql.song.Song;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Setter
@Getter
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;    

    @Column(name="username")
    private String username;

    @Column(name="password")
    private String password;

    @Column(name="email")
    private String email;

    @Column(name="time_created")
    private String timeCreated;

    @Column(name="avatar_reference")
    private String avatarReference;

    @Column(name="bio")
    private String bio;

    @OneToMany(mappedBy="user", cascade={CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval=true)
    @Builder.Default
    private List<Post> posts = new ArrayList<>();

    public void addPost(Post post) {
        posts.add(post);
        post.setUser(this);
    }

    public void removePost(Post post) {
        posts.remove(post);
        post.setUser(null);
    }

    @OneToMany(mappedBy="user")
    @Builder.Default
    private List<Song> songs = new ArrayList<>();

    public void addSong(Song song) {
        songs.add(song);
        song.setUser(this);
    }

    public void removeSong(Song song) {
        songs.remove(song);
        song.setUser(null);
    }

    @OneToOne(mappedBy="user")
    private Connection connection;
}
