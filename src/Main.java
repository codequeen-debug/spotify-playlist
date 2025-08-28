import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //prompt user for username
        System.out.print("Enter your username: ");
        String username = sc.nextLine();//scanner object reading user input
        User user = new User(username);//create user name

        //Create a playlist
        System.out.print("Enter playlist name: ");
        String playlistName = sc.nextLine();
        System.out.print("Enter playlist type (pop/rock/jazz): ");
        String playlistType = sc.nextLine();

        Playlist playlist = user.createPlaylist(playlistName, playlistType);

        if (playlist == null) { //check for 1 0f 3 types exit if invalid
            System.out.println("Invalid playlist type. Exiting...");
            sc.close();
            return;
        }

        //Add songs to the playlist
        boolean addingSongs = true;
        while (addingSongs) {
            System.out.print("Enter song title: ");
            String title = sc.nextLine();

            System.out.print("Enter artist: ");
            String artist = sc.nextLine();

            System.out.print("Enter duration (minutes): ");
            double duration = Double.parseDouble(sc.nextLine());

            System.out.print("Enter genre: ");
            String genre = sc.nextLine();


            Song song = new Song(title, artist, duration, genre);
            user.addSongToPlaylist(playlist, song);

            System.out.print("Add another song? (yes/no): ");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("no")) {
                addingSongs = false;
            }
        }

        //Play all songs
        System.out.println("\n~ Playing Your Playlist ;)~");
        playlist.playAllSongs();

        sc.close();
    }
}