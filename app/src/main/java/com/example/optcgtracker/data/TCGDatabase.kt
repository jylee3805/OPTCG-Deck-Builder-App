package com.example.optcgtracker.data
import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import androidx.room.TypeConverters

@Database(entities = [Cards::class,UpdateDate::class, Deck::class], version = 4, exportSchema = false)
@TypeConverters(Converters::class)
abstract class TCGDatabase : RoomDatabase() {
    abstract fun cardsDao(): CardsDao
    abstract fun updateDateDao(): UpdateDateDAO
    abstract fun decksDao(): DecksDAO
    companion object {
        @Volatile
        private var Instance: TCGDatabase? = null
        fun getDatabase(context: Context): TCGDatabase {
            // if the Instance is not null, return it, otherwise create a new database instance.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, TCGDatabase::class.java, "item_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}