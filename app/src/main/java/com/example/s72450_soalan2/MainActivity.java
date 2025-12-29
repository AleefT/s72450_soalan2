package com.example.s72450_soalan2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.nfc.Tag;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    private final String STATE_COUNTER = "counter_key";
    private int rotationCount = 0;
    private TextView rotationCounterLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rotationCounterLabel = findViewById(R.id.rotationCounterLabel);
        if(savedInstanceState != null){
            rotationCount = savedInstanceState.getInt(STATE_COUNTER)+1;
        }else {
            rotationCount = 0;
        }

        rotationCounterLabel.setText("Rotation Count:"+rotationCount);
    }
    }


