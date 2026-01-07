package com.imane.can2025app;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "can2025.db";
    private static final String TABLE_NAME = "matches";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    // Creation of the table when the app starts for the first time
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TEAM1 TEXT, TEAM2 TEXT, MATCH_DATE TEXT, STADIUM TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // CREATE: Method to add a match
    public boolean addMatch(String t1, String t2, String date, String stadium) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("TEAM1", t1);
        contentValues.put("TEAM2", t2);
        contentValues.put("MATCH_DATE", date);
        contentValues.put("STADIUM", stadium);
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1; // returns true if inserted successfully
    }

    // READ: Method to get all matches for the ListView
    public List<Match> getAllMatches() {
        List<Match> matchList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                matchList.add(new Match(cursor.getInt(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3), cursor.getString(4)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return matchList;
    }

    // UPDATE: Method to modify an existing match
    public boolean updateMatch(int id, String t1, String t2, String date, String stadium) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("TEAM1", t1);
        contentValues.put("TEAM2", t2);
        contentValues.put("MATCH_DATE", date);
        contentValues.put("STADIUM", stadium);
        return db.update(TABLE_NAME, contentValues, "ID=?", new String[]{String.valueOf(id)}) > 0;
    }

    // DELETE: Method to remove a match
    public void deleteMatch(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "ID=?", new String[]{String.valueOf(id)});
    }
}