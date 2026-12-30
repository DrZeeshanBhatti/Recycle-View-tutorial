package com.drzeeshan.recview;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

// Adapter connects DATA with the RecyclerView UI
public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    ArrayList<String> topicList;

    // Constructor receives list from Activity
    public TopicAdapter(ArrayList<String> topicList) {
        this.topicList = topicList;
    }

    // Inflate (show) each card layout
    //Purpose: Create the layout for each card row
    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic, parent, false);
        return new TopicViewHolder(view);
    }

    // Bind data to each card
    //Purpose: Put data into each card
    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        holder.tvTopicName.setText(topicList.get(position));
        //topicList.get(position) gets the correct item
        //setText() displays it in the TextView

    }

    @Override
    //Purpose: Tell RecyclerView how many items to display
    public int getItemCount() {
        return topicList.size(); // total items in RecyclerView
    }

    // ViewHolder holds layout views
    //Purpose: Store and reuse views for better performance
    public class TopicViewHolder extends RecyclerView.ViewHolder {
        TextView tvTopicName;

        public TopicViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTopicName = itemView.findViewById(R.id.tvTopicName);
        }
    }
}
