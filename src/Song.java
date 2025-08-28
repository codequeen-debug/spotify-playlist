import java.util.List;

class Song extends Playlist {
    private String title;
    private String artist;
    private double duration;
    private String genre;//genre introduced

    //create song object by initializing variables
    public Song(String title, String artist, double duration, String genre) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.genre = genre;

    }


public String getTitle() { return title; }


    public void setTitle(String title) {
        this.title = title;

    }
    public String getArtist() {
        return artist; }
    public void setArtist(List<Song> songs) {}
public double getDuration() { return duration; }
public String getGenre() { return genre; }

    //Method to "play" the song called by console print
public void play() {
    System.out.printf("Playing: %s by %s (%.2f mins, Genre: %s)%n",
            title, artist, duration, genre);
}
}
