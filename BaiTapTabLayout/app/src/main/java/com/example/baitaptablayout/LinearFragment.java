package com.example.baitaptablayout;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class LinearFragment extends Fragment {

    RecyclerView recyclerView;

    public LinearFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_linear, container, false);
        recyclerView = view.findViewById(R.id.recyclerLinear);

        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= 20; i++){
            list.add("Linear Item " + i);
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new ItemAdapter(list));

        return view;
    }
}
