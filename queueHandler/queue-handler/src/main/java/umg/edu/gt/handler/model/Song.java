package umg.edu.gt.handler.model;

public class Song {

    private String title;
    private String artist;
    private int duration;   // segundos
    private int priority;   // 1 = alta, 2 = normal

    public Song(String title, String artist, int duration, int priority) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty."); //El título no puede estar vacío
        }

        if (artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Artist cannot be empty.");// El artista no puede estar vacío
        }

        if (duration < 5 || duration > 30) {
            throw new IllegalArgumentException("Duration must be between 5 and 30 seconds.");// La duración debe estar entre 5 y 30 segundos
        }

        if (priority != 1 && priority != 2) {
            throw new IllegalArgumentException("Priority must be 1 (high) or 2 (normal)."); // La prioridad debe ser 1 (alta) o 2 (normal)
        }

        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return title + " - " + artist + " (" + duration + "s)";
    }
}