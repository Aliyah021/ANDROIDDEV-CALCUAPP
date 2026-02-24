package com.example.calculator_mesa;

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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button add,sub,mul,div;
        EditText FNum,SNum;
        TextView result;

        add = findViewById(R.id.btnAdd);
        sub = findViewById(R.id.btnSub);
        mul = findViewById(R.id.btnMul);
        div = findViewById(R.id.btnDiv);

        FNum = findViewById(R.id.edtFNum);
        SNum = findViewById(R.id.edtSNum);

        result = findViewById(R.id.txtResult);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (FNum.getText().toString().isEmpty()) {

                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                    FNum.setText("0");

                } else if (SNum.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                    SNum.setText("0");

                } else {
                    Double total;
                    total = Double.parseDouble (String.valueOf(FNum.getText())) + Double.parseDouble(String.valueOf(SNum.getText()));
                    result.setText("Result: " + total.toString());
                }
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (FNum.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                    FNum.setText("0");
                } else if (SNum.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                    SNum.setText("0"); // Corrected: Set to "0" instead of "0.0"
                } else {
                    Double total;
                    total = Double.parseDouble (String.valueOf(FNum.getText())) - Double.parseDouble(String.valueOf(FNum.getText()));
                    result.setText("Result: " + total.toString());
                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (FNum.getText().toString().isEmpty()) {  //Corrected variable name
                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                    FNum.setText("0"); //Corrected variable name
                } else if (SNum.getText().toString().isEmpty()) { //Corrected variable name
                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                    SNum.setText("0"); //Corrected variable name
                } else {
                    Double total;
                    total = Double.parseDouble (String.valueOf(FNum.getText())) * Double.parseDouble(String.valueOf(FNum.getText()));
                    result.setText("Result: " + total.toString());
                }
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (FNum.getText().toString().isEmpty()) { //Corrected variable name
                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                    FNum.setText("0"); //Corrected variable name
                } else if (SNum.getText().toString().isEmpty()) { //Corrected variable name
                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                    SNum.setText("0"); //Corrected variable name
                } else {
                    double num2 = Double.parseDouble(SNum.getText().toString()); //Corrected variable name
                    if (num2 == 0) {
                        Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    } else {
                        Double total;
                        total = Double.parseDouble (String.valueOf(FNum.getText())) / Double.parseDouble(String.valueOf(SNum.getText()));
                        result.setText("Result: " + total.toString());
                    }
                }
            }
        });
    }
}
