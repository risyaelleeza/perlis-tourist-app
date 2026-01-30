package com.example.touristapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class DestinationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_ITEM = 0;
    private static final int TYPE_FOOTER = 1;

    private final Context context;
    private List<Destination> destinationList;

    public DestinationAdapter(Context context, List<Destination> destinationList) {
        this.context = context;
        this.destinationList = destinationList;
    }

    @Override
    public int getItemViewType(int position) {
        // If the position is equal to the size of the list, it's the footer
        return (position == destinationList.size()) ? TYPE_FOOTER : TYPE_ITEM;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_FOOTER) {

            View view = LayoutInflater.from(context).inflate(R.layout.item_footer, parent, false);
            return new FooterViewHolder(view);
        } else {

            View view = LayoutInflater.from(context).inflate(R.layout.item_destination_card, parent, false);
            return new DestinationViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof DestinationViewHolder) {
            DestinationViewHolder destHolder = (DestinationViewHolder) holder;
            Destination d = destinationList.get(position);

            destHolder.tvName.setText(d.getName());
            destHolder.tvLocation.setText(d.getLocation());
            destHolder.tvRating.setText(d.getRating());
            destHolder.tvCategory.setText(d.getCategory());

            int imageRes = context.getResources().getIdentifier(d.getImageName(), "drawable", context.getPackageName());
            destHolder.ivImage.setImageResource(imageRes != 0 ? imageRes : d.getImageResId());

            // Heart Icon Toggle
            destHolder.ivHeart.setImageResource(d.isSaved() ? R.drawable.ic_heart : R.drawable.ic_heart_outline);
            destHolder.ivHeart.setOnClickListener(v -> {
                d.setSaved(!d.isSaved());
                notifyItemChanged(position);
            });

            // Navigate to Details
            destHolder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("destination_data", d);
                context.startActivity(intent);
            });
        }
        // No binding needed for FooterViewHolder if it's just static text
    }

    @Override
    public int getItemCount() {
        // Add 1 to the size to account for the footer
        return destinationList.size() + 1;
    }

    public void updateList(List<Destination> newList) {
        this.destinationList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    // ViewHolder for Destinations
    public static class DestinationViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvRating, tvCategory;
        ImageView ivImage, ivHeart;

        public DestinationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_destination_name);
            tvLocation = itemView.findViewById(R.id.tv_location);
            tvRating = itemView.findViewById(R.id.tv_rating);
            tvCategory = itemView.findViewById(R.id.tv_category_label);
            ivImage = itemView.findViewById(R.id.iv_destination_image);
            ivHeart = itemView.findViewById(R.id.iv_heart_icon);
        }
    }

    // ViewHolder for the Footer
    public static class FooterViewHolder extends RecyclerView.ViewHolder {

        public FooterViewHolder(@NonNull View itemView) {
            super(itemView);

            View aboutFooter = itemView.findViewById(R.id.btn_about_footer);

            aboutFooter.setOnClickListener(v -> {
                Context context = itemView.getContext();
                Intent intent = new Intent(context, AboutActivity.class);
                context.startActivity(intent);
            });
        }
    }

}