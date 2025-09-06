package com.devren.minote;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<NoteModel> notesList;
    TextView noNoteTv;
    static SQLiteDatabase database;
    Cursor oldCursor;
    Cursor newCursor;
    MyAdapter myAdapter;
    static String TAG = "MyTag MainActivity";
    static Random random = new Random();
    static SharedPreferences sharedPreferences;
    static String lock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        sharedPreferences=getSharedPreferences("myprefs", MODE_PRIVATE);
        lock=sharedPreferences.getString("lock", "unset");
        handleBackPressed();


        recyclerView = findViewById(R.id.notes_recyclerview);
        noNoteTv = findViewById(R.id.nonotetext);
        notesList = new ArrayList<>();
        database = openOrCreateDatabase("notesbase.db", MODE_PRIVATE, null);
        oldCursor=null;
        try{
            oldCursor=database.query("notestable",null,null,null,null,null,null,"1");

        }catch (Exception e){
            Log.d(TAG, "onCreate: e is"+e);
        }
        if(oldCursor!=null){
            if(oldCursor.getCount()>0){
                Log.d(TAG, "onCreate: old table exists");
                database.execSQL("CREATE TABLE IF NOT EXISTS notestable2(id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, body TEXT, info TEXT, isLocked BOOLEAN DEFAULT 0)");
                database.execSQL("INSERT INTO notestable2 SELECT *, 0 FROM notestable");
                database.execSQL("DROP TABLE notestable");
            }
            oldCursor.close();
        }else{
            Log.d(TAG, "onCreate: No old Table exist");
            try{
                database.execSQL("CREATE TABLE IF NOT EXISTS notestable2(id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, body TEXT, info TEXT, isLocked BOOLEAN DEFAULT 0)");

            }catch (Exception e){
                Log.d(TAG, "onCreate: e is "+e);
            }
        }



        newCursor = database.query("notestable2", null, null, null, null, null, "id DESC");
        while (newCursor.moveToNext()) {
            String noteTitle = newCursor.getString(newCursor.getColumnIndexOrThrow("title")).replace("~", "'");
            String noteBody = newCursor.getString(newCursor.getColumnIndexOrThrow("body")).replace("~", "'");
            int noteLocked = newCursor.getInt(newCursor.getColumnIndexOrThrow("isLocked"));
            String noteInfo = newCursor.getString(newCursor.getColumnIndexOrThrow("info"));
            int noteId = newCursor.getInt(newCursor.getColumnIndexOrThrow("id"));
            NoteModel noteModel = new NoteModel(noteTitle, noteBody, noteInfo, noteId, noteLocked);
            notesList.add(noteModel);
        }

        if (notesList.size() == 0) {
            noNoteTv.setVisibility(View.VISIBLE);
        } else {
            noNoteTv.setVisibility(View.GONE);
        }
        noNoteTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO logic to open note editor
                openAddNewNote(view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);
        myAdapter = new MyAdapter(this, notesList);
        recyclerView.setAdapter(myAdapter);


    }




    public static void openNewIntent(Activity activity, Intent intent) {
        Runnable openRunnable = new Runnable() {
            @Override
            public void run() {
                activity.startActivity(intent);
            }
        };
        openRunnable.run();
    }


    private void handleBackPressed() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("ABOUT TO CLOSE APP");
                builder.setMessage("Are you sure you want to Exit " + getString(R.string.app_name) + "?");
                builder.setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        finish();

                    }
                });
                builder.setNegativeButton("No", null); // Do nothing on "No" button click
                AlertDialog dialog = builder.create();
                dialog.setCancelable(true);
                dialog.show();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadNotes();
        Log.d(TAG, "onResume: o");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        clearCache(this);
    }


    public void openAddNewNote(View view) {
        Intent intent = new Intent(MainActivity.this, NoteEditor.class);
        intent.putExtra("service", "newnote");
        startActivity(intent);
    }

    public void reloadNotes() {
        notesList.clear();
        newCursor = database.query("notestable2", null, null, null, null, null, "id DESC");
        while (newCursor.moveToNext()) {
            String noteTitle = newCursor.getString(newCursor.getColumnIndexOrThrow("title")).replace("~", "'");
            String noteBody = newCursor.getString(newCursor.getColumnIndexOrThrow("body")).replace("~", "'");
            int noteLocked = newCursor.getInt(newCursor.getColumnIndexOrThrow("isLocked"));
            String noteInfo = newCursor.getString(newCursor.getColumnIndexOrThrow("info"));
            int noteId = newCursor.getInt(newCursor.getColumnIndexOrThrow("id"));
            NoteModel noteModel = new NoteModel(noteTitle, noteBody, noteInfo, noteId, noteLocked);
            notesList.add(noteModel);
        }
        if (notesList.size() == 0) {
            noNoteTv.setVisibility(View.VISIBLE);
        } else {
            noNoteTv.setVisibility(View.GONE);
        }

        myAdapter.notifyDataSetChanged();

    }


    // Function to clear the app's cache
    public static void clearCache(Context context) {
        try {
            File cacheDir = context.getCacheDir();
            if (cacheDir != null && cacheDir.isDirectory()) {
                Log.d(TAG, "clearCache: cachedir contains files");
                deleteContents(cacheDir);
            }
        } catch (Exception e) {
            Log.d(TAG, "clearCache: " + e.getMessage());
        }
    }


    // Function to delete the contents of a directory
    private static void deleteContents(File directory) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteContents(file);
                    Log.d(TAG, "deleteContents: a file is deleted");
                }
                file.delete();
            }
        }
    }

    /*

    */

}