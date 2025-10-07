import java.util.*;

// This class represents a Book, a type of Media with a title, authors, content, and ratings.
// A Book object can manage and store ratings, provide its content, and be compared to other Books
// on a rating basis. It implements the Media interface for interaction with other media types
// and the Comparable interface to allow for ordering amongst Books. 
public class Book implements Media, Comparable<Book> {

    private String title;
    private List<String> authors;
    private int totalRating;
    private int numRatings;
    private List<String> words;

    // Behavior: constructs a book object with the given title, authors, and content
    // Returns: nothing
    // Parameters: String title, List<String authors, Scanner content
    public Book(String title, List<String> authors, Scanner content) {
        this.words = new ArrayList<>();
        this.title = title;
        this.authors = authors;
        while(content.hasNext()){
            words.add(content.next());
        }
    }

    // Behavior: gets title of the book
    // Returns: String title
    // Parameters: none
    public String getTitle(){
        return title;
    }

    // Behavior: gets the authors of the book
    // Returns: List<String> authors
    // Parameters: none
    public List<String> getArtists(){
        return authors;
    }

    // Behavior: adds a rating to the book
    // Exceptions: IllegalArgumentException if score is negative
    // Returns: nothing
    // Parameters: int score
    public void addRating(int score){
        if(score < 0){
            throw new IllegalArgumentException("Score must be non-negative");
        }
        else{
            numRatings++;
            totalRating += score;
        }
    }

    // Behavior: gets the number of ratings the book has
    // Returns: int numRatings
    // Parameters: none
    public int getNumRatings(){
        return numRatings;
    }

    // Behavior: gets the average rating of the book
    // Returns: double average rating, or 0.0 if there are no ratings
    // Parameters: none
    public double getAverageRating(){
        if(numRatings == 0){
            return 0.0;
        }
        else{
            return (double) totalRating / numRatings;
        }
    }

    // Behavior: gets the content of the book as a list of strings
    // Returns: List<String> content
    // Parameters: none
    public List<String> getContent(){
        return words;
    }

    // Behavior: returns a string representation of the book with title author and ratings
    // Returns: String representation of the book
    // Parameters: none
    public String toString(){
        if(numRatings == 0){
            return title + " by " + authors.toString();
        }
        else{
            double roundedAvg = (int) (getAverageRating() * 100 + 0.5) / 100.0;
            return title + " by " + authors.toString() + ": " + roundedAvg + " ("
                     + numRatings + " ratings)";
        }
    }

    // Behavior: compares this book to another book based on average rating and number of ratings
    // as a tiebreaker if average rating is equal
    // Returns: int 1 if this book is greater, -1 if other book is greater, 0 if equal
    // Parameters: other Book to compare to
    public int compareTo(Book other){
        double difference = this.getAverageRating() - other.getAverageRating();
        if(difference > 0){
            return 1;
        }
        else if(difference < 0){
            return -1;
        }
        else{
            if(this.getNumRatings() > other.getNumRatings()){
                return 1;
            }
            else if(this.getNumRatings() < other.getNumRatings()){
                return -1;
            }
            else{
                return 0;
            }
        }
    }
}
