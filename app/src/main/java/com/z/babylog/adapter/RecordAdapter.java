package com.z.babylog.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.z.babylog.R;
import com.z.babylog.entity.Record;
import com.z.babylog.ui.MediaViewerActivity;

import java.util.ArrayList;
import java.util.List;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.ViewHolder> {

    private List<Record> recordList = new ArrayList<>();


    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title;
        TextView content;
        TextView time;

        ImageView imgMedia;

        public ViewHolder(View view) {

            super(view);

            title = view.findViewById(R.id.tvTitle);
            content = view.findViewById(R.id.tvContent);
            time = view.findViewById(R.id.tvTime);

            imgMedia = view.findViewById(R.id.img);
        }
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_record,parent,false);

        return new ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Record record = recordList.get(position);

        holder.title.setText(record.getTitle());
        holder.content.setText(record.getContent());
        holder.time.setText(record.getTime());


        if(record.getMediaType() == 1){

            holder.imgMedia.setVisibility(View.VISIBLE);

            Glide.with(holder.itemView.getContext())
                    .load(record.getMediaPath())
                    .into(holder.imgMedia);

        }
        else if(record.getMediaType() == 2){

            holder.imgMedia.setVisibility(View.VISIBLE);

            Glide.with(holder.itemView.getContext())
                    .load(record.getMediaPath())
                    .thumbnail(0.1f)
                    .into(holder.imgMedia);

        }
        else{

            holder.imgMedia.setVisibility(View.GONE);

        }



        holder.imgMedia.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    MediaViewerActivity.class
            );

            intent.putExtra("path",record.getMediaPath());
            intent.putExtra("type",record.getMediaType());

            v.getContext().startActivity(intent);

        });

    }



    @Override
    public int getItemCount() {

        return recordList.size();

    }



    public void setRecords(List<Record> records){

        this.recordList = records;

        notifyDataSetChanged();
    }

}