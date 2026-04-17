package com.example.idea.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface IdeaDao {

    @Query("SELECT * FROM ideas ORDER BY RANDOM() LIMIT 1")
    LiveData<Idea> getRandomIdea();

    @Query("SELECT * FROM ideas ORDER BY RANDOM() LIMIT 1")
    Idea getRandomIdeaSync();

    @Query("SELECT * FROM ideas ORDER BY dateAdded DESC")
    LiveData<List<Idea>> getAllIdeas();

    @Query("SELECT * FROM ideas WHERE title LIKE :query OR shortDescription LIKE :query ORDER BY dateAdded DESC")
    LiveData<List<Idea>> searchIdeas(String query);

    @Query("SELECT * FROM ideas WHERE isFavorite = 1 ORDER BY dateAdded DESC")
    LiveData<List<Idea>> getFavoriteIdeas();

    @Query("SELECT * FROM ideas WHERE id = :id")
    Idea getIdeaById(int id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Idea idea);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Idea> ideas);

    @Update
    void update(Idea idea);

    @Delete
    void delete(Idea idea);
}