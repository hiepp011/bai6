package com.example.bai6;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etNote;
    private Button btnSave;
    private ListView lvNotes;
    private DatabaseHandler db;
    private ArrayAdapter<String> adapter;
    private List<String> noteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNote = findViewById(R.id.etNote);
        btnSave = findViewById(R.id.btnSave);
        lvNotes = findViewById(R.id.lvNotes);

        db = new DatabaseHandler(this);
        refreshNotes();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String noteContent = etNote.getText().toString().trim();
                if (!noteContent.isEmpty()) {
                    db.addNote(noteContent);
                    etNote.setText("");
                    refreshNotes();
                    Toast.makeText(MainActivity.this, "Đã lưu ghi chú", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập nội dung", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Xóa ghi chú khi nhấn giữ
        lvNotes.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                String noteToDelete = noteList.get(position);
                db.deleteNote(noteToDelete);
                refreshNotes();
                Toast.makeText(MainActivity.this, "Đã xóa ghi chú", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    private void refreshNotes() {
        noteList = db.getAllNotes();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteList);
        lvNotes.setAdapter(adapter);
    }
}
