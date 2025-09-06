package com.devren.minote;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.widget.ImageView;

import java.util.Random;

public class MySplashActivity extends AppCompatActivity {
    ImageView splashImage;
    //int imageOpacity;
    String TAG="MyTag MySplashActivity";
    Handler handler;
    Runnable runnable;
    Random random=new Random();

    int millisPerLoop=250;
    int initRX=45;
    int finalRX=0;
    int initRY = 60;
    int finalRY = 0;
    int waitTime=0;
    int showTime=0;  //(1000/millisPerLoop)*3;
    boolean stopSplash=false;
    int reductionUnit=10;
    //TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_splash);
        splashImage=findViewById(R.id.splashimg);
        //String myText="hello read this text";
        //tts=new TextToSpeech(this, new TextToSpeech.OnInitListener() {
        //    @Override
        //    public void onInit(int status) {
        //        Log.d(TAG, "onInit: tts status code is "+status);
        //    }-
        //});
        //tts.speak(myText,TextToSpeech.QUEUE_FLUSH,null,"id");




        handler=new Handler();
        runnable=new Runnable() {
            @Override
            public void run() {
                if(initRX>finalRX){
                    initRX-=reductionUnit;

                }
                if(initRY>finalRY){
                    initRY-=reductionUnit;

                }else{
                    //if(waitTime<=showTime){
                    //    waitTime+=1;
                    //}else{
                    //    stopSplash=true;
                    //}
                    stopSplash=true;
                }
                splashImage.setRotationX(initRX);
                splashImage.setRotationY(initRY);
                //Log.d(TAG, "RX="+initRX+" RY="+initRY+" WT="+waitTime+" ST="+showTime);

                if(!stopSplash){
                    handler.postDelayed(this,millisPerLoop);
                }else{
                    Intent intent=new Intent(MySplashActivity.this,MainActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.slidein, R.anim.slideout);
                    finish();
                }
                //Log.d(TAG, "run: scale"+splashImage.getScaleX());
            }
        };
        handler.post(runnable);







    }
    public void handleBackPressed(){
        OnBackPressedCallback callback=new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                stopSplash=true;
            }
        };
        getOnBackPressedDispatcher().addCallback(callback);

    }

}