package ua.edu.ucu.apps.lab7.model;


import jakarta.persistence.*;


@Entity
@Table(name = "app_users")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    String email;
    String dob;
    Integer age;

    public AppUser() {}

    public AppUser(Long id, String email, String dob, Integer age) {
        this.id = id;
        this.email = email;
        this.dob = dob;
        this.age = age;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() {
        return email;
    }
    public String getDob() {
        return dob;
    }
    public Integer getAge() {
        return age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setAge(Integer age) {
        this.age = age;
    }


    

}
