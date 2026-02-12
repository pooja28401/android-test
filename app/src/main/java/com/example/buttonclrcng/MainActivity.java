package com.example.buttonclrcng;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import static android.graphics.Color.RED;
import static android.graphics.Color.WHITE;
public class MainActivity extends AppCompatActivity {

    Button b1,b2;
    RelativeLayout relay;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1=(Button)findViewById(R.id.button);
        b2=(Button)findViewById(R.id.button2);

        relay=(RelativeLayout)findViewById(R.id.relativelayout);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                relay.setBackgroundColor(RED);
            }
        });


        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                relay.setBackgroundColor(WHITE);
            }
        });
    }
}


