package org.freedu.roommvvm_mvi.MVVM.Database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import org.freedu.roommvvm_mvi.MVVM.Model.Note
import org.freedu.roommvvm_mvi.MVVM.Dao.NoteDao

@Database(entities = [Note::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun noteDao(): NoteDao

    companion object{

        private var INSTANCE : AppDatabase?=null

        fun getDatabase(context: Context): AppDatabase{

            if(INSTANCE==null){
                INSTANCE= Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "note_db"
                )
                    .allowMainThreadQueries()
                    .build()
            }
            return INSTANCE!!
        }
    }

}