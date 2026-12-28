package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.VersionViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item);
    }

    private final List<AndroidVersion> versionList = new ArrayList<>();
    private final OnItemClickListener listener;

    public VersionAdapter(List<AndroidVersion> initialList, OnItemClickListener listener) {
        this.versionList.addAll(initialList);
        this.listener = listener;
    }

    public void updateData(List<AndroidVersion> newList) {
        versionList.clear();
        versionList.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);
        holder.ivLogo.setImageResource(item.getImageResId());
        holder.tvCodeName.setText(item.getCodeName());
        holder.tvVersion.setText("Android " + item.getVersion());

        int bgColorRes = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        int bgColor = ContextCompat.getColor(holder.itemView.getContext(), bgColorRes);
        holder.cardItem.setCardBackgroundColor(bgColor);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardItem;
        ImageView ivLogo;
        TextView tvCodeName;
        TextView tvVersion;

        VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardItem = itemView.findViewById(R.id.cardItem);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}