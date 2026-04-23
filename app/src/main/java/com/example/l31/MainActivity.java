package com.example.l31;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNewEvent;
    private Button buttonAdd;
    private RecyclerView recyclerViewEvents;

    private ArrayList<String> eventsList;
    private EventAdapter eventAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNewEvent = findViewById(R.id.editTextNewEvent);
        buttonAdd = findViewById(R.id.buttonAdd);
        recyclerViewEvents = findViewById(R.id.recyclerViewEvents);

        eventsList = new ArrayList<>();
        eventsList.add("Spotkanie organizacyjne");
        eventsList.add("Warsztaty Android");
        eventsList.add("Konferencja technologiczna");

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerViewEvents.setLayoutManager(layoutManager);

        eventAdapter = new EventAdapter(eventsList);
        recyclerViewEvents.setAdapter(eventAdapter);

        DividerItemDecoration dividerItemDecoration =
                new DividerItemDecoration(recyclerViewEvents.getContext(),
                        layoutManager.getOrientation());

        dividerItemDecoration.setDrawable(
                ContextCompat.getDrawable(this, R.drawable.divider)
        );

        recyclerViewEvents.addItemDecoration(dividerItemDecoration);

        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String newEvent = editTextNewEvent.getText().toString();

                eventsList.add(0, newEvent);

                eventAdapter.notifyItemInserted(0);

                recyclerViewEvents.scrollToPosition(0);

                editTextNewEvent.setText("");
            }
        });
    }
}
