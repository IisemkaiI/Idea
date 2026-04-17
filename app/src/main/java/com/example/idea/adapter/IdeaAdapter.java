package com.example.idea.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.idea.R;
import com.example.idea.data.Idea;

public class IdeaAdapter extends ListAdapter<Idea, IdeaAdapter.IdeaViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Idea idea);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(Idea idea);
    }

    private final OnItemClickListener itemListener;
    private final OnDeleteClickListener deleteListener;

    public IdeaAdapter(OnItemClickListener itemListener, OnDeleteClickListener deleteListener) {
        super(new DiffUtil.ItemCallback<Idea>() {
            @Override
            public boolean areItemsTheSame(@NonNull Idea oldItem, @NonNull Idea newItem) {
                return oldItem.id == newItem.id;
            }

            @Override
            public boolean areContentsTheSame(@NonNull Idea oldItem, @NonNull Idea newItem) {
                return oldItem.equals(newItem);
            }
        });
        this.itemListener = itemListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public IdeaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_idea, parent, false);
        return new IdeaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IdeaViewHolder holder, int position) {
        Idea current = getItem(position);

        holder.tvTitle.setText(current.title);
        holder.tvShortDesc.setText(current.shortDescription);
        holder.tvDifficulty.setText("Сложность: " + current.difficulty);

        holder.itemView.setOnClickListener(v -> itemListener.onItemClick(current));
        holder.btnDelete.setOnClickListener(v -> deleteListener.onDeleteClick(current));
    }

    static class IdeaViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvShortDesc, tvDifficulty;
        ImageButton btnDelete;

        public IdeaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvShortDesc = itemView.findViewById(R.id.tvShortDesc);
            tvDifficulty = itemView.findViewById(R.id.tvDifficulty);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}