package com.example.fitnessapp_2023.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.fitnessapp_2023.R;
import com.example.fitnessapp_2023.interfaces.CategoryInterface;
import com.example.fitnessapp_2023.models.Category;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final CategoryInterface categoryInterface;
    Context context;
    static ArrayList<Category> list;

    public CategoryAdapter(Context context, ArrayList<Category> list, CategoryInterface categoryInterface) {
        this.context = context;
        this.list = list;
        this.categoryInterface = categoryInterface;
    }

    @NonNull
    @Override
    public CategoryAdapter.CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.category_list_item, parent, false);
        return new CategoryAdapter.CategoryViewHolder(v, categoryInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryAdapter.CategoryViewHolder holder, int position) {
        Category category = list.get(position);
        holder.categoryName.setText(category.getCategoryName());

        Glide.with(holder.imageURL.getContext())
                .load(category.getImageURL())
                .placeholder(R.drawable.baseline_content_paste_24)
                .error(R.drawable.baseline_horizontal_rule_24)
                .into(holder.imageURL);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class CategoryViewHolder extends RecyclerView.ViewHolder{

        TextView categoryName;
        ImageView imageURL;

        public CategoryViewHolder(@NonNull View itemView,CategoryInterface categoryInterface) {
            super(itemView);

            categoryName = itemView.findViewById(R.id.tv_categoryListItem_name);
            imageURL = itemView.findViewById(R.id.iv_categoryItem_image);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(categoryInterface != null){
                        int pos = getAdapterPosition();

                        if (pos != RecyclerView.NO_POSITION){
                            categoryInterface.categoryOnItemClick(pos);
                        }
                    }
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    if(categoryInterface != null){
                        int pos = getAdapterPosition();
                        String categoryItem = list.get(pos).getCategoryID();

                        DatabaseReference itemRef = FirebaseDatabase.getInstance().getReference().child("categories").child(categoryItem);
                        itemRef.removeValue();

                        if (pos != RecyclerView.NO_POSITION){
                            categoryInterface.categoryOnItemLongClick(pos);
                        }
                    }
                    return true;
                }
            });
        }


    }

}
