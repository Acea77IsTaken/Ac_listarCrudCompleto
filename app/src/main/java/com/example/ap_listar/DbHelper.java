package com.example.ap_listar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.ListView;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper (@Nullable Context context){
        super(context,"Salar.db",null,2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create Table roles(" + "id INTEGER Primary Key Autoincrement, " +
                "nombre Text Unique Not Null," +
                "descripcion TEXT)");

        db.execSQL("Create Table usuarios(" +
                "id INTEGER Primary Key Autoincrement, " +
                "nombre Text ," +
                "apellido TEXT ," +
                "correo TEXT Unique ," +
                "contrasena TEXT," +
                "telefono TEXT," +
                "fecha_nac TEXT," +
                "verificado INTEGER Default 0," +
                "id_rol INTEGER Not Null," +
                "FOREIGN KEY (id_rol) REFERENCES roles(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("Drop Table if exists roles");
        db.execSQL("Drop Table if exists usuarios");
        onCreate(db);
    }

    public boolean insertarRol(String nombre, String descripcion){
        SQLiteDatabase db = this.getReadableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("descripcion", descripcion);

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }

    public boolean InsertarRolClase (Rol rol)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }

    public ArrayList<Rol> obtenerRoles() {
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from roles", null);

        if(cursor.moveToFirst()){
            do {
                Rol rol = new Rol();
                rol.setId(cursor.getInt(0));
                rol.setNombre(cursor.getString(1));
                rol.setDescripcion(cursor.getString(2));
                lista.add(rol);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public void EliminarRol(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("roles", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void ActualizarRol(Rol rol){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());
        db.update("roles", values, "id=?", new String[]{String.valueOf(rol.getId())});
        db.close();
    }
}
