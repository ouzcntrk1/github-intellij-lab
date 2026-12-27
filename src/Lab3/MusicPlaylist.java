package Lab3;

//Şefik Oğuzhan Cantürk
//240446032
//19.10.2026

public class MusicPlaylist {

    private SongNode head;
    private SongNode tail;
    private SongNode current;

    public MusicPlaylist() {
        head = null;
        tail = null;
        current = null;
    }

    // add a song at the end
    public void addSong(String title) {
        SongNode newNode = new SongNode(title);

        // if playlist is empty
        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
            return;
        }

        // link after tail and update tail
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    // remove a song by title
    public void removeSong(String title) {
        SongNode temp = head;

        // find the song
        while (temp != null && !temp.title.equals(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        // only one song in playlist
        if (temp == head && temp == tail) {
            head = null;
            tail = null;
            current = null;
        }
        // removing head
        else if (temp == head) {
            head = head.next;
            head.prev = null;
            if (current == temp) {
                current = head;
            }
        }
        // removing tail
        else if (temp == tail) {
            tail = tail.prev;
            tail.next = null;
            if (current == temp) {
                current = tail;
            }
        }
        // removing from middle
        else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
            if (current == temp) {
                current = temp.next;
            }
        }

        System.out.println("Removed: " + title);
    }

    // move to next song
    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }

    // move to previous song
    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }

    // show current song
    public void displayCurrentSong() {
        if (current != null) {
            System.out.println("Current Song: " + current.title);
        } else {
            System.out.println("Playlist is empty.");
        }
    }

    // show all songs
    public void displayPlaylist() {
        SongNode temp = head;
        while (temp != null) {
            System.out.print(temp.title + " <-> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
}