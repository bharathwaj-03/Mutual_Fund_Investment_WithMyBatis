package com.crimsonlogic.mutualfundinvestmentportfolio;

import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu.MainMenu;

import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//outer:
//for(int i=0;i<=2;i++){
//    switch (i){
//        case 1:continue outer;
//        default:
//            System.out.println(i);
//    }
//    System.out.println("A");
//}

//        System.out.println("Application Started");
        MainMenu menu =
                new MainMenu();

        menu.displayMainMenu();
    }
}