package Prac.Dto;

public class PracDto {
	int id;
	String username;
	String password;
	String email;
	
	
	public PracDto(int id, String username, String password, String email) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
	
	
	public PracDto(String username, String password, String email) {
		this.username = username;
		this.password = password;
		this.email = email;
	}



	public PracDto(int id) {
		this.id = id;
	}



	public PracDto(String username) {
		this.username = username;
	}



	public PracDto() {
	}



	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
