package com.TestJavaPrograms;

public class VariablesName {
    // Variable names are Case Sensitive
    // can be use of letters(A-Z,a-z), digits(0-9), underscore(_), dollar($) sign
    // cannot start with digit(0-9)
    // cannot use Java reserved keywords
    public static void main(String[] args) {
        String myFirstName = "Vishal";
        String MyLastName = "Suryawanshi";
        String _myMiddleName = "Balasaheb";
        String $myNickName = "Vishu";
        System.out.println("First Name : " + myFirstName);
        System.out.println("Last Name : " + MyLastName);
        System.out.println("Middle Name : " + _myMiddleName);
        System.out.println("Nick Name : " + $myNickName
        );

    }
}
