package com.example.mynotes.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.mynotes.R;
import com.example.mynotes.database.Note;

import java.util.List;

public class NotesAdapter extends ArrayAdapter<Note> {

    public NotesAdapter(@NonNull Context context, @NonNull List<Note> notes) {
        super(context, R.layout.item_note, notes);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_note, parent, false);
        }

        Note note = getItem(position);

        TextView textViewId = convertView.findViewById(R.id.textViewId);
        TextView textViewDescription = convertView.findViewById(R.id.textViewDescription);

        if (note != null) {
            textViewId.setText(String.valueOf(note.getId()));
            textViewDescription.setText(note.getDescription());
        }

        return convertView;
    }
}