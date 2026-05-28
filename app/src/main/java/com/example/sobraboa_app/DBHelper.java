package com.example.sobraboa_app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DBNAME = "Login.db";

    public DBHelper(Context context) {
        super(context, "Login.db", null, 2); // Versão 2 para nova estrutura
    }

    @Override
    public void onCreate(SQLiteDatabase MyDB) {
        // Tabela única para ambos, campos de contato ficam nulos para CNPJ
        MyDB.execSQL("create Table users(identifier TEXT primary key, password TEXT, name TEXT, email TEXT, contact TEXT, type TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDB, int i, int i1) {
        MyDB.execSQL("drop Table if exists users");
        onCreate(MyDB);
    }

    public Boolean insertData(String identifier, String password, String name, String email, String contact, String type){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        ContentValues contentValues= new ContentValues();
        contentValues.put("identifier", identifier);
        contentValues.put("password", password);
        contentValues.put("name", name);
        contentValues.put("email", email);
        contentValues.put("contact", contact);
        contentValues.put("type", type);
        long result = MyDB.insert("users", null, contentValues);
        return result != -1;
    }

    public Boolean checkIdentifier(String identifier) {
        SQLiteDatabase MyDB = this.getReadableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where identifier = ?", new String[]{identifier});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public Boolean checkLogin(String identifier, String password){
        SQLiteDatabase MyDB = this.getReadableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where identifier = ? and password = ?", new String[]{identifier, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
}
