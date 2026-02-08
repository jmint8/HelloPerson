package hi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 */
class PersonTest {
	
	Person C;
	Person J;
	Person Y;

	@BeforeEach
	void setUp() throws Exception 
	{
		C = new Person ("Carlos","Alcaraz",22);
		J = new Person ("Jannik","Sinner",24);
		Y = new Person("Yui","Kirigaya",13);
		
	}

	@Test
	void testToString() 
	{
		assertEquals("Person: Carlos Alcaraz, 22",C.toString());
		assertEquals("Person: Jannik Sinner, 24",J.toString());
		
	}
	

	@Test 
	void testMakePerson() throws UnderAgeException
	{
		Person child;
		try
		{
			child = C.makePerson(J);
			
			assertEquals(C.getFname(), child.getFname());
			assertEquals(J.getLname(), child.getLname());
			assertEquals(0, child.getAge());
		} catch (UnderAgeException e)
		{
			e.printStackTrace();
			fail("threw exception");
		}
		
		assertThrows(UnderAgeException.class, ()->{C.makePerson(Y);});
		
		//assertEquals(C.getFname(), child2.getFname());
		//assertEquals(Y.getLname(), child2.getLname());
		//assertEquals(0, child2.getAge());
		
	}

}
