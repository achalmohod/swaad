package com.achal.internetofthings;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;

public class WelcomepageActivity extends AppCompatActivity {

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    String Username,password,username1;
    boolean abc;

    TabLayout tabLayout;
    ViewPager viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcomepage);
        setTitle("Welcome Page");

        preferences= PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewpager);

        Intent intent = getIntent();
        username1 = intent.getStringExtra("username");
        password = intent.getStringExtra("password");

        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        viewPagerAdapter.addFragment(new ChatsFragment(),"Chats");
        viewPagerAdapter.addFragment(new StatusFragment(),"Status");
        viewPagerAdapter.addFragment(new CallsFragment(),"Calls");
        viewPager.setAdapter(viewPagerAdapter);
        tabLayout.setupWithViewPager(viewPager);

        abc = preferences.getBoolean("isLogin",Boolean.parseBoolean(""));
        Toast.makeText(this,"Login is" + abc, Toast.LENGTH_SHORT).show();
        username1 = preferences.getString("username","");
        Toast.makeText(this,"My Username is" + username1,Toast.LENGTH_SHORT).show();

        SharedPreferences Prefs = getSharedPreferences("Pref",MODE_PRIVATE);
        boolean isFirstTime = Prefs.getBoolean("isFirstTime", true);

        if (isFirstTime)
        {
            welcome();
        }
        boolean abc = preferences.getBoolean("isLogin", Boolean.parseBoolean("isLogin"));
        String username = preferences.getString("username", "");
        Toast.makeText(this, "" + abc, Toast.LENGTH_SHORT).show();
        Toast.makeText(this, "My Username is : " + username, Toast.LENGTH_SHORT).show();
    }

    private void welcome() {
        AlertDialog.Builder ad = new AlertDialog.Builder(WelcomepageActivity.this);
        ad.setTitle("WOMENS SEFTY");
        ad.setMessage("Welcome to our application");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.cancel();
            }
        }).create().show();

        SharedPreferences sharedPreferences = getSharedPreferences("Pref", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isFirstTime",false).commit();
        }

        @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.home_menu,menu);
        return true;
    }


    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_home_my_location:
                Intent i =new Intent(WelcomepageActivity.this,MyLocatioActivity.class);
                startActivity(i);
                return true;
            case R.id.menu_home_profile:
                Intent intent=new Intent(WelcomepageActivity.this,ProfileActivity.class);
                intent.putExtra("username",username1);
                intent.putExtra("password",password);
                startActivity(intent);
                Toast.makeText(this, "My profile", Toast.LENGTH_SHORT).show();
                return true;

            case R.id.menu_home_setting:
                Toast.makeText(this, "setting", Toast.LENGTH_SHORT).show();
                return true;

            case R.id.menu_home_contacts:
                Toast.makeText(this, "contacts", Toast.LENGTH_SHORT).show();
                Intent i1= new Intent (WelcomepageActivity.this, contactsActivity.class);
                startActivity(i1);
                return true;

            case R.id.meny_home_Abouts:
                Toast.makeText(this, "About Us", Toast.LENGTH_SHORT).show();
                return true;



            case R.id.menu_home_bluetooth:
                Intent intent3 = new Intent(WelcomepageActivity.this,BluetoothActivity.class);
                startActivity(intent3);
                return true;

            case R.id.menu_home_logout:
                AlertDialog.Builder ad = new AlertDialog.Builder(WelcomepageActivity.this);
                ad.setTitle("Logout");
                ad.setMessage("Do You Want to Logout");
                ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {dialog.cancel();
                    }

                });
                ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent1=new Intent(WelcomepageActivity.this,LoginActivity.class);
                        editor.putBoolean("isLogin",false).commit();
                        startActivity(intent1);
                        finish();
                    }
                }).create().show();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}