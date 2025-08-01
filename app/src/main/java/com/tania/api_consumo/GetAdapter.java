package com.tania.api_consumo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GetAdapter extends RecyclerView.Adapter<GetAdapter.GetViewHolder> {

    private List<Get> getList;

    public GetAdapter(List<Get> getList) {
        this.getList = getList;
    }

    @NonNull
    @Override
    public GetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.get_item, parent, false);
        return new GetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GetViewHolder holder, int position) {
        Get getItem = getList.get(position);
        holder.textViewTitle.setText(getItem.getTitle());
        holder.textViewBody.setText(getItem.getBody());
    }

    @Override
    public int getItemCount() {
        return getList.size();
    }

    public static class GetViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle;
        TextView textViewBody;

        public GetViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewBody = itemView.findViewById(R.id.textViewBody);
        }
    }
}

