package test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeDao {

	public static void main(String[] args) {

		//Step:1 Reading details from hibernate configuration file
				Configuration conf=new Configuration();
				conf.configure("hibernate.cfg.xml");
				
				//Step:2 
				
				SessionFactory factory=conf.buildSessionFactory();
				
				//Step: 3
				
				Session session=factory.openSession();
				
				//Step: 4
				
				Transaction tx=session.beginTransaction();
				
				Employee emp = new Employee();
				emp.setId(101);
				emp.setName("Deepak");
				emp.setSalary(698899);
				session.save(emp);
				
				tx.commit();
				session.close();
				factory.close();
				
				System.out.println("Details Added Successfully");
				
	}

}
