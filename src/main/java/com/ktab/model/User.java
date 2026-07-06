package com.ktab.model;

import io.micrometer.common.lang.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "users")
public class User extends AbstractModel{
   
    
    @Column(unique = true,nullable = false)
    @NotEmpty
    private String userName;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String role; 

   
	public User(Long id, String userName, String password, String role) {
		super(id);
		this.userName = userName;
		this.password = password;
		this.role = role;
	}
	public User() {
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
}