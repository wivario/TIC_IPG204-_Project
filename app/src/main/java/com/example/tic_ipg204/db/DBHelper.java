package com.example.tic_ipg204.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.tic_ipg204.models.TaskModel;
import com.example.tic_ipg204.models.NoteModel;

import java.util.ArrayList;


public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "TasksNotes.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE_TASKS = "Tasks";
    private static final String T_ID = "id";
    private static final String T_TITLE = "title";
    private static final String T_DESC = "description";
    private static final String T_PRIORITY = "priority";
    private static final String T_DUE = "due_date";
    private static final String T_IS_DONE = "is_done";
    private static final String T_CREATED = "created_at";

    private static final String TABLE_NOTES = "Notes";
    private static final String N_ID = "id";
    private static final String N_TEXT = "note_text";
    private static final String N_TAG = "tag";
    private static final String N_CREATED = "created_at";
    private static final String N_UPDATED = "updated_at";

    private static final String TABLE_REMINDERS = "Reminders";
    private static final String R_ID = "id";
    private static final String R_TASK_ID = "task_id";
    private static final String R_TIME = "reminder_time";
    private static final String R_IS_TRIGGERED = "is_triggered";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // إنشاء الجداول
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTasks = "CREATE TABLE " + TABLE_TASKS + " (" +
                T_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                T_TITLE + " TEXT, " +
                T_DESC + " TEXT, " +
                T_PRIORITY + " INTEGER, " +
                T_DUE + " TEXT, " +
                T_IS_DONE + " INTEGER DEFAULT 0, " +
                T_CREATED + " DATETIME DEFAULT CURRENT_TIMESTAMP" +
                ")";
        db.execSQL(createTasks);

        String createNotes = "CREATE TABLE " + TABLE_NOTES + " (" +
                N_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                N_TEXT + " TEXT, " +
                N_TAG + " TEXT, " +
                N_CREATED + " DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                N_UPDATED + " DATETIME DEFAULT CURRENT_TIMESTAMP" +
                ")";
        db.execSQL(createNotes);

        String createReminders = "CREATE TABLE " + TABLE_REMINDERS + " (" +
                R_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                R_TASK_ID + " INTEGER, " +
                R_TIME + " INTEGER, " +
                R_IS_TRIGGERED + " INTEGER DEFAULT 0" +
                ")";
        db.execSQL(createReminders);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TASKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REMINDERS);
        onCreate(db);
    }

    // --- Tasks CRUD ---
    public long insertTask(String title, String desc, int priority, String dueDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(T_TITLE, title);
        cv.put(T_DESC, desc);
        cv.put(T_PRIORITY, priority);
        cv.put(T_DUE, dueDate);
        long res = db.insert(TABLE_TASKS, null, cv);
        db.close();
        return res;
    }

    public boolean updateTask(int id, String title, String desc, int priority, String dueDate, int isDone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(T_TITLE, title);
        cv.put(T_DESC, desc);
        cv.put(T_PRIORITY, priority);
        cv.put(T_DUE, dueDate);
        cv.put(T_IS_DONE, isDone);
        int rows = db.update(TABLE_TASKS, cv, T_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public boolean deleteTask(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_TASKS, T_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public ArrayList<TaskModel> getAllTasks() {
        ArrayList<TaskModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_TASKS + " ORDER BY " + T_PRIORITY + " DESC, " + T_CREATED + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, null);
        if (cursor.moveToFirst()) {
            do {
                TaskModel t = new TaskModel();
                t.setId(cursor.getInt(cursor.getColumnIndexOrThrow(T_ID)));
                t.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(T_TITLE)));
                t.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(T_DESC)));
                t.setPriority(cursor.getInt(cursor.getColumnIndexOrThrow(T_PRIORITY)));
                t.setDueDate(cursor.getString(cursor.getColumnIndexOrThrow(T_DUE)));
                t.setDone(cursor.getInt(cursor.getColumnIndexOrThrow(T_IS_DONE)) == 1);
                list.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public ArrayList<TaskModel> searchTasks(String keyword) {
        ArrayList<TaskModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_TASKS + " WHERE " + T_TITLE + " LIKE ? OR " + T_DESC + " LIKE ? ORDER BY " + T_PRIORITY + " DESC";
        String k = "%" + keyword + "%";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, new String[]{k, k});
        if (cursor.moveToFirst()) {
            do {
                TaskModel t = new TaskModel();
                t.setId(cursor.getInt(cursor.getColumnIndexOrThrow(T_ID)));
                t.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(T_TITLE)));
                t.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(T_DESC)));
                t.setPriority(cursor.getInt(cursor.getColumnIndexOrThrow(T_PRIORITY)));
                t.setDueDate(cursor.getString(cursor.getColumnIndexOrThrow(T_DUE)));
                t.setDone(cursor.getInt(cursor.getColumnIndexOrThrow(T_IS_DONE)) == 1);
                list.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public ArrayList<TaskModel> getCompletedTasks() {
        ArrayList<TaskModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_TASKS + " WHERE " + T_IS_DONE + "=1 ORDER BY " + T_CREATED + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, null);
        if (cursor.moveToFirst()) {
            do {
                TaskModel t = new TaskModel();
                t.setId(cursor.getInt(cursor.getColumnIndexOrThrow(T_ID)));
                t.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(T_TITLE)));
                t.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(T_DESC)));
                t.setPriority(cursor.getInt(cursor.getColumnIndexOrThrow(T_PRIORITY)));
                t.setDueDate(cursor.getString(cursor.getColumnIndexOrThrow(T_DUE)));
                t.setDone(true);
                list.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // --- Notes CRUD ---
    public long insertNote(String text, String tag) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(N_TEXT, text);
        cv.put(N_TAG, tag);
        long res = db.insert(TABLE_NOTES, null, cv);
        db.close();
        return res;
    }

    public boolean updateNote(int id, String text, String tag) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(N_TEXT, text);
        cv.put(N_TAG, tag);
        cv.put(N_UPDATED, "datetime('now')");
        int rows = db.update(TABLE_NOTES, cv, N_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public boolean deleteNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_NOTES, N_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public ArrayList<NoteModel> getAllNotes() {
        ArrayList<NoteModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_NOTES + " ORDER BY " + N_CREATED + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, null);
        if (cursor.moveToFirst()) {
            do {
                NoteModel n = new NoteModel();
                n.setId(cursor.getInt(cursor.getColumnIndexOrThrow(N_ID)));
                n.setNoteText(cursor.getString(cursor.getColumnIndexOrThrow(N_TEXT)));
                n.setTag(cursor.getString(cursor.getColumnIndexOrThrow(N_TAG)));
                n.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_CREATED)));
                n.setUpdatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_UPDATED)));
                list.add(n);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public ArrayList<NoteModel> searchNotes(String keyword) {
        ArrayList<NoteModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_NOTES + " WHERE " + N_TEXT + " LIKE ? OR " + N_TAG + " LIKE ? ORDER BY " + N_CREATED + " DESC";
        String k = "%" + keyword + "%";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, new String[]{k, k});
        if (cursor.moveToFirst()) {
            do {
                NoteModel n = new NoteModel();
                n.setId(cursor.getInt(cursor.getColumnIndexOrThrow(N_ID)));
                n.setNoteText(cursor.getString(cursor.getColumnIndexOrThrow(N_TEXT)));
                n.setTag(cursor.getString(cursor.getColumnIndexOrThrow(N_TAG)));
                n.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_CREATED)));
                n.setUpdatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_UPDATED)));
                list.add(n);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public ArrayList<NoteModel> getUrgentNotesBetween(String startDate, String endDate) {
        ArrayList<NoteModel> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_NOTES + " WHERE " + N_TAG + "='urgent' AND date(" + N_CREATED + ") BETWEEN date(?) AND date(?) ORDER BY " + N_CREATED + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(q, new String[]{startDate, endDate});
        if (cursor.moveToFirst()) {
            do {
                NoteModel n = new NoteModel();
                n.setId(cursor.getInt(cursor.getColumnIndexOrThrow(N_ID)));
                n.setNoteText(cursor.getString(cursor.getColumnIndexOrThrow(N_TEXT)));
                n.setTag(cursor.getString(cursor.getColumnIndexOrThrow(N_TAG)));
                n.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_CREATED)));
                n.setUpdatedAt(cursor.getString(cursor.getColumnIndexOrThrow(N_UPDATED)));
                list.add(n);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // Reminders basic ops
    public long insertReminder(int taskId, long timeMillis) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(R_TASK_ID, taskId);
        cv.put(R_TIME, timeMillis);
        long res = db.insert(TABLE_REMINDERS, null, cv);
        db.close();
        return res;
    }

    public boolean markReminderTriggered(int reminderId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(R_IS_TRIGGERED, 1);
        int rows = db.update(TABLE_REMINDERS, cv, R_ID + "=?", new String[]{String.valueOf(reminderId)});
        db.close();
        return rows > 0;
    }
}
