//https://codenuclear.com/serialization-deserialization-java/
//package com.codenuclear.serialization;

import java.io.Serializable;

public class UserVO implements Serializable {

	private static final long serialVersionUID = -8744169653811326042L;
	private String name;
	private String username;
	private String location;
	private transient String password;
    //transient protects the field from being saved during the 
	//process of serialization
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
    public String getLocation() {
		return location;
	}
	
    public void setLocation(String location) {
		this.location = location;
	}
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", username=" + username + ", password=" + password + ", location=" + location + "]";
	}

}
