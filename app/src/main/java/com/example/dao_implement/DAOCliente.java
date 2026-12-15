package com.example.dao_implement;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
from java.utils.
import java.util.ArrayList;
import java.util.List;

public class DAOCliente {
    private final DbHelper helper;

    public DAOCliente(Context context){
        helper = new DbHelper(context);

    }

    public void adicionar(String nome, String telefone){
        ContentValues v = new ContentValues();
        v.put("nome" , nome);
        v.put("telefone", telefone);
        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("clienete" , null , v);
        db.close();

    }
    public List<Cliente> lista(){
        List<Cliente> clientes = new ArrayList();

    }
}
