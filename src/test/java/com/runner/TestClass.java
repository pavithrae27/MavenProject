package com.runner;

import com.base.Base_Class;

public class TestClass extends Base_Class {
	public static void main(String[] args) {
		launchBrowser("chrome");
		launchUrl("https://www.google.com/");
	}

}
