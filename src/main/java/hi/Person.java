package hi;

public class Person 
{
	String firstName;
	String lastName;
	int personAge;
	
	/**
	 * @param fname - first name
	 * @param lname - last name 
	 * @param age - obv
	 */
	public Person(String fname, String lname, int age) 
	{
		this.firstName = fname;
		this.lastName = lname;
		this.personAge = age;
	}

	/**
	 * @return the fname
	 */
	public String getFname() {
		return firstName;
	}

	/**
	 * @param fname the fname to set
	 */
	public void setFname(String fname) {
		this.firstName = fname;
	}

	/**
	 * @return the lname
	 */
	public String getLname() {
		return lastName;
	}

	/**
	 * @param lname the lname to set
	 */
	public void setLname(String lname) {
		this.lastName = lname;
	}

	/**
	 * @return the age
	 */
	public int getAge() {
		return personAge;
	}

	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.personAge = age;
	}

	@Override
	public String toString() 
	{
		return "Person: "+ firstName + " " + lastName + ", " + personAge;
	}
	
	
	public Person makePerson(Person that) throws UnderAgeException
	{
		if(this.personAge < 18 | that.personAge < 18)
		{
			throw new UnderAgeException();
		}
		Person child = new Person(this.firstName, that.lastName,0);
		return child;
	}
	
	
	
	public static void main(String[] args)
	{
		Person c = new Person("Carlos","Alcaraz",22);
		System.out.println("C "+c);
		
		
	}
	
}


