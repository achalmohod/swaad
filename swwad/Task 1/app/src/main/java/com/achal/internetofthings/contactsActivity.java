package com.achal.internetofthings;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class contactsActivity extends AppCompatActivity {

    TextView tv_title;
    EditText et_mobile_no,et_message;
    String mobileno,message;
    Button btn_send_message;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);
        tv_title = findViewById(R.id.tv_title_id);
        et_mobile_no = findViewById(R.id.et_contacts_Us_mobile_no);
        et_message = findViewById(R.id.et_contact_Us_message)      ;
        btn_send_message = findViewById(R.id.btn_contact_Us_send);

        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.SEND_SMS},1);


        btn_send_message.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mobileno = et_mobile_no.getText().toString();
                message = et_message.getText().toString();

                Intent intent = new Intent(contactsActivity.this, contactsActivity.class);
                PendingIntent pi = PendingIntent.getActivities(getApplicationContext(),0,new Intent[]{intent},0);
                //get the SmsManager class object and call the sendTextMessage method to send message
                
                SmsManager Sms = SmsManager.getDefault();
                Sms.sendTextMessage(mobileno,null,message,pi,null);
                Toast.makeText(contactsActivity.this, "Message Successfully Send", Toast.LENGTH_SHORT).show();
                
            }}

        );









    }
}