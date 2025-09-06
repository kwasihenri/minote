package com.devren.minote;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.DateFormat;
import java.util.Random;

public class NoteEditor extends AppCompatActivity {
    EditText titleEditText, bodyEditText;
    String activityService;
    NoteModel note;
    Integer noteId;
    SQLiteDatabase database;

    String TAG = "MyTag NoteEditor.java";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_editor);
        database = openOrCreateDatabase("notesbase.db", MODE_PRIVATE, null);
        titleEditText = findViewById(R.id.title_edittext);
        bodyEditText = findViewById(R.id.body_edittext);


        //loadMyInterstitialAd();
        //loadRewardedAd();   rewarded ad load is disabled due to excessive ads in my app
        handleBackPressed();

        activityService = getIntent().getExtras().getString("service");
        if (activityService.equals("newnote")) {
            findViewById(R.id.delete_img).setVisibility(View.INVISIBLE);
            //findViewById(R.id.moveback_img).setVisibility(View.INVISIBLE);
        } else if (activityService.equals("oldnote")) {
            note = (NoteModel) getIntent().getSerializableExtra("note");
            String noteTitle = note.title;
            String noteBody = note.body;
            //String noteInfo=note.info;
            noteId = note.id;
            titleEditText.setText(noteTitle);
            bodyEditText.setText(noteBody);
        } else {
            Toast.makeText(this, "unknown service:" + activityService, Toast.LENGTH_SHORT).show();
        }
    }


    public void saveNewNote(View view) {
        String freetitle = titleEditText.getText().toString();
        String freebody = bodyEditText.getText().toString();
        //replace ' with ~ TODO take care when displaying notes
        String title = freetitle.replace("'", "~");
        String body = freebody.replace("'", "~");
        String info = DateFormat.getDateTimeInstance().format(System.currentTimeMillis());
        try {
            if (title.length() != 0 && body.length() != 0) {
                if (activityService.equals("oldnote")) {
                    database.execSQL("UPDATE notestable2 SET title='" + title + "',body='" + body + "' WHERE id=" + noteId);
                    Toast.makeText(this, "note updated", Toast.LENGTH_SHORT).show();
                    findViewById(R.id.body_edittext).clearFocus();
                } else if (activityService.equals("newnote")) {
                    database.execSQL("INSERT INTO notestable2(title,body,info) VALUES('" + title + "','" + body + "','" + info + "')");
                    Toast.makeText(this, "note saved", Toast.LENGTH_SHORT).show();
                    moveBack(view);
                }
            } else {
                Toast.makeText(this, "Note seem Empty", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "unable to add note:" + e, Toast.LENGTH_SHORT).show();
        }
    }

    public void moveBack(View view) {
        //Todo move back logic
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }


    public void deleteNote(View view) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("CONFIRM DELETE");
            builder.setMessage("Are you sure you want to delete this note?");
            builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // Perform delete action here
                    database.execSQL("DELETE FROM notestable2 WHERE id=" + noteId);
                    Toast.makeText(NoteEditor.this, "note deleted", Toast.LENGTH_SHORT).show();
                    moveBack(view);
                }
            });
            builder.setNegativeButton("No", null); // Do nothing on "No" button click
            AlertDialog dialog = builder.create();
            dialog.setCancelable(true);
            dialog.show();


        } catch (Exception e) {
            Toast.makeText(this, "unable to delete:" + e, Toast.LENGTH_SHORT).show();
        }
    }


    private void handleBackPressed() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                saveNewNote(titleEditText);

                finish();
            }

        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

}