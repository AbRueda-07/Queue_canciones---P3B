package umg.edu.gt.handler.service;

import umg.edu.gt.handler.model.Song;
import umg.edu.gt.queue.Queue;

import java.util.ArrayList;
import java.util.List;

public class PlaylistService {

    private Queue<Song> highPriorityQueue;
    private Queue<Song> normalPriorityQueue;
    private List<Song> history;

    public PlaylistService() {
        this.highPriorityQueue = new Queue<>();
        this.normalPriorityQueue = new Queue<>();
        this.history = new ArrayList<>();
    }

    public void addSong(Song song) {

        if (song.getPriority() == 1) {
            highPriorityQueue.enqueue(song);
        } else {
            normalPriorityQueue.enqueue(song);
        }

        System.out.println("[LOG] Added/Agregado: " + song);
    }

    public Song getNextSong() {

        if (!highPriorityQueue.isEmpty()) {
            return highPriorityQueue.dequeue();
        }

        if (!normalPriorityQueue.isEmpty()) {
            return normalPriorityQueue.dequeue();
        }

        return null;
    }

    public boolean hasSongs() {
        return !highPriorityQueue.isEmpty() || !normalPriorityQueue.isEmpty();
    }

    public void playAll() {

        System.out.println("[LOG] Starting playlist...");

        while (hasSongs()) {

            Song current = getNextSong();

            if (current == null) {
                break;
            }

            System.out.println("[LOG] Now playing: " + current);

            int total = current.getDuration();

            for (int i = 1; i <= total; i++) {

                int progressBars = (int) Math.round((double) i * 10 / total);                   
                StringBuilder bar = new StringBuilder("[");
                                
                for (int j = 0; j < 10; j++) {
                    if (j < progressBars) {
                        bar.append("#");
                    } else {
                        bar.append("-");
                    }
                }

                bar.append("]");

                System.out.println("[LOG] Playing: "
                        + current.getTitle() + " "
                        + bar + " "
                        + i + "s / " + total + "s");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("[LOG] Playback interrupted.");
                    return;
                }
            }

            System.out.println("[LOG] Finished: " + current.getTitle());

            // Guardar en historial
            history.add(current);
        }

        System.out.println("\n[LOG] Playlist finished.");
        System.out.println("[LOG] Playback History:");

        int index = 1;
        for (Song song : history) {
            System.out.println(index++ + ". "
                    + song.getTitle() + " - "
                    + song.getArtist());
        }
    }
}