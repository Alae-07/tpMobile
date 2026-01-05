package com.example.tp1web;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;


import androidx.annotation.Nullable;

public class DaoContact extends SQLiteOpenHelper {

    private static final String DB_NAME = "CONTACTSDB";
    private static final int DB_VERSION = 1;

    // Table
    private static final String TABLE_CONTACTS = "CONTACTS";

    // Colonnes
    private static final String ID_CONTACT = "idContact";
    private static final String NOM = "nomContact";
    private static final String PRENOM = "prenomContact";
    private static final String TEL = "telContact";
    private static final String EMAIL = "emailContact";

    public DaoContact(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String req = "CREATE TABLE " + TABLE_CONTACTS + " ("
                + ID_CONTACT + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + NOM + " TEXT, "
                + PRENOM + " TEXT, "
                + TEL + " TEXT, "
                + EMAIL + " TEXT)";
        db.execSQL(req);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    /************** ADD CONTACT **************/
    public void addContact(Contact ct) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues v = new ContentValues();
        v.put(NOM, ct.getNomContact());
        v.put(PRENOM, ct.getPrenomContact());
        v.put(TEL, ct.getTelContact());
        v.put(EMAIL, ct.getEmailContact());

        db.insert(TABLE_CONTACTS, null, v);
        db.close();
    }

    /************** GET CONTACT BY ID **************/
    public Contact getContactById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.query(
                TABLE_CONTACTS,
                null,
                ID_CONTACT + "=?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        );

        if (c != null && c.moveToFirst()) {
            Contact ct = new Contact();
            ct.setIdContact(c.getInt(c.getColumnIndexOrThrow(ID_CONTACT)));
            ct.setNomContact(c.getString(c.getColumnIndexOrThrow(NOM)));
            ct.setPrenomContact(c.getString(c.getColumnIndexOrThrow(PRENOM)));
            ct.setTelContact(c.getString(c.getColumnIndexOrThrow(TEL)));
            ct.setEmailContact(c.getString(c.getColumnIndexOrThrow(EMAIL)));
            c.close();
            return ct;
        }

        return null; // important pour l’alerte si ID n’existe pas
    }
    /************** UPDATE CONTACT **************/
    public void updateContact(Contact ct) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(NOM, ct.getNomContact());
        v.put(PRENOM, ct.getPrenomContact());
        v.put(TEL, ct.getTelContact());
        v.put(EMAIL, ct.getEmailContact());

        db.update(TABLE_CONTACTS, v, ID_CONTACT + "=?", new String[]{String.valueOf(ct.getIdContact())});
        db.close();
    }

    /************** DELETE CONTACT **************/
    public void deleteContact(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CONTACTS, ID_CONTACT + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
    /************** GET ALL CONTACTS **************/
    public List<Contact> getAllContacts() {
        List<Contact> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM CONTACTS", null);

        if (c.moveToFirst()) {
            do {
                Contact ct = new Contact();
                ct.setIdContact(c.getInt(c.getColumnIndexOrThrow("idContact")));
                ct.setNomContact(c.getString(c.getColumnIndexOrThrow("nomContact")));
                ct.setPrenomContact(c.getString(c.getColumnIndexOrThrow("prenomContact")));
                ct.setTelContact(c.getString(c.getColumnIndexOrThrow("telContact")));
                ct.setEmailContact(c.getString(c.getColumnIndexOrThrow("emailContact")));

                list.add(ct);
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return list;
    }


}
