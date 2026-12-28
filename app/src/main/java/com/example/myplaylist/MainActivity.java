package com.example.myplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Song> songs = new ArrayList<>();
    ListView lvSongs;
    int listLength = 0;
    int durSeconds = 0;
    String durSecText;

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


        Song test = new Song("Imagine", "John Lennon", "Pop", 183);
        Toast.makeText(this, test.getTitle() + " " + test.getDurationText(), Toast.LENGTH_LONG).show();

        TextView tvSummary = findViewById(R.id.tvSummary);
        lvSongs = findViewById(R.id.lvSongs);
        loadSongs();
        tvSummary.setText("num of songs: " + listLength + "  total length: " + durSecText);


        SongAdapter adapter = new SongAdapter(this, songs);
        lvSongs.setAdapter(adapter);

        lvSongs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Song song = songs.get(position);
                Intent intent = new Intent(MainActivity.this, SongActivity.class);
                intent.putExtra("title", song.getTitle());
                intent.putExtra("artist", song.getArtist());
                intent.putExtra("genre", song.getGenre());
                intent.putExtra("duration", song.getDurationText());
                startActivity(intent);
            }
        });
    }

    void loadSongs() {
        songs.add(new Song("Bohemian Rhapsody", "Queen", "Rock", 355));
        songs.add(new Song("Imagine", "John Lennon", "Pop", 183));
        songs.add(new Song("Billie Jean", "Michael Jackson", "Pop", 294));
        songs.add(new Song("Hotel California", "Eagles", "Rock", 390));
        songs.add(new Song("Shape of You", "Ed Sheeran", "Pop", 233));
        songs.add(new Song("Blinding Lights", "The Weeknd", "Pop", 200));
        songs.add(new Song("Smells Like Teen Spirit", "Nirvana", "Rock", 301));
        songs.add(new Song("Stairway to Heaven", "Led Zeppelin", "Rock", 482));
        songs.add(new Song("Sweet Child O' Mine", "Guns N' Roses", "Rock", 356));
        songs.add(new Song("Rolling in the Deep", "Adele", "Pop", 228));
        songs.add(new Song("Uptown Funk", "Mark Ronson ft. Bruno Mars", "Funk", 270));
        songs.add(new Song("Stayin' Alive", "Bee Gees", "Disco", 285));
        songs.add(new Song("Wonderwall", "Oasis", "Rock", 258));
        songs.add(new Song("Lose Yourself", "Eminem", "Hip-Hop", 326));
        songs.add(new Song("Take On Me", "a-ha", "Pop", 227));

        for(Song song : songs){

            listLength++;
            durSeconds += song.getSeconds();
        }

        int min = durSeconds / 60;
        int sec = durSeconds % 60;
        if (sec < 10) {
            durSecText = min + ":0" + sec;
            return;
        }
        durSecText = min + ":" + sec;

        }

    }
