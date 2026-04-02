package com.z.babylog.repository;

import android.app.Application;
import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.room.Room;

import com.z.babylog.db.AppDatabase;
import com.z.babylog.dao.RecordDao;
import com.z.babylog.db.DatabaseProvider;
import com.z.babylog.entity.Record;

import java.util.List;

public class RecordRepository {

    private RecordDao recordDao;
    private LiveData<List<Record>> allRecords;

    public RecordRepository(Context context){
        AppDatabase db = DatabaseProvider.getDatabase(context); // <-- 单例
        recordDao = db.recordDao();
        allRecords = recordDao.getAll();
    }

    public LiveData<List<Record>> getAllRecords(){
        return allRecords;
    }

    public void insert(Record record){
        new Thread(() -> recordDao.insert(record)).start();
    }
}