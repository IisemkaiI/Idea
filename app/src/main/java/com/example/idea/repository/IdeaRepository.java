package com.example.idea.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.example.idea.data.AppDatabase;
import com.example.idea.data.Idea;
import com.example.idea.data.IdeaDao;
import java.util.List;

public class IdeaRepository {
    private IdeaDao ideaDao;

    public IdeaRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        ideaDao = db.ideaDao();
    }
    public LiveData<List<Idea>> searchIdeas(String query) {
        return ideaDao.searchIdeas("%" + query + "%");
    }
    public Idea getRandomIdeaSync() {
        try {
            return ideaDao.getRandomIdeaSync();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public LiveData<Idea> getRandomIdea() {
        return ideaDao.getRandomIdea();
    }


    public LiveData<List<Idea>> getAllIdeas() {
        return ideaDao.getAllIdeas();
    }

    public LiveData<List<Idea>> getFavorites() {
        return ideaDao.getFavoriteIdeas();
    }

    public void update(Idea idea) {
        new Thread(() -> ideaDao.update(idea)).start();
    }

    public void insertAll(List<Idea> ideas) {
        new Thread(() -> ideaDao.insertAll(ideas)).start();
    }

    public void insert(Idea idea) {
        new Thread(() -> ideaDao.insert(idea)).start();
    }
    public void delete(Idea idea) {
        new Thread(() -> ideaDao.delete(idea)).start();
    }
}