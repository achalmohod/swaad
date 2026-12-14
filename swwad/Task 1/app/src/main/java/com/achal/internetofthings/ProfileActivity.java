package com.achal.internetofthings;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.TextView;

public class ProfileActivity extends AppCompatActivity {

    String username,password;
    TextView tv_username,tv_password,tv_token1;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    String token1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();
        token1 = preferences.getString("token","");
        tv_token1 = findViewById(R.id.tv_my_profile_token1);
        tv_token1.setText(token1);

        setTitle("My Profile");

        Intent intent = getIntent();
        username = intent.getStringExtra("username");
        password = intent.getStringExtra("password");

        tv_username = findViewById(R.id.tv_username);
        tv_password = findViewById(R.id.tv_password);
        tv_username.setText(username);
        tv_password.setText(password);
    }
}
