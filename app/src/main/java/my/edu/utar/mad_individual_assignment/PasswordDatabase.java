package my.edu.utar.mad_individual_assignment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class PasswordDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PasswordManager.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_PASSWORDS = "passwords";

    public PasswordDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_PASSWORDS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "siteName TEXT, username TEXT, password TEXT, extraInfo TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PASSWORDS);
        onCreate(db);
    }

    public void addEntry(String site, String user, String pass, String extra) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("siteName", site);
        values.put("username", user);
        values.put("password", pass);
        values.put("extraInfo", extra);
        db.insert(TABLE_PASSWORDS, null, values);
        db.close();
    }

    public List<PasswordEntry> getAllEntries() {
        List<PasswordEntry> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PASSWORDS, null);

        if (cursor.moveToFirst()) {
            do {
                list.add(new PasswordEntry(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public void updateEntry(int id, String site, String user, String pass, String extra) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("siteName", site);
        values.put("username", user);
        values.put("password", pass);
        values.put("extraInfo", extra);
        db.update(TABLE_PASSWORDS, values, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void deleteEntry(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PASSWORDS, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
}