package com.canonnew.ui.joblist.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.canonnew.Map.ImageViewActivity;
import com.canonnew.R;
import com.canonnew.helper.ImageMV;
import com.canonnew.model.ImageModel;

import java.util.ArrayList;
import java.util.List;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.MyViewHolder> {
    private ArrayList<String> arrayList;
    Context applicationContext;
    public int i;
    int selectedPosition = -1;
    List<ImageModel> imageModels;
    List<ImageMV> imageModels1;
    public SparseBooleanArray itemStateArray = new SparseBooleanArray();
    private int flag = 0;
    View.OnClickListener listener;

    public ImageAdapter(Context applicationContext, List<ImageModel> imageModels, List<ImageMV> imageModels1, int flag, View.OnClickListener listener) {
        this.applicationContext = applicationContext;
        //this.arrayList = arrayList;
        this.imageModels1 = imageModels1;
        this.imageModels = imageModels;
        this.flag = flag;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_row_list, parent, false);
        final ImageAdapter.MyViewHolder myHolder = new ImageAdapter.MyViewHolder(itemView);
        return myHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {
        if (flag==1) {
            Glide.with(applicationContext).load(imageModels.get(position).getUri()).into(holder.imageView);
            // Glide.with(applicationContext).load(arrayList.get(position)).into(holder.imageView);

            holder.checkBox.setOnCheckedChangeListener(null);
            holder.bind(position);
            holder.checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int adapterPosition = holder.getAdapterPosition();
                    if (!itemStateArray.get(adapterPosition, false)) {
                        holder.checkBox.setChecked(true);
                        imageModels.get(position).setChecked(true);
                        itemStateArray.put(adapterPosition, true);
                        // getSelectedData();
                    } else {
                        holder.checkBox.setChecked(false);
                        imageModels.get(position).setChecked(false);
                        itemStateArray.put(adapterPosition, false);
                        //  getSelectedData();
                    }
                }
            });
        }
        if (flag == 2){
            Glide.with(applicationContext).load(imageModels1.get(position).getHi()).into(holder.imageView);
            holder.checkBox.setVisibility(View.GONE);
            holder.cancel.setVisibility(View.VISIBLE);
            holder.imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i=new Intent(applicationContext, ImageViewActivity.class);
                    i.putExtra("Image", imageModels1.get(position).getHi());
                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK );

                    applicationContext.startActivity(i);
                }
            });

            holder.cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    // onImageClickListener.onImageClick(dataListList.get(position).getTitle().toString(),dataListList.get(position).getCodePos());
                    imageModels1.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position,imageModels1.size());

                }
            });
        }


    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        if (flag==1){
            return imageModels.size();
        }
        else  {
            return imageModels1.size();

        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView imageView,cancel;
        public CheckBox checkBox;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = (ImageView) itemView.findViewById(R.id.image_id);
            cancel = (ImageView) itemView.findViewById(R.id.cancel);
            checkBox = (CheckBox) itemView.findViewById(R.id.chk);
        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {
            }
        }

        public void bind(int position) {
            if (!itemStateArray.get(position, false)) {
                checkBox.setChecked(false);
            } else {
                checkBox.setChecked(true);
            }
        }

    }

    public void  getSelectedData() {

        for (int i = 0; i < imageModels.size(); i++) {
            if (imageModels.get(i).isChecked()) {

            }

        }
    }

}
