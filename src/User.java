import java.util.ArrayList;
import java.util.List;


//the user can access multiple playlists
class User {
    private String username;
    private List<Playlist> playlists;

    public User(String username) {
        //username and empty list created
        this.username = username;
        this.playlists = new ArrayList<>();}

    //each playlist is created by type
    public Playlist createPlaylist(String name, String type) {
        Playlist playlist = null;
        //based on type the playlist subclass is selected
        switch (type.toLowerCase()) {
            case "pop": playlist = new PopPlaylist(name); break;
            case "rock": playlist = new RockPlaylist(name); break;
            case "jazz": playlist = new JazzPlaylist(name); break;
            default: System.out.println("Unknown type."); break;
        }
        if (playlist != null) playlists.add(playlist);
        return playlist; //return valid playlst
    }

    public void deletePlaylist(Playlist playlist) {
        playlists.remove(playlist);
    }

    public void addSongToPlaylist(Playlist playlist, Song song) {
        playlist.addSong(song);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlist.removeSong(song);
    }

    public List<Playlist> getPlaylists() { return playlists; }
}
