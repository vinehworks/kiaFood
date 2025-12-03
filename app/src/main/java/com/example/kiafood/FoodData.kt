package com.example.aminfood
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "table-food")
data class FoodData(
    @PrimaryKey(autoGenerate = true)
    val id : Int? = null  ,
    var esmghaza:String,
    var poolghaza:String,
    var fasele:String,
    var rating:Float,
    @ColumnInfo(name = "url")
    var urlimage:String
)