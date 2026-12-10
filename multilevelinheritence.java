


import java.io.*;

class myclass{

	public int a,b,c;

	public myclass(){
		
		a=10;
		b=20;
		c=30;

	}

	public void addition(){
		
		c=a+b;
		System.out.println(" Addition result:"+c);
	}
	
}


class myclass2 extends myclass{

	public void subtraction(){

		c=a-b;
		System.out.println(" subtraction Value :"+c);
	}
}
class myclass3 extends myclass2{

	public void multiplication(){

		c=a*b;
		System.out.println("Multiplication value :"+c);
	}
}




class multilevelinheritence{

	public static void main(String []args){
		
		myclass3 m3=new myclass3();
		m3.addition();
		m3.subtraction();
		m3.multiplication();
	}
}
