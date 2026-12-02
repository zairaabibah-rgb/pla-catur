package com.pla.contoh;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class ContohActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contoh);
        TextView teks = findViewById(R.id.teksHalo);
        teks.setText("Halo, ini contoh kode Java");
    }
}
