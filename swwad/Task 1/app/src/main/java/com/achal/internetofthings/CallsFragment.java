package com.achal.internetofthings;

import android.os.Build;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Toast;

import java.util.Locale;


public class CallsFragment extends Fragment {
     EditText et_enter_text;
     SeekBar sb_pitch,sb_speed;
     Button btn_speak;
     TextToSpeech textToSpeech;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_calls, container, false);

        et_enter_text = view.findViewById(R.id.et_enter_text);
        sb_pitch = view.findViewById(R.id.sb_pitch);
        sb_speed = view.findViewById(R.id.sb_speed);
        btn_speak = view.findViewById(R.id.btn_speak);

        btn_speak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {speak();}
        });
        textToSpeech = new TextToSpeech(getActivity(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS){
                    int result = textToSpeech.setLanguage(Locale.US);

                    if (result == TextToSpeech.LANG_NOT_SUPPORTED || result == TextToSpeech.LANG_MISSING_DATA)

                    {
                        Toast.makeText(getActivity(), "This Language is not Supportive", Toast.LENGTH_SHORT).show();
                    }
                    else
                    {
                        speak();
                    }
                }
                else
                {
                    Toast.makeText(getActivity(), "Failed to Understand/Initilaize", Toast.LENGTH_SHORT).show();
                }

            }
        });

        return view;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (textToSpeech!=null)
        {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
    }
    private void speak() {
        String text = et_enter_text.getText().toString();

        float pitch = (float) sb_pitch.getProgress()/50;
        if (pitch <= 0.1) pitch = 0.1f;

        float speed = (float) sb_speed.getProgress()/50;
        if (speed <= 0.1) speed = 0.1f;

        textToSpeech.setPitch(pitch);
        textToSpeech.setSpeechRate(speed);

        if (text.equals(""))
        {
            Toast.makeText(getActivity(), "Please Enter Some text to Speak", Toast.LENGTH_SHORT).show();
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
        {
            textToSpeech.speak(text,TextToSpeech.QUEUE_FLUSH,null,null);
        }
        else
        {
            textToSpeech.speak(text,TextToSpeech.QUEUE_FLUSH,null);
        }
    }
}


