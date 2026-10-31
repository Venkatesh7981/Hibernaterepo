package JPA.org;

import  javax.persistence.*;

@Entity
@Table(name="user_info")

public class User {
  
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="uname",nullable = false)
	private String name;
	@Column(nullable = false,unique = true)
	private long phno;
	@Column(nullable = false,unique = true)
	private String email;
	@Column(nullable = false)
	private String password;
	
	
	
	
	private String getPassword() {
		return password;
	}
	private void setPassword(String password) {
		this.password = password;
	}
	private String getEmail() {
		return email;
	}
	private void setEmail(String email) {
		this.email = email;
	}
	private long getPhno() {
		return phno;
	}
	private void setPhno(long phno) {
		this.phno = phno;
	}
	private String getName() {
		return name;
	}
	private void setName(String name) {
		this.name = name;
	}
	private int getId() {
		return id;
	}
	private void setId(int id) {
		this.id = id;
	}
	
	
	
}
