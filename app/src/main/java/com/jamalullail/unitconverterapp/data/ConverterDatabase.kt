package com.jamalullail.unitconverterapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import java.util.concurrent.Flow

@Database(entities = [ConversionResult::class], version = 1, exportSchema = true)
abstract class ConverterDatabase : RoomDatabase() {
    abstract val converterDAO: ConverterDAO

}

