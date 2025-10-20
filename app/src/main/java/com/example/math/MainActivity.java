package com.example.math;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private Button btn, btn2 , btn3,btn4;
    private TextView tvnum,tvnum2,tvnum3,tvnum4;
    private EditText et1;
    private int a,b,t,f,c;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvnum = findViewById(R.id.textView2);
        tvnum2 = findViewById(R.id.textView3);
        btn2 = findViewById(R.id.button3);
        btn3 = findViewById(R.id.button4);
        btn4 = findViewById(R.id.button5);
        tvnum3 = findViewById(R.id.textView4);
        tvnum4 = findViewById(R.id.textView6);
        et1 = findViewById(R.id.et8);
        btn = findViewById(R.id.button);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                a = rand.nextInt(11);
                b = rand.nextInt(11);
                tvnum3.setText(a+"");
                tvnum4.setText(b+"");


            }

        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                a = rand.nextInt(11);
                b = rand.nextInt(21);
                tvnum3.setText(a+"");
                tvnum4.setText(b+"");


            }

        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                a = rand.nextInt(101);
                b = rand.nextInt(101);
                tvnum3.setText(a+"");
                tvnum4.setText(b+"");


            }

        });






        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               if(et1.getText().toString().equals(a*b+"")){
                   Toast.makeText(MainActivity.this,  "true", Toast.LENGTH_SHORT).show();
                    t++;

               }
               else {
               f++;
                   Toast.makeText(MainActivity.this,  "false", Toast.LENGTH_SHORT).show();

               }
                    tvnum.setText(t+"");
                    tvnum2.setText(f+"");
                    et1.setText(" ");
            }

        });















    }
}
