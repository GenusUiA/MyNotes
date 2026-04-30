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

public class FragmentUpdate extends Fragment {

    private EditText editTextId;
    private EditText editTextDescription;
    private Button buttonUpdate;
    private DBHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_update, container, false);

        editTextId = view.findViewById(R.id.editTextUpdateId);
        editTextDescription = view.findViewById(R.id.editTextUpdateDescription);
        buttonUpdate = view.findViewById(R.id.buttonUpdate);
        dbHelper = new DBHelper(getContext());

        buttonUpdate.setOnClickListener(v -> {
            String idStr = editTextId.getText().toString().trim();
            String desc = editTextDescription.getText().toString().trim();

            if (!idStr.isEmpty() && !desc.isEmpty()) {
                int id = Integer.parseInt(idStr);
                if (dbHelper.updateNote(id, desc)) {
                    Toast.makeText(getContext(), "Note updated", Toast.LENGTH_SHORT).show();
                    editTextId.setText("");
                    editTextDescription.setText("");
                } else {
                    Toast.makeText(getContext(), "Note with ID " + id + " not found", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getContext(), "Please enter both ID and new description", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}