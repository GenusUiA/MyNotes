package com.example.mynotes.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mynotes.R;
import com.example.mynotes.database.DBHelper;

public class FragmentDel extends Fragment {

    private EditText editTextId;
    private Button buttonDel;
    private DBHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_del, container, false);

        editTextId = view.findViewById(R.id.editTextDelId);
        buttonDel = view.findViewById(R.id.buttonDel);
        dbHelper = new DBHelper(getContext());

        buttonDel.setOnClickListener(v -> {
            String idStr = editTextId.getText().toString().trim();
            if (!idStr.isEmpty()) {
                int id = Integer.parseInt(idStr);
                if (dbHelper.deleteNote(id)) {
                    Toast.makeText(getContext(), "Note deleted", Toast.LENGTH_SHORT).show();
                    editTextId.setText("");
                } else {
                    Toast.makeText(getContext(), "Note with ID " + id + " not found", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getContext(), "Please enter an ID", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}