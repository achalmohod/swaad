package com.achal.internetofthings;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {
    ImageView iv_login;
    TextView tv_title,tv_title_id,tv_term_and_condition;
    EditText et_email,et_pass;
    CheckBox cb_pass_showhide;
    Button btn_login;
    Animation fadein2;

    boolean doubletap= false;
    SharedPreferences Preference;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setTitle("Login Page");
        Objects.requireNonNull(getSupportActionBar()).hide();

        Preference = PreferenceManager.getDefaultSharedPreferences(this);
        editor = Preference.edit();
        if (Preference.getBoolean("isLogin",false)) {
            Intent intent = new Intent(LoginActivity.this,WelcomepageActivity.class);
            startActivity(intent);
            finish();
        }

        iv_login= findViewById(R.id.iv_Logo);
        fadein2 =(Animation) AnimationUtils.loadAnimation(LoginActivity.this,R.anim.fadein);
        iv_login.setAnimation((Animation) fadein2);
        tv_title=findViewById(R.id.tv_title);
        tv_term_and_condition=findViewById(R.id.tv_term_and_condition);
        et_email=findViewById(R.id.et_email);
        et_pass=findViewById(R.id.et_pass);
        cb_pass_showhide=findViewById(R.id.cb_pass_showhide);
        btn_login=findViewById(R.id.btn_login);
        tv_title_id=findViewById(R.id.tv_title_id);

        cb_pass_showhide.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    et_pass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                else
                {
                    et_pass.setTransformationMethod(PasswordTransformationMethod.getInstance());

                }
            }


        });
        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (et_email.getText().toString().isEmpty()) {
                    et_email.setError("please Enter Your Username");
                } else if(et_pass.getText().toString().isEmpty()) {
                    et_pass.setError("Please enter Your Password");
                } else if(et_email.getText().toString().length()< 8) {
                    et_email.setError("Username Must Be grater than 8");
                } else if (et_pass.getText().toString().length()< 8) {
                    et_pass.setError("Password must be grater than 8");
                } else if(!et_email.getText().toString().contains("@") && !et_email.getText().toString().contains(".com")) {
                    et_email.setError("Incorrect Username");
                }



                else
                {

                    Intent intent = new Intent(LoginActivity.this,WelcomepageActivity.class);
                    editor.putBoolean("isLogin",true).commit();
                    editor.putString("username",et_email.getText().toString()).commit();
                    intent.putExtra("username",et_email.getText().toString());
                    intent.putExtra("password",et_pass.getText().toString());
                    startActivity(intent);
                    finish();
                }
            }

        });


    }

    @Override
    public void onBackPressed() {
        if (doubletap){
        super.onBackPressed();
    } else {
          Toast.makeText(this,"Press Again To Exit App",Toast.LENGTH_SHORT).show();
          doubletap=true;
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() { doubletap = false; }
               } , 2000);
            }
        }

    public void tv_new_id(View view) {
        Intent intent=  new Intent(LoginActivity.this,Registration_pageActivity.class);
        startActivity(intent);
        finish();
    }

    public void btn_login(View view) {
        Intent intent = new Intent(LoginActivity.this,WelcomepageActivity.class);
        startActivity(intent);
    }

    public void tv_title_id2(View view) {
        Intent i1 = new Intent(Intent.ACTION_VIEW);
        i1.setData(Uri.parse("https://policies.google.com/terms?hl=en-US"));
        startActivity(i1);
    }
}