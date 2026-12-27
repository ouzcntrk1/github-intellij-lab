package Lab3;

//Şefik Oğuzhan Cantürk
//240446032
//19.10.2026

public class SongNode {

    String title;
    SongNode prev;
    SongNode next;

    public SongNode(String title) {
        this.title = title;
        this.prev = null;
        this.next = null;
    }
}