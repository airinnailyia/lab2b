package com.example.lab2b;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    String[] title = {
            "Github App",
            "Gmail App",
            "PlayStore App",
            "Yahoo",
            "Drive"
    };

    String[] subTitle = {
            "Download Github App",
            "Download Gmail App",
            "Download PlayStore App",
            "Download Google",
            "Download GoogleDrive"
    };

    Integer[] imageID = {
            R.drawable.github,
            R.drawable.gmail,
            R.drawable.play,
            R.drawable.google,
            R.drawable.drive
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // LISTVIEW

        listView = findViewById(R.id.listView_id);

        // ADAPTER

        MyListAdapter adapter =
                new MyListAdapter(
                        MainActivity.this,
                        title,
                        subTitle,
                        imageID
                );

        listView.setAdapter(adapter);

        // ITEM CLICK

        listView.setOnItemClickListener(

                new AdapterView.OnItemClickListener() {

                    @Override
                    public void onItemClick(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        Intent intent =
                                new Intent(
                                        MainActivity.this,
                                        NewActivity.class
                                );

                        intent.putExtra(
                                "title",
                                title[position]
                        );

                        intent.putExtra(
                                "subTitle",
                                subTitle[position]
                        );

                        intent.putExtra(
                                "image",
                                imageID[position]
                        );

                        startActivity(intent);
                    }
                });
    }
}