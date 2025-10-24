package com.omrbranch.pojo.login;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserRole_Login {
	
	    public int id;
	    public String role;
	    public String name;
	    public String status;
	    public String created_at;
	    public String updated_at;
	    public Pivot_login pivot;
	}
