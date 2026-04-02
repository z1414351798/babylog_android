package com.z.babylog.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Record {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;

    public String content;

    public String time;
    // 媒体路径
    private String mediaPath;
    // mediaType :0=文字 1=图片 2=视频
    private int mediaType;

    // Getter for mediaPath
    public String getMediaPath() {
        return mediaPath;
    }

    // Setter for mediaPath
    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }

    // Getter for mediaType
    public int getMediaType() {
        return mediaType;
    }

    // Setter for mediaType
    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}