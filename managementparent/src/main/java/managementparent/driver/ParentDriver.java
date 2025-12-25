package managementparent.driver;

import java.util.List;
import java.util.Scanner;

import managementparent.entity.Parent;
import managementparent.service.PrarentService;

public class ParentDriver {
	 public static void main(String[]args) {
			PrarentService scService=new PrarentService();
			 System.out.println("WELCOME TO STUDENT CLASS");
			 boolean flag=true;
			 while(flag) {
			 System.out.println("press 1 insert school details");
			 System.out.println("press 2 update school details");
			 System.out.println("press 3 view school details");
			 System.out.println("press 4 delete school details");
			 System.out.println("press 5 exit the Application");
			
			 
			Scanner sc =new Scanner(System.in);
			System.out.println("enter your choice");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				//save student details
				System.out.println("enter the student id");
				int id=sc.nextInt();
				System.out.println("enter the student name");
				String name=sc.next();
				System.out.println("enter the student age");
				int age=sc.nextInt();
				System.out.println("enter the student address");
				String address=sc.next();
				System.out.println("enter the student phno");
				double phno=sc.nextDouble();
				Parent parent=new Parent();
				parent.setId(id);
			    parent.setName(name);
				parent.setAge(age);
				parent.setAddress(address);
				parent.setPhno(phno);
				int res=scService.save(parent);		
				if(res!=0) {
					System.out.println("dara saved!!!");
				}
				else {
					System.out.println("data not saved!!");
				}
				break;
			case 2:
				//update teacher details
				System.out.println("enter the student id to be updated");
				int scid=sc.nextInt();
				System.out.println("enter the student name to be updated");
				String scname=sc.next();
				int res1=scService.update(scname, scid);
				if(res1!=0) {
					System.out.println("data saved!!!");
				}
				else {
					System.out.println("data not saved!!");
				}
				
				break;
			case 3:
				//view teacher details
				List<Parent>parent1=scService.fetchall1();
				if(parent1!=null) {
					for(Parent n:parent1) {
						System.out.println(n);
					}
				}
					else {
						System.out.println("data not saved");
					}
				
				break;
		    case 4:
				//delete student details
		 
			    System.out.println("enter the student id to be delete");
			    int sccid=sc.nextInt();
			    int res2=scService.delete(sccid);
			    if(res2!=0) {
					System.out.println("dara saved!!!");
				}
				else {
					System.out.println("data not saved!!");
				}
		    
				break;
		    case 5:
			  scService.exit();
			  flag=false;
			  break;
			  default:
				System.out.println("invalid input");
				break;
			}
		 }
		 }
		}



