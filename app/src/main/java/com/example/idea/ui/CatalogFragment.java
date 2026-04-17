package com.example.idea.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.example.idea.DetailActivity;
import com.example.idea.R;
import com.example.idea.adapter.IdeaAdapter;
import com.example.idea.data.Idea;
import com.example.idea.viewmodel.IdeaViewModel;
import com.example.idea.viewmodel.IdeaViewModelFactory;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class CatalogFragment extends Fragment {

    private IdeaViewModel viewModel;
    private IdeaAdapter adapter;
    private TextView tvEmpty;
    private SearchView searchView;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_catalog, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewIdeas);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        searchView = view.findViewById(R.id.searchView);
        FloatingActionButton fab = view.findViewById(R.id.fabAddIdea);

        adapter = new IdeaAdapter(this::openDetails, this::deleteIdea);
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity(), new IdeaViewModelFactory(requireActivity().getApplication()))
                .get(IdeaViewModel.class);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            public boolean onQueryTextSubmit(String q) { hideKeyboard(); searchView.clearFocus(); return true; }
            public boolean onQueryTextChange(String newText) { viewModel.setSearchQuery(newText); return true; }
        });

        viewModel.getSearchedIdeas().observe(getViewLifecycleOwner(), ideas -> {
            adapter.submitList(ideas);
            boolean empty = ideas == null || ideas.isEmpty();
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            recyclerView.setVisibility(empty ? View.GONE : View.VISIBLE);
        });

        fab.setOnClickListener(v -> showAddDialog());
    }

    private void openDetails(Idea idea) {
        Intent i = new Intent(requireContext(), DetailActivity.class);
        i.putExtra(DetailActivity.EXTRA_IDEA_ID, idea.id);
        startActivity(i);
    }

    private void deleteIdea(Idea idea) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Удалить идею?")
                .setMessage("«" + idea.title + "» будет удалена из базы.")
                .setPositiveButton("Удалить", (d, w) -> viewModel.removeIdea(idea))
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void showAddDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_idea, null);
        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etDesc = dialogView.findViewById(R.id.etDesc);

        new AlertDialog.Builder(requireContext())
                .setTitle("Новая идея")
                .setView(dialogView)
                .setPositiveButton("Сохранить", (d, w) -> {
                    String title = etTitle.getText().toString().trim();
                    String desc = etDesc.getText().toString().trim();

                    if (title.isEmpty()) {
                        Toast.makeText(getContext(), "Введите название!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Idea newIdea = new Idea();
                    newIdea.title = title;
                    newIdea.shortDescription = desc.isEmpty() ? "Пользовательская идея" : desc;
                    newIdea.fullDescription = desc;
                    newIdea.difficulty = 2;
                    newIdea.features = "[]";
                    newIdea.databaseSchema = "Нет";
                    newIdea.technologies = "[]";
                    newIdea.estimatedTime = "Не указано";
                    newIdea.isFavorite = false;
                    newIdea.dateAdded = System.currentTimeMillis();

                    viewModel.addIdea(newIdea);
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) requireContext().getSystemService(getContext().INPUT_METHOD_SERVICE);
        if (imm != null) imm.hideSoftInputFromWindow(searchView.getWindowToken(), 0);
    }
}