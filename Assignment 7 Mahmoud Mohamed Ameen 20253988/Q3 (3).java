package javaapplication79;

public class Movie {
    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "";
        director = "";
        rating = 0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}


package javaapplication79;

import java.util.Scanner;

public class JavaApplication79 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = input.nextInt();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            input.nextLine();

            System.out.print("Enter movie title: ");
            String title = input.nextLine();

            System.out.print("Enter director: ");
            String director = input.nextLine();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();

            movies[i] = new Movie(title, director, rating);
        }

        movies[0].updateRating(9.0);

        for (int i = 0; i < n; i++) {
            System.out.println("Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());
            System.out.println("Recommended: " + movies[i].isRecommended());
        }

        input.close();
    }
}