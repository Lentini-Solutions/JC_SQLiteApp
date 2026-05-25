package com.example.jcsqliteapp.sqlite

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.jcsqliteapp.model.Park

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, Constants.DATABASE_NAME, null,
    Constants.DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = "CREATE TABLE ${Constants.ENTITY_PARK} (" +
                "${Constants.P_ID} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "${Constants.P_NAME} VARCHAR(50), " +
                "${Constants.P_IS_FAVORITE} BOOLEAN)"
        db?.execSQL(createTable)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {}

    fun insertPark(park: Park): Long {
        val database = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(Constants.P_NAME, park.name)
            put(Constants.P_IS_FAVORITE, park.isFavorite)
        }

        val resultId = database.insert(
            Constants.ENTITY_PARK,
            null,
            contentValues
        )
        return resultId
    }

    fun getAllParks(): MutableList<Park> {
        val parks: MutableList<Park> = mutableListOf()
        val database = this.readableDatabase
        val query = "SELECT * FROM ${Constants.ENTITY_PARK}"

        val result = database.rawQuery(query, null)
        if (result.moveToFirst()) {
            do {
                val id = result.getColumnIndex(Constants.P_ID)
                val name = result.getColumnIndex(Constants.P_NAME)
                val isFavorite = result.getColumnIndex(Constants.P_IS_FAVORITE)

                if (id >= 0 && name >= 0 && isFavorite >= 0) {
                    val park = Park(
                        id = result.getLong(id),
                        name = result.getString(name),
                        isFavorite = result.getInt(isFavorite) == 1
                    )
                    parks.add(park)
                }
            } while (result.moveToNext())
        }
        result.close()
        return parks
    }

    fun updatePark(park: Park): Boolean {
        val database = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(Constants.P_NAME, park.name)
            put(Constants.P_IS_FAVORITE, park.isFavorite)
        }

        val result = database.update(
            Constants.ENTITY_PARK,
            contentValues,
            "${Constants.P_ID} = ${park.id}",
            null
        )
        return result == 1
    }

    fun deletePark(park: Park): Boolean {
        val database = this.writableDatabase
        val result = database.delete(
            Constants.ENTITY_PARK,
            "${Constants.P_ID} = ${park.id}",
            null
        )
        return result == 1
    }
}