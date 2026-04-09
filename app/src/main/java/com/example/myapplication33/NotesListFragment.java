package com.example.myapplication33;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.myapplication33.databinding.FragmentNotesListBinding;

import java.util.zip.Inflater;

public class NotesListFragment extends Fragment {

    private com.example.myapplication33.FragmentNotesListBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Inflater FragmentNotesListBinding = null;
        binding = FragmentNotesListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.fabAddNote.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_notesListFragment_to_addNoteFragment);
        });

        binding.btnTempViewNote.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_notesListFragment_to_noteDetailsFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}