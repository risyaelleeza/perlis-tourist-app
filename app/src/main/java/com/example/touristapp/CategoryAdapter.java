package com.example.touristapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    private List<Category> categories;
    private OnCategoryClickListener listener;

    public interface OnCategoryClickListener {
        void onCategoryClick(Category category);
    }

    public CategoryAdapter(List<Category> categories, OnCategoryClickListener listener) {
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Category category = categories.get(position);
        holder.tvCategory.setText(category.getName());

        // 1. Set UI State
        if (category.isSelected()) {
            holder.tvCategory.setBackgroundResource(R.drawable.label_bg_selected);
            holder.tvCategory.setTextColor(android.graphics.Color.WHITE);
        } else {
            holder.tvCategory.setBackgroundResource(R.drawable.label_bg);
            holder.tvCategory.setTextColor(android.graphics.Color.BLACK);
        }

        holder.itemView.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos == RecyclerView.NO_POSITION || category.isSelected()) return;

            // 2. Find and unselect the previous item
            int previousSelectedPos = -1;
            for (int i = 0; i < categories.size(); i++) {
                if (categories.get(i).isSelected()) {
                    categories.get(i).setSelected(false);
                    previousSelectedPos = i;
                    break;
                }
            }

            // 3. Select current item
            category.setSelected(true);

            // 4. SMART UPDATE: Avoid notifyDataSetChanged()
            if (previousSelectedPos != -1) {
                notifyItemChanged(previousSelectedPos);
            }
            notifyItemChanged(currentPos);

            if (listener != null) {
                listener.onCategoryClick(category);
            }
        });
    }

    @Override
    public int getItemCount() { return categories.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_category_name);
        }
    }
}