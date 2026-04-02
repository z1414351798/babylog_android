package com.z.babylog.viewModel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.z.babylog.entity.Record;
import com.z.babylog.repository.RecordRepository;

import java.util.List;

public class RecordViewModel extends AndroidViewModel {

    private RecordRepository repository;
    private LiveData<List<Record>> allRecords;

    public RecordViewModel(@NonNull Application application) {
        super(application);

        repository = new RecordRepository(application);

        allRecords = repository.getAllRecords();
    }

    public LiveData<List<Record>> getAllRecords(){
        return allRecords;
    }

    public void insert(Record record){
        repository.insert(record);
    }
}