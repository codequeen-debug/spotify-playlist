import java.util.ArrayList;
import java.util.List;


//Playlist is the base class for all other types of playlists
public class Playlist {
    private String name;
    private List<Song> songs = new ArrayList<>();

    //privte attributes but public methods for inheritance
    public void addSong(Song s){
        songs.add(s);
    }
    public void removeSong(Song s){
        songs.remove(s);
    }
    public void playAllSongs(){
        for(Song s:songs){
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {this.name = name;
    }
    public List<Song> getSongs() {
        return songs;
    }
    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }


}

