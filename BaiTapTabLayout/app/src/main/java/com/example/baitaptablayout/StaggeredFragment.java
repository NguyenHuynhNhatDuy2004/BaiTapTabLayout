package com.example.baitaptablayout;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class StaggeredFragment extends Fragment {

    RecyclerView recyclerView;

    public StaggeredFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_staggered, container, false);
        recyclerView = view.findViewById(R.id.recyclerStaggered);

        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= 20; i++){
            list.add("Staggered Item " + i);
        }

        recyclerView.setLayoutManager(
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        );
        recyclerView.setAdapter(new ItemAdapter(list));

        return view;
    }
}
