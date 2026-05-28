package digitalProducts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_data {
	public static void main(String[] args) {
		//Step 1 Load or Register Driver
		try {
			Class.forName("org.postgresql.Driver");

		//Step 2 Establish Connection
			String url="jdbc:postgresql://localhost:5432/product";
			String user="postgres";
			String password="root";
			Connection connection=DriverManager.getConnection(url, user, password);
			
		//Step 3 Prepare Statement
//			//For creating table
//			String createQuery="create table if not exists product_details(pid integer primary key, pname character varying, price double precision, ratings double precision)";
			
			//For inserting data
//			String insertDataQuery=("insert into product_details values(101,'phone',45000.0,4.5)");
			
			//Inserting multiple data at once
//			String insertDataQuery=("insert into product_details values(102,'laptop',65000.0,4.6),(103,'tablet',80000,4.3),(104,'TV',43000,4.9)");
			
			//Updating table
//			String updateQuery=("update product_details set ratings=3.8 where pid=102");
			
			//Delete a row
			String deleteQuery=("delete from product_details where pid=104");
			Statement statement=connection.createStatement();
			
		//Step 4 Execute Statement
//			statement.execute(createQuery);
//			statement.execute(insertDataQuery);
//			statement.execute(updateQuery);
			statement.execute(deleteQuery);
			
		//Step 5 Close Statement
			statement.close();
//			System.out.println("Table created successfully!");
//			System.out.println("Data inserted");
//			System.out.println("Rows added");
//			System.out.println("Table Updated");
			System.out.println("Row deleted");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
