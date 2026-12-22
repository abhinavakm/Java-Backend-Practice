package com.sample.inv;
import com.sample.Initiate;

//Different package subclass
public class Premium extends Initiate{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Premium ini = new Premium();
		//System.out.println(ini.a);//this is error private
		//System.out.println(ini.b);// this is error default
		System.out.println(ini.c);
		System.out.println(ini.d);

	}

}
