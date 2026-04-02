package com.z.babylog.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.z.babylog.entity.Record;

import java.util.List;

@Dao
public interface RecordDao {

    @Insert
    void insert(Record record);

    @Query("SELECT * FROM Record ORDER BY id DESC")
    LiveData<List<Record>> getAll();
}