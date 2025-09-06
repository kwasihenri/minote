package com.devren.minote;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder>{
    Context context;
    Activity activity;
    ArrayList<NoteModel> notesList;
    SharedPreferences sharedPreferences;
    String TAG="MyTag MyAdapter";
    String lock;
    static Runnable currentRunnable;

    public MyAdapter(Activity activity, ArrayList<NoteModel> notesList) {
        this.context = activity.getApplicationContext();
        this.notesList = notesList;
        this.activity=activity;
        sharedPreferences=context.getSharedPreferences("myprefs", Context.MODE_PRIVATE);
        lock=sharedPreferences.getString("lock", "unset");
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view=LayoutInflater.from(context).inflate(R.layout.single_note_item,viewGroup,false);
        MyViewHolder viewHolder=new MyViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        NoteModel currentNote=notesList.get(position);
        holder.titleTv.setText(currentNote.title);
        holder.bodyTv.setText(currentNote.body);
        holder.infoTv.setText(currentNote.info);

        if(currentNote.locked==0){
            holder.lockImg.setVisibility(View.INVISIBLE);
        }else{
            holder.lockImg.setVisibility(View.VISIBLE);
        }
        holder.itemParentLayout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                if(currentNote.locked==0){
                    int noteId=currentNote.id;
                    String sql="UPDATE notestable2" +
                            " SET isLocked=1 " +
                            " WHERE id="+noteId;
                    MainActivity.database.execSQL(sql);

                    holder.lockImg.setVisibility(View.VISIBLE);
                    currentNote.locked=1;
                    Toast.makeText(context, "One note locked", Toast.LENGTH_SHORT).show();
                }else{
                    currentRunnable=new Runnable() {
                        @Override
                        public void run() {
                            int noteId=currentNote.id;
                            String sql="UPDATE notestable2" +
                                    " SET isLocked=0 " +
                                    " WHERE id="+noteId;
                            MainActivity.database.execSQL(sql);
                            currentNote.locked=0;
                            holder.lockImg.setVisibility(View.INVISIBLE);
                            Toast.makeText(context, "One Note Unlocked", Toast.LENGTH_SHORT).show();
                        }
                    };
                }
                return true;
            }
        });
        holder.itemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(currentNote.locked==1){
                    currentRunnable=new Runnable() {
                        @Override
                        public void run() {
                            Intent intent=new Intent(context,NoteViewer.class);
                            intent.putExtra("service","view");
                            intent.putExtra("note",currentNote);
                            //MainActivity.showMyInterstitialAd(activity,intent); //disabled to avoid ad display to next activity
                            MainActivity.openNewIntent(activity,intent);
                        }
                    };
                }else{
                    Intent intent=new Intent(context,NoteViewer.class);
                    intent.putExtra("service","view");
                    intent.putExtra("note",currentNote);
                    //MainActivity.showMyInterstitialAd(activity,intent); //disabled to avoid ad display to next activity
                    MainActivity.openNewIntent(activity,intent);
                }
                 //replaced showMyInterstitialAd()
            }
        });
        holder.editImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(currentNote.locked==1){
                    currentRunnable=new Runnable() {
                        @Override
                        public void run() {
                            Intent intent=new Intent(context,NoteEditor.class);
                            intent.putExtra("service","oldnote");
                            intent.putExtra("note",currentNote);

                            //MainActivity.showMyInterstitialAd(activity,intent); //disabled to avoid ad display to next activity
                            MainActivity.openNewIntent(activity,intent);
                        }
                    };
                }else{
                    Intent intent=new Intent(context,NoteEditor.class);
                    intent.putExtra("service","oldnote");
                    intent.putExtra("note",currentNote);

                    //MainActivity.showMyInterstitialAd(activity,intent); //disabled to avoid ad display to next activity
                    MainActivity.openNewIntent(activity,intent);
                }
                //replaced showMyInterstitialAd()
            }
        });

    }

    @Override
    public int getItemCount() {
        return notesList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView editImg, lockImg;
        TextView titleTv, bodyTv, infoTv;
        RelativeLayout itemParentLayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            editImg = itemView.findViewById(R.id.edit_icon);
            titleTv = itemView.findViewById(R.id.note_title);
            bodyTv = itemView.findViewById(R.id.note_body);
            infoTv = itemView.findViewById(R.id.note_info);
            lockImg = itemView.findViewById(R.id.lock_img);
            itemParentLayout = itemView.findViewById(R.id.parentitem);
        }
    }


}

