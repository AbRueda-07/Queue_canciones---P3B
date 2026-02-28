package umg.edu.gt.handler;

import umg.edu.gt.handler.model.Song;
import umg.edu.gt.handler.service.PlaylistService;

public class Main {

    public static void main(String[] args) {

        PlaylistService playlist = new PlaylistService();

        playlist.addSong(new Song("Flowers", "Miley Cyrus", 12, 2));
        playlist.addSong(new Song("All of Me", "John Legend", 10, 1));
        playlist.addSong(new Song("No Woman No Cry", "Bob Marley", 14, 2));
        playlist.addSong(new Song("Stay With Me", "Sam Smith", 9, 1));
        playlist.addSong(new Song("Rolling in the Deep", "Adele", 11, 2));
        playlist.addSong(new Song("Shape of You", "Ed Sheeran", 8, 1));

        playlist.playAll();
    }
}

//Codigo inicial antes de las mejoras

// package umg.edu.gt.handler;

// import umg.edu.gt.handler.model.Song;
// import umg.edu.gt.handler.service.PlaylistService;

// public class Main {

//     public static void main(String[] args) {

//         PlaylistService playlist = new PlaylistService();

//         playlist.addSong(new Song("Song A", "Artist A", 8, 2));
//         playlist.addSong(new Song("Song B", "Artist B", 6, 1));
//         playlist.addSong(new Song("Song C", "Artist C", 10, 2));
//         playlist.addSong(new Song("Song D", "Artist D", 5, 1));

//         playlist.playAll();
//     }
// }