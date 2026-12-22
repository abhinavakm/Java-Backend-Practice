package com.sample.inv;
import com.sample.Initiate;

//Different package not a subclass
public class Academy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Initiate in =  new Initiate();
		//System.out.println(in.a);//this is error private
		//System.out.println(in.b);//default
		//System.out.println(in.c);//protected 
		System.out.println(in.d);//public
	}

}
