import org.testng.annotations.Test;

public class PS1 extends PS{

	@Test
	public void testRun() {
		
		PS2 ps2=new PS2(3);//default constructor
		int a=3;
		int b=4;
		System.out.println(ps2.increment());
		System.out.println(ps2.decrement());
		
		dothis();
		
		PS3 ps3=new PS3(3);
		System.out.println(ps2.multiplebyTwo());
	}
		
		
	}


