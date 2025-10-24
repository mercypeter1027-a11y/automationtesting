package org.omrbranch.ManageUser;

import java.util.ArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserFavourite_Output_Pojo {
	  public int status;
	    public String message;
	    public ArrayList<ManageUserFavourite> data;
	    public int cart_count;
	    public String currency;
}
