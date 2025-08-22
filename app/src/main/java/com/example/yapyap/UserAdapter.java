package com.example.yapyap;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.viewholder> {
    MainActivity mainActivity;
    ArrayList<users> usersArrayList;

    public UserAdapter(MainActivity mainActivity, ArrayList<users> usersArrayList) {
        this.mainActivity=mainActivity;
        this.usersArrayList=usersArrayList;
    }

    @NonNull
    @Override
    public UserAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mainActivity).inflate(R.layout.user_item,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.viewholder holder, int position) {
        // user for get the data
        users users = usersArrayList.get(position);
        holder.username.setText(users.getUserName());
        holder.userstatus.setText(users.getStatus());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mainActivity, ChatWin.class);
                intent.putExtra("nameeee", users.getUserName());
                intent.putExtra("recieverImg", users.getProfilepic());
                intent.putExtra("uid", users.getUserId());
                mainActivity.startActivity(intent);


            }
        });

        if (users.getProfilepic() != null && !users.getProfilepic().isEmpty()) {
            Picasso.get().load(users.getProfilepic()).into(holder.userimg);
        } else {
            holder.userimg.setImageResource(R.drawable.profile_pic); // default image use hogi
        }
    }  // ✅ yehi last bracket onBindViewHolder ke liye hai (iske baad aur kuch mat likho)



    @Override
    public int getItemCount() {
        return usersArrayList.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        CircleImageView userimg;
        TextView username;
        TextView userstatus;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            userimg = itemView.findViewById(R.id.userimg);
            username = itemView.findViewById(R.id.username);
            userstatus = itemView.findViewById(R.id.userstatus);

        }
    }
}
