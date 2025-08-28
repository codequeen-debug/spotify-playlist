import java.util.ArrayList;
import java.util.List;

public class JazzPlaylist extends Playlist {
    private String name;


    public JazzPlaylist(String name) {
        this.name = name;
    }

    public void addSong(Song song) {
        getSongs().add(song);  //use parent Playlist's songs
    }

    @Override
    public void removeSong(Song song) {
        getSongs().remove(song);
    }

    //mostly resuses parent's methods
    @Override
    public void playAllSongs() {
        System.out.println("Pop Playlist: " + name);
        for (Song s : getSongs()) {
            s.play(); //play all songs
        }
    }

    @Override
    public String getName() {
        return name;
    }
}
