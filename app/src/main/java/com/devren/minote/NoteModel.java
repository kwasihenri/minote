package com.devren.minote;

import java.io.Serializable;

public class NoteModel implements Serializable {
    String title,body,info;
    Integer id,locked;

    public NoteModel(String title, String body, String info, int id, int locked) {
        this.title = title;
        this.body = body;
        this.info = info;
        this.id = id;
        this.locked = locked;
    }
}
