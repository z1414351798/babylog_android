package com.z.babylog.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.z.babylog.dao.RecordDao;
import com.z.babylog.entity.Record;


@Database(entities = {Record.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract RecordDao recordDao();

}