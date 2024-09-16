package com.core;

/**
 * @author manhkm
 * @created 9/16/2024
 * @project question-exam
 * @description:
 */
public class Q3Movie {
    private int butter = 5;
    private Q3Movie(){}

    protected class Popcorn{
        private Popcorn(){}
        // static
        public int butter = 10;
        public void startMovie(){
            System.out.println(butter);
        }
    }

    public static void main(String[] args) {
        var movie = new Q3Movie();
        Q3Movie.Popcorn in = new Q3Movie().new Popcorn();
        in.startMovie();
    }
}
