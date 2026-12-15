package com.example.dao_implement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.sql.SQLData;

public class DbHelper extends SQLiteOpenHelper {
    public static final String NOME_BANCO ="meubanco.db";
    public static  final int VERSAO_BANCO= 1;
    public static final String TABELA = "Clientes";
    public static final  String COL_ID = "id" ;
    public static final  String COL_NAME= "nome" ;
    public static final  String COL_PHONE= "telefone" ;
    public DbHelper(Context context){
        super(context , NOME_BANCO , null , VERSAO_BANCO);

    }
    @Override
    public void onCreate(SQLiteDatabase db){
        String sql = "CREATE TABLE "+ TABELA+ " ("+
                COL_ID+" INTERGER PRIMARY KEY AUTOINCREMENT , "+
                COL_NAME+" TEXT NOT NULL"+
                COL_PHONE+"TEXT NOT NULL";
    }

   @Override
   public void onUpgrade( SQLiteDatabase db,
                          int oldVersion,
                          int newVersion){
         db.execSQL("DROP TABLE IF ExISTS "+ TABELA);
         onCreate(db);
        }





}
