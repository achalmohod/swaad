package com.achal.internetofthings;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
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
import android.widget.Toast;

import java.util.Objects;

public class Registration_pageActivity extends AppCompatActivity {
    ImageView iv_registration_logo;
    CardView cv_registration_info;
    EditText et_username,et_password,et_registration_name,et_registration_Mobilenumber,et_Email_Id;
    CheckBox chk_registration_show_hide;
    Button btn_register;
    Animation fedein2;

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(Registration_pageActivity.this,LoginActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_page);
        setTitle("Registration Page");
        getSupportActionBar().hide();
//                     iv_registration_logo=findViewById(R.id.cv_registration_info);
//                  tv_title=findViewById(R.id.tv_login_card_title);
//                  fedein2= AnimationUtils.loadAnimation(.this,R.anim.fadein);
//                  iv_registration_logo.setAnimation(fedein2);
                  et_username=findViewById(R.id.et_username);
                  et_password=findViewById(R.id.et_password);
                  cv_registration_info=findViewById(R.id.cv_registration_info);
                  et_registration_name=findViewById(R.id.et_registration_name);
                  et_registration_Mobilenumber=findViewById(R.id.et_registration_Mobilenumber);
                  et_Email_Id=findViewById(R.id.et_Email_id);
                  chk_registration_show_hide=findViewById(R.id.chk_registration_show_hide);
                  btn_register=findViewById(R.id.btn_register);

                  chk_registration_show_hide.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                      @Override
                      public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                          if(isChecked)
                          {
                              et_password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                          }
                          else
                          {
                              et_password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                          }
                      }
                  });
                  btn_register.setOnClickListener(new View.OnClickListener() {
                      @Override
                      public void onClick(View v) {

                          if  (et_registration_name.getText().toString().isEmpty()) {
                              et_registration_name.setError("Enter registration name");
                          } else if (et_registration_Mobilenumber.getText().toString().isEmpty()) {
                              et_registration_Mobilenumber.setError("Enter Mobilenumber ");
                          } else if (et_Email_Id.getText().toString().isEmpty()) {
                              et_Email_Id.setError("Enter Email Id");
                          } else if (et_username.getText().toString().isEmpty()) {
                              et_username.setError("Enter username");
                          } else if (et_password.getText().toString().isEmpty()) {
                              et_password.setError("Enter password must be greater than 7 ");
                          }
                          else {
                              Toast.makeText(Registration_pageActivity.this, "Registred successfully", Toast.LENGTH_SHORT).show();
                              Intent intent = new Intent(Registration_pageActivity.this,LoginActivity.class);
                              startActivity(intent);
                          }
                      }
                  });












      }
}