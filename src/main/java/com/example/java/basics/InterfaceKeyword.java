package com.example.java.basics;

/* 
1> interface is the blueprint of the class. It will provide the standard behavior of 
the class
2> In Java, an interface is a reference type, similar to a class, that can contain only
constants, method signatures, default methods, static methods, and nested types. 
3> It cannot contain instance fields or constructors.
4> An interface defines a contract for what a class can do, but it does not define how 
it does it.
5> By default scope of the variables is "public static final". It means only constant
values can be there in interface
6> We can overload and override the default method. The overriden implementation of the 
default method has high priority. So whenever we call the default method, it will call
the method from implementing class and not from the interface.
7> We can overload the static method but cannot override it. It can be directly call
using interface name. Like Car.staticMethodName
8> All methods in an interface are implicitly public (you cannot have private or protected methods in an interface).

Why Use Interfaces?
1>Abstraction: Interfaces allow you to specify what a class should do without dictating
 how it should do it.
2>Loose Coupling: By coding to an interface rather than a class, you can decouple
 your code from specific implementations, leading to greater flexibility and easier
 maintenance.
3>Multiple Implementations: Since Java allows a class to implement multiple interfaces,
 interfaces can be used to support multiple behaviors.

*/

public class InterfaceKeyword {

	public static void main(String[] args) {

		// calling default method-> here the method from implementing class called
		Honda hondaCar = new Honda();
		hondaCar.welcomemsg();

		// calling default method-> here the method from implementing class called
		Car hondaCarNew = new Honda();
		hondaCarNew.welcomemsg();

		// Calling static method
		Car.testMethod();

	}
}

interface Car {
	public static final int wheels = 4;
	int spareWheels = 1;

	void specifications();

	default void welcomemsg() {
		System.out.println("Welcome to Car interface");
	}

	static void testMethod() {
		System.out.println("This is a test static method");
	}

	static void testmethod(int a) {
		System.out.println("Implementing method overloading in interface");
	}
	
	private void test() {
		System.out.println("Test private method");
	}
	
	//public abstract void testPublic();
}

class Honda implements Car {

	@Override
	public void specifications() {
		// TODO Auto-generated method stub
		System.out.println("Spec for Honda car");
	}

	void testMethod() {
		Car.testMethod();
		System.out.println("We can have the same method in implementing class" + "but cannot be overridden");
	}

	// Note: here while overloading the default method we need to use public keyword
	// as the default method is not visible in implementing class. default method is
	// introduced only for interface and not for class
	@Override
	public void welcomemsg() {
		System.out.println("Implementing the method overriding for default method");
	}

	void abc() {

	}

}

class Tata implements Car{

	@Override
	public void specifications() {
		// TODO Auto-generated method stub
		System.out.println("Spec for TATA car");
	}
	
}
