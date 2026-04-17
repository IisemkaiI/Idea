package com.example.idea.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.example.idea.data.Idea;
import com.example.idea.repository.IdeaRepository;
import java.util.List;

public class IdeaViewModel extends AndroidViewModel {

    private IdeaRepository repository;
    private final LiveData<List<Idea>> allIdeas;
    private final LiveData<List<Idea>> favoriteIdeas;
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
    }

    public LiveData<List<Idea>> getSearchedIdeas() {
        return Transformations.switchMap(searchQuery, query -> {
            if (query == null || query.trim().isEmpty()) {
                return repository.getAllIdeas();
            } else {
                return repository.searchIdeas(query.trim());
            }
        });
    }
    private final MutableLiveData<Idea> randomIdea = new MutableLiveData<>();

    public IdeaViewModel(Application application) {
        super(application);
        repository = new IdeaRepository(application.getApplicationContext());

        allIdeas = repository.getAllIdeas();
        favoriteIdeas = repository.getFavorites();

        loadRandomIdea();
    }

    public LiveData<List<Idea>> getAllIdeas() { return allIdeas; }
    public LiveData<List<Idea>> getFavoriteIdeas() { return favoriteIdeas; }
    public LiveData<Idea> getRandomIdea() { return randomIdea; }

    public void loadRandomIdea() {
        new Thread(() -> {
            Idea idea = repository.getRandomIdeaSync();
            if (idea != null) {
                randomIdea.postValue(idea);
            }
        }).start();
    }

    public void updateIdea(Idea idea) {
        repository.update(idea);
    }
    public void addIdea(Idea idea) { repository.insert(idea); }
    public void removeIdea(Idea idea) { repository.delete(idea); }
}