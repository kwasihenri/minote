package com.devren.minote;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;
import java.util.Random;

public class NoteViewer extends AppCompatActivity {
    NoteModel note;
    String TAG = "MyTag Noteviewer";
    Random random = new Random();
    TextToSpeech tts;
    String noteTitle,noteBody,noteInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_viewer);

        handleBackPressed();

        tts=new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if(status!=TextToSpeech.ERROR){
                    tts.setLanguage(Locale.getDefault());
                    findViewById(R.id.readnotfab).setEnabled(true);
                }else{
                    Toast.makeText(NoteViewer.this, "Couldn't start TTS Engine", Toast.LENGTH_SHORT).show();
                }
            }
        });


        note = (NoteModel) getIntent().getSerializableExtra("note");
        noteTitle = note.title;
        noteBody = note.body;
        noteInfo = note.info;

        TextView titleTv = findViewById(R.id.title_textview);
        TextView bodyTv = findViewById(R.id.body_textview);
        TextView infoTv = findViewById(R.id.info_textview);

        titleTv.setText(noteTitle);
        bodyTv.setText(noteBody);
        infoTv.setText(noteInfo);

        Toast.makeText(this, "Note Set To View Only", Toast.LENGTH_SHORT).show();

    }

    @Override
    protected void onDestroy() {
        if(tts!=null){
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }

    private void handleBackPressed() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent=new Intent(NoteViewer.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }




    public void readNOteOut(View view) {
        if(!tts.isSpeaking()){
            tts.setSpeechRate(0.9F);
            tts.speak(noteBody,TextToSpeech.QUEUE_FLUSH,null);
        }
    }
}