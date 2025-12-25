package managementparent.entity;

public class Parent {
	private int id;
	private String name;
	private int age;
	private String address;
	private double phno;
		 public Parent(int id, String name,int age, String address,double phno) {
		// TODO Auto-generated constructor stub
			 super();
			 this.id=id;
			 this.name=name;
			 this.age=age;
			 this.address=address;
			 this.phno=phno;
	}
		
		 public Parent() {
			// TODO Auto-generated constructor stub
		}

		@Override
		public String toString() {
			return "Teacher [id=" + id + ", name=" + name + ",age=" + age +", address=" + address + ",phno=" + phno +"]";
		}
		 public int getId() {
			 return id;
		 }
		 public void setId(int id) {
			 this.id=id;
			
		}
		 public String getName() {
			 return name;
		 }
		 public void setName(String name) {
			 this.name=name;
			
		}
		 public int getAge() {
			 return age;
		 }
		 public void setAge(int age) {
			 this.age=age;
		 }
		public String getAddress() {
			 return address;
		 }
		 public void setAddress(String address) {
			 this.address=address;
			
		}
		 public double getPhno() {
			 return phno;
		 }
		 public void setPhno(double phno) {
			 this.phno=phno;
		 }
		 
	}



