package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    private EditText etName,etLastName;
    private TextView tvWelcome;
    private Button btn1;
    private ImageView img;
    private RadioButton radioBHappy,radioBSad;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName=findViewById(R.id.textName);
        etLastName=findViewById(R.id.textLastName);
        tvWelcome=findViewById(R.id.textView);
        radioBHappy = findViewById(R.id.radioHappy);
        radioBSad = findViewById(R.id.radioSad);
        img=findViewById(R.id.imageView);
        btn1=findViewById(R.id.button);
        btn1.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String newLabel=" Welcome";
                String name=etName.getText().toString();
                String lastName=etLastName.getText().toString();
                if(!(name.isEmpty()) && !(lastName.isEmpty())){
                    newLabel +=etName.getText().toString()+" ";
                    newLabel +=etLastName.getText().toString();
                    tvWelcome.setText(newLabel);
                }
                else {
                    Toast.makeText(MainActivity.this, "Please fill in fields", Toast.LENGTH_LONG).show();
                }
            }
        });

        radioBHappy.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img.setImageResource(R.drawable.hkh);
            }
        });

        radioBSad.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img.setImageResource(R.drawable.hks);
            }
        });















    }



}