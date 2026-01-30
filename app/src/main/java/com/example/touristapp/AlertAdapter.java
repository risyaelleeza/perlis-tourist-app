package com.example.touristapp;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.ViewHolder> {

    private Context context;
    private List<Alert> alertList;

    public AlertAdapter(Context context, List<Alert> alertList) {
        this.context = context;
        this.alertList = alertList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_alert_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alert alert = alertList.get(position);

        // 1. Set basic text data
        holder.tvTitle.setText(alert.getTitle());
        holder.tvDescription.setText(alert.getDescription());

        // Adding emojis/icons to the text for a better UI feel
        holder.tvLocation.setText("📍 " + alert.getLocation());
        holder.tvDate.setText("📅 " + alert.getDate());

        // 2. Set Alert Level with a bullet point for style
        holder.tvLevel.setText("● " + alert.getLevel());

        // 3. Dynamic Color Logic for severity badges
        String level = alert.getLevel() != null ? alert.getLevel().toUpperCase() : "LOW";
        holder.tvLevel.setText("• " + level); // Adds a nice bullet point for decoration

        switch (level) {
            case "HIGH":
                // Deep Crimson - represents high danger but stays readable
                holder.tvLevel.setTextColor(Color.parseColor("#D32F2F"));
                break;
            case "MEDIUM":
                // Golden Harvest - matches the Perlis paddy field vibe
                holder.tvLevel.setTextColor(Color.parseColor("#F57C00"));
                break;
            case "LOW":
                // Royal Sea Blue - represents the Kuala Perlis coast
                holder.tvLevel.setTextColor(Color.parseColor("#1976D2"));
                break;
            default:
                // Slate Grey - for general info
                holder.tvLevel.setTextColor(Color.parseColor("#757575"));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return alertList != null ? alertList.size() : 0;
    }

    // Static ViewHolder class to hold references
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvLocation, tvDate, tvLevel;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_alert_title);
            tvDescription = itemView.findViewById(R.id.tv_alert_description);
            tvLocation = itemView.findViewById(R.id.tv_alert_location);
            tvDate = itemView.findViewById(R.id.tv_alert_date);
            tvLevel = itemView.findViewById(R.id.tv_alert_level);
        }
    }
}