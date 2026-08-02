package com.crimsonlogic.mutualfundinvestmentportfolio;

import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu.MainMenu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Application Started");
        MainMenu menu =
                new MainMenu();

        menu.displayMainMenu();
    }
}