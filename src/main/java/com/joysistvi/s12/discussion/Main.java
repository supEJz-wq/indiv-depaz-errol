package com.joysistvi.s12.discussion;

public class Main {
    public static void main(String[] args) {

        laptop lptop = new laptop();

        lptop.brand="Asus";
        lptop.color="Blue";
        lptop.cpu="Intel";

        lptop.browse();
        lptop.editVideo();
        lptop.playGames();
        lptop.watchMovie();
        lptop.storeFiles();

        laptop lptop2 = new laptop();

        lptop2.brand="Aasus";
        lptop2.color="violet";
        lptop2.cpu="Intel";


        lptop2.browse();
        lptop2.editVideo();
        lptop2.playGames();
        lptop2.watchMovie();
        lptop2.storeFiles();
    }
}
