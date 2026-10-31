package org.DCL;

import javax.persistence.*;

@Entity
@Table(name="User_info")
public class User {
    
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
@Column(name="uname",nullable = false)
private String name;
@Column(nullable = false,unique = true)
private long phone;
@Column(nullable = false,unique = true)
private String mail;
@Column(nullable = false)
private String password;
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getMail() {
	return mail;
}
public void setMail(String mail) {
	this.mail = mail;
}
public long getPhone() {
	return phone;
}
public void setPhone(long phone) {
	this.phone = phone;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}


@Override
public String toString() {
	return name+"  "+phone;
	
}


	
	
	
	
}
