package com.achal.internetofthings;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;

public class
SplashscreenActivity extends AppCompatActivity {
    TextView tv_title,tv_subtitle;
    Animation fadein1;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splashscreen);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(new OnCompleteListener<String>() {
                    @Override
                    public void onComplete(@NonNull Task<String> task) {
                        if (!task.isSuccessful()) {
                            Log.w("MyTaskStatus","Fetching FCM registration token failed", task.getException());
                            return;
                        }

                        // Get new FCM registration token
                        String token = task.getResult();
                        editor.putString("token",token).commit();

                        // Log and toast
                        Log.d("MyTaskStatus", token);
                        Toast.makeText(SplashscreenActivity.this,token, Toast.LENGTH_SHORT).show();
                    }
                });

        setTitle("Login page");
        getSupportActionBar().hide();
        tv_title =  findViewById(R.id.tv_title);
        tv_subtitle= findViewById(R.id.tv_subtitle);


        fadein1 = (Animation) AnimationUtils.loadAnimation(SplashscreenActivity.this,R.anim.fadein);
        tv_title.setAnimation((Animation) fadein1);
        tv_subtitle.setAnimation((Animation) fadein1);

        Handler handler = new Handler();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashscreenActivity.this,LoginActivity.class);
                startActivity(intent);
                finish();
            }
        },5000);
    }

}
