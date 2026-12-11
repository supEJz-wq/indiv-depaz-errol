package com.joysistvi.s12;

public class c2 {
    public static void main(String[] args) {
        int [] scores = {90,80,90};

        int passingCount = countPassing(scores);
        printReport(scores.length , passingCount);
    }

    static int countPassing(int [] scores){
        int count = 0;
        for(int x  = 0 ; x < scores.length; x++ ){
            if(scores[x] >= 75){
                count++;
            }
        }
        return count;
    }

    static void printReport(int totalCount, int passingCount){
        System.out.println("Totla Counts: " + totalCount);
        System.out.println("Total Passed: " + passingCount);
    }

}
