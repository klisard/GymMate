package com.example.gymmate;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

//Manages SQLite database for storing users’ workout progress.

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "gymmate.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_PROGRESS = "progress";

    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_WORKOUT = "workout";
    public static final String COLUMN_REPS = "reps";

    // SQL to create the progress table
    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_PROGRESS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_DATE + " TEXT, " +
                    COLUMN_WORKOUT + " TEXT, " +
                    COLUMN_REPS + " INTEGER" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // In this version, simply drop & recreate
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRESS);
        onCreate(db);
    }

    //Insert a new progress record
    public long insertProgress(String date, String workoutName, int reps) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_WORKOUT, workoutName);
        values.put(COLUMN_REPS, reps);
        long id = db.insert(TABLE_PROGRESS, null, values);
        db.close();
        return id;
    }

    //Retrieve all progress records as a list of ProgressItem
    public List<ProgressItem> getAllProgress() {
        List<ProgressItem> progressList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM " + TABLE_PROGRESS + " ORDER BY " + COLUMN_ID + " DESC";
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                ProgressItem item = new ProgressItem();
                item.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                item.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)));
                item.setWorkout(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_WORKOUT)));
                item.setReps(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REPS)));
                progressList.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return progressList;
    }
}
