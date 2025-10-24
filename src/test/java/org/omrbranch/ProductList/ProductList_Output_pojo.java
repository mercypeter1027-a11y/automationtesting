package org.omrbranch.ProductList;

import java.util.ArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductList_Output_pojo {
	 public int status;
	    public String message;
	    public String currency;
	    public ArrayList<ProductList> data;
	    public String banner;
	    public int cart_count;
}
