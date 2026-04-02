package com.z.babylog.db;

import android.content.Context;

import androidx.room.Room;

public class DatabaseProvider {

    private static AppDatabase INSTANCE;

    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (DatabaseProvider.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "baby-db"
                    )
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}