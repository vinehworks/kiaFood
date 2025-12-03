package com.example.aminfood

import androidx.room.*

@Dao

interface FoodDao {
    @Insert
    fun insertallfood(fooddata:List<FoodData>)
    @Insert
    fun insertfood(foodData: FoodData)
    @Update
    fun updatedata(foodData: FoodData)
    @Delete
    fun deletefood(foodData: FoodData)
    @Query("SELECT * FROM `table-food`")
    fun getallfoods():List<FoodData>
    @Query("DELETE FROM `table-food`")
    fun deletallfoods()
    @Query("SELECT * FROM `table-food` WHERE esmghaza LIKE '%' || :search || '%'" )
    fun searchfoods(search:String):List<FoodData>
}