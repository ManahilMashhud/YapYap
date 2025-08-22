package com.example.yapyap;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Date;

import de.hdodenhof.circleimageview.CircleImageView;

public class ChatWin extends AppCompatActivity {

    String recieverimg, recieverUid, recieverName, SenderUID;
    CircleImageView profile;
    TextView RecieverNamee;
    CardView sendbtn;
    TextView textmsg;

    FirebaseAuth firebaseAuth;
    FirebaseDatabase database;

    public static String senderImg;
    public static String recieverIImg;

    String senderRoom, reciverRoom;

    RecyclerView mmessangesAdpter;
    ArrayList<msgModelclass> messagessArrayList;
    messagesAdpter messagesAdpter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat_win);

        // ✅ initialize Firebase
        firebaseAuth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        // ✅ initialize list BEFORE adapter
        messagessArrayList = new ArrayList<>();

        mmessangesAdpter = findViewById(R.id.msgadapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setStackFromEnd(true);
        mmessangesAdpter.setLayoutManager(linearLayoutManager);

        messagesAdpter = new messagesAdpter(ChatWin.this, messagessArrayList);
        mmessangesAdpter.setAdapter(messagesAdpter);

        // ✅ intent se data get
        recieverName = getIntent().getStringExtra("nameeee");
        recieverimg = getIntent().getStringExtra("recieverImg");
        recieverUid = getIntent().getStringExtra("uid");

        sendbtn = findViewById(R.id.sendbtnn);
        textmsg = findViewById(R.id.textmsg);
        profile = findViewById(R.id.profilerg0);
        RecieverNamee = findViewById(R.id.recievername);

        // ✅ image load
        if (recieverimg != null && !recieverimg.isEmpty()) {
            Picasso.get()
                    .load(recieverimg)
                    .placeholder(R.drawable.profile_pic)
                    .error(R.drawable.profile_pic)
                    .into(profile);
        } else {
            profile.setImageResource(R.drawable.profile_pic);
        }
        RecieverNamee.setText(recieverName);

        // ✅ sender/receiver rooms banaye
        SenderUID = firebaseAuth.getUid();
        senderRoom = SenderUID + recieverUid;
        reciverRoom = recieverUid + SenderUID;

        DatabaseReference reference = database.getReference().child("user").child(firebaseAuth.getUid());
        DatabaseReference chatrefrence = database.getReference().child("chats").child(senderRoom).child("messages");

        // ✅ listener for chat messages
        chatrefrence.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messagessArrayList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    msgModelclass messages = dataSnapshot.getValue(msgModelclass.class);
                    messagessArrayList.add(messages);
                }
                messagesAdpter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        // ✅ listener for profile images
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.child("profilepic").exists()) {
                    senderImg = snapshot.child("profilepic").getValue().toString();
                }
                recieverIImg = recieverimg;
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        // ✅ send button
        sendbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = textmsg.getText().toString();
                if (message.isEmpty()) {
                    Toast.makeText(ChatWin.this, "Enter the Message first", Toast.LENGTH_SHORT).show();
                    return;
                }
                textmsg.setText("");
                Date date = new Date();
                msgModelclass messagess = new msgModelclass(message, SenderUID, date.getTime());


                // ✅ correctly use senderRoom and reciverRoom (without quotes)
                database.getReference().child("chats").child(senderRoom).child("messages").push().setValue(messagess).addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        database.getReference().child("chats").child(reciverRoom).child("messages").push().setValue(messagess);
                    }
                });
            }
        });

        // ✅ insets for UI
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
