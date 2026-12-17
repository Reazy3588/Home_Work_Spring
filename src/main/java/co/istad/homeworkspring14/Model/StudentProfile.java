package co.istad.homeworkspring14.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @Column(name = "user_id", length = 255, nullable = false)
    private String userId;

    @Column(length = 255)
    private String biography;

    @Column(name = "facebook_link", length = 255)
    private String facebookLink;

    @Column(name = "github_link", length = 255)
    private String githubLink;

    @Column(length = 255)
    private String major;

    @Column(name = "phone_number", length = 255)
    private String phoneNumber;

    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments;

    @Column(length = 255)
    private String university;
}