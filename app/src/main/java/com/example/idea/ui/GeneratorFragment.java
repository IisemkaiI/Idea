package com.example.idea.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.idea.R;
import com.example.idea.data.Idea;
import com.example.idea.viewmodel.IdeaViewModel;
import com.example.idea.viewmodel.IdeaViewModelFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeneratorFragment extends Fragment {

    private IdeaViewModel viewModel;
    private TextView tvTitle, tvDesc, tvDifficulty;
    private Button btnGenerate, btnCopy;
    private Idea currentIdea;

    private List<Idea> allIdeasList = new ArrayList<>();
    private boolean isSpinning = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_generator, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvTitle = view.findViewById(R.id.tvRandomTitle);
        tvDesc = view.findViewById(R.id.tvRandomDesc);
        tvDifficulty = view.findViewById(R.id.tvRandomDifficulty);
        btnGenerate = view.findViewById(R.id.btnGenerate);
        btnCopy = view.findViewById(R.id.btnCopy);

        viewModel = new ViewModelProvider(
                requireActivity(),
                new IdeaViewModelFactory(requireActivity().getApplication())
        ).get(IdeaViewModel.class);

        viewModel.getAllIdeas().observe(getViewLifecycleOwner(), ideas -> {
            if (ideas != null && !ideas.isEmpty()) {
                allIdeasList = new ArrayList<>(ideas);
            }
        });

        viewModel.getRandomIdea().observe(getViewLifecycleOwner(), idea -> {
            if (idea != null && !isSpinning) {
                currentIdea = idea;
                updateUI(idea);
            }
        });

        btnGenerate.setOnClickListener(v -> {
            if (isSpinning || allIdeasList.isEmpty()) return;
            startRouletteAnimation();
        });

        btnCopy.setOnClickListener(v -> {
            if (currentIdea != null) {
                String text = currentIdea.title + "\n\n" + currentIdea.fullDescription +
                        "\n\nВремя: " + currentIdea.estimatedTime +
                        "\nСтек: " + currentIdea.technologies;

                ClipboardManager clipboard = (ClipboardManager) requireContext()
                        .getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Idea", text);
                clipboard.setPrimaryClip(clip);

                Toast.makeText(getContext(), "Скопировано!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Сначала крути!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startRouletteAnimation() {
        isSpinning = true;
        btnGenerate.setEnabled(false);
        btnGenerate.setText("🎲 Кручу...");

        final long duration = 1500;
        final long interval = 70;
        final Handler handler = new Handler(Looper.getMainLooper());
        final long endTime = System.currentTimeMillis() + duration;
        final Random random = new Random();

        Runnable spinStep = new Runnable() {
            @Override
            public void run() {
                if (System.currentTimeMillis() < endTime) {
                    Idea tempIdea = allIdeasList.get(random.nextInt(allIdeasList.size()));
                    updateUI(tempIdea);
                    handler.postDelayed(this, interval);
                } else {
                    viewModel.loadRandomIdea();
                    isSpinning = false;
                    btnGenerate.setEnabled(true);
                    btnGenerate.setText("Случайная идея");
                }
            }
        };
        handler.post(spinStep);
    }

    private void updateUI(Idea idea) {
        tvTitle.setText(idea.title);
        tvDesc.setText(idea.fullDescription);
        tvDifficulty.setText("Сложность: " + idea.difficulty);
    }
}