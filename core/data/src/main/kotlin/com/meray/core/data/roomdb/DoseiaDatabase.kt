package com.meray.core.data.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.meray.core.data.roomdb.customer.CustomerDao
import com.meray.core.data.roomdb.customer.CustomerEntity

@Database(entities = [CustomerEntity::class] , version = 1)
abstract class DoseiaDatabase : RoomDatabase(){

    abstract val customerDao : CustomerDao // database instance



//    @Volatile
//    private var customerINSTANCE : DoseiaDatabase? = null

    companion object{
        private const val DATABASE_NAME = "doseia.db"

        private var instance : DoseiaDatabase? = null
        fun getDatabase(context: Context) : DoseiaDatabase = synchronized(this){
            instance ?: Room.databaseBuilder(
                context = context.applicationContext,
                klass = DoseiaDatabase::class.java,
                name = DATABASE_NAME
            ).build().also { database ->
                instance = database
            }
        }
    }

}

