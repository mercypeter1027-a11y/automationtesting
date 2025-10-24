package org.omrbranch.CategoryList;

import java.util.ArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryList {
	public int id;
	public String name;
	public String image;
	public int subcategory_count;
	public ArrayList<ChildCatList> child_cat_list;
}
