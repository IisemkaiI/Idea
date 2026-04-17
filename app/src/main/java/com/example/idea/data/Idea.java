package com.example.idea.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "ideas")
public class Idea {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "title")
    public String title;

    @ColumnInfo(name = "shortDescription")
    public String shortDescription;

    @ColumnInfo(name = "fullDescription")
    public String fullDescription;

    @ColumnInfo(name = "difficulty")
    public int difficulty;

    @ColumnInfo(name = "features")
    public String features;

    @ColumnInfo(name = "databaseSchema")
    public String databaseSchema;

    @ColumnInfo(name = "technologies")
    public String technologies;

    @ColumnInfo(name = "estimatedTime")
    public String estimatedTime;

    @ColumnInfo(name = "isFavorite", defaultValue = "0")
    public boolean isFavorite;

    @ColumnInfo(name = "dateAdded")
    public long dateAdded;

    public Idea() {}
}