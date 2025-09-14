package com.example.java.basics;

/*Abstraction is process of hiding a specific data. Abstraction is done on class level as
well as method level. 
1. If the class has a at least one abstract method then class must be abstract.
2. Abstract class may or may not have any abstract methods
3. We cannot instantiate the abstract class. But it can be done using the constructor.
4. The implementation of the abstract class is provided by the subclass extending the abstract class
5. If the subclass don't wants to provide the implementation of abstract methods in the super class then
 it should again be a abstract class. Now the class extending the subclass not have compulsion to provide implementation 
 of the super class abstract method.
6. Abstract class cannot be a final as it have unimplemented methods.
7. Creating a object using super/abstract class will only provide features from super class and not subclass.
8. default method not allowed in abstract class.
9. we can only use access modifiers along with abstract keyword that is public / protected only
10. Static  or final method or both can have overloading but not overriding
*/
public class AbstractionClass {
	public static void main(String args[]) {
		// Animal an= new Animal(); -> We cannot instantiate the abstract class
		Syndra syndra = new Syndra(); // This will invoke the constructor from Animal
		Animal syn = new Syndra(); // can only access superclass methods.
		syn.welcome();
		Animal.welcome(); // static method Animal.finalMethod(2);
		Animal.finalMethod();

	}
}

abstract class Animal {
	public Animal() {
		System.out.println("Invoking the abstract class");
		privateMethod();
	}

	private void privateMethod() {
		System.out.println("This is a private method from super class");
	}

	public static void welcome() {
		System.out.println("Wecome to animal class");
	}

	public static void welcome(int a) {
		System.out.println("Wecome to animal class with method overloading");
	}

	public static final void finalMethod(int count) {
		System.out.println("Wecome to animal class with final method" + count);
	}

	public static final void finalMethod() {
		System.out.println("Wecome to animal class with final static method oveloading");
	}

	void testMethod() {
		System.out.println("To check default behaviour");
	}

	protected abstract void noOfLegs();
	
	private void testPrivate() {
		System.out.println("This is test private method");
	}
}

class Cat extends Animal {
	public void sound() {
		System.out.println("mewwwwww....");
	}

	@Override
	protected void noOfLegs() {
		// TODO Auto-generated method stub

	}

}

class Syndra extends Cat {
	@Override
	public void noOfLegs() {
		System.out.println("I have 4 legs");

	}
}
