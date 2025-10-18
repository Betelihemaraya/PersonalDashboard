package com.example.homedashboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
private CardView bankCard,ideasCard,addCard,linksCard,wifiCard;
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
        //defining Card
        bankCard =(CardView) findViewById(R.id.bank_card);
        ideasCard =(CardView) findViewById(R.id.ideas_card);
        addCard =(CardView) findViewById(R.id.add_card);
        linksCard =(CardView) findViewById(R.id.links_card);
        wifiCard =(CardView) findViewById(R.id.wifi_card);

        //add click listener to the class
        bankCard.setOnClickListener(this);
        ideasCard.setOnClickListener(this);
        addCard.setOnClickListener(this);
        linksCard.setOnClickListener(this);
        wifiCard.setOnClickListener(this);


    }

//    @Override
//    public void onClick(View view) {
//         Intent i;
//         switch (view.getId()) {
//        case R.id.bank_card : i = new Intent(this,Bank.class); startActivity(i);break;
//
//        case R.id.ideas_card : i = new Intent(this,Ideas.class);startActivity(i); break;
//        case R.id.add_card : i = new Intent(this,Wifi.class); startActivity(i);break;
//        case R.id.links_card : i = new Intent(this,Links.class);startActivity(i); break;
//        case R.id.wifi_card : i = new Intent(this,Links.class);startActivity(i); break;
//
//        default:break;
//         }
//   }
    @Override
    public void onClick(View view) {
        Intent intent; // Rename variable for clarity
        int id = view.getId(); // Get the view ID

        if (id == R.id.bank_card) {
            intent = new Intent(this, Bank.class);
            startActivity(intent);
        } else if (id == R.id.ideas_card) {
            intent = new Intent(this, Ideas.class);
            startActivity(intent);
        } else if (id == R.id.add_card) {
            intent = new Intent(this, Add.class);
            startActivity(intent);
        } else if (id == R.id.links_card) {
            intent = new Intent(this, Links.class);
            startActivity(intent);
        } else if (id == R.id.wifi_card) {
            intent = new Intent(this, Wifi.class);
            startActivity(intent);
        }
    }
}

