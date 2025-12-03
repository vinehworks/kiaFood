package com.example.kiafood

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aminfood.FoodDao
import com.example.aminfood.FoodData
import com.example.aminfood.RecyclerAdapterFood
import com.example.aminfood.clicki
import com.example.aminfood.mydatabase
import com.example.kiafood.databinding.ActivityMainBinding
import com.example.kiafood.databinding.AlertAddBinding
import com.example.kiafood.databinding.AlertChangeBinding
import com.example.kiafood.databinding.AlertRemoveBinding

class MainActivity : AppCompatActivity(), clicki {
    lateinit var binding: ActivityMainBinding
    lateinit var madapter: RecyclerAdapterFood
    lateinit var foodDao: FoodDao
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        foodDao = mydatabase.getdatabase(this).fooddao
        val sharedPreferences = getSharedPreferences("aminfood", Context.MODE_PRIVATE)
        if (sharedPreferences.getBoolean("first-run", true)) {
            firstrun()
            sharedPreferences.edit().putBoolean("first-run", false).apply()
        }
        showalldata()
        binding.removefoodbotton.setOnClickListener {
            removefood()
        }
        binding.addfoodbotton.setOnClickListener {
            addfood()
        }
        binding.edtsearch.addTextChangedListener {
            searchdata(it.toString())
        }

    }
    private fun searchdata(string: String) {
        if (string!!.isNotEmpty()) {
            val serachedfood = foodDao.searchfoods(string)
            madapter.setdata(ArrayList(serachedfood))
        } else {
            val all = foodDao.getallfoods()
            madapter.setdata(ArrayList(all))
        }
    }
    private fun addfood() {
        val adddialog = AlertDialog.Builder(this).create()
        val addview = AlertAddBinding.inflate(layoutInflater)
        adddialog.setView(addview.root)
        adddialog.show()
        addview.btntaiidadd.setOnClickListener {
            val esmg = addview.edtesm.text.toString()
            val url = addview.edturl.text.toString()
            val fas = addview.edtfasele.text.toString()
            val pool = addview.edtpool.text.toString()
            if (esmg.isNotEmpty() && url.isNotEmpty() && fas.isNotEmpty() && pool.isNotEmpty()) {
                val rate = (1..5).random().toFloat()
                val newfodd = FoodData(
                    esmghaza = esmg,
                    poolghaza = pool,
                    fasele = fas,
                    rating = rate,
                    urlimage = url
                )
                madapter.addfood(newfodd)
                binding.recycler.smoothScrollToPosition(0)
                adddialog.dismiss()
                foodDao.insertfood(newfodd)

            } else {
                Toast.makeText(this, "همه مقادیر را وارد کنید", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun removefood() {
        foodDao.deletallfoods()
        showalldata()
    }
    private fun firstrun() {
        val food = arrayListOf<FoodData>(
            FoodData(
                esmghaza = "PIZZA",
                poolghaza = "12",
                fasele = "10",
                rating = 3.5F,
                urlimage = "https://cdn.pixabay.com/photo/2017/12/09/08/18/pizza-3007395__480.jpg"
            ),
            FoodData(
                esmghaza = "hamberger",
                poolghaza = "18",
                fasele = "100",
                rating = 4.5F,
                urlimage = "https://www.nicepng.com/png/detail/436-4367439_bfd-burger-cheeseburger-800-x-500px-hamburger-quick.png"
            ),
            FoodData(
                esmghaza = "kabab",
                poolghaza = "19",
                fasele = "20",
                rating = 4F,
                urlimage = "https://foodiesterminal.com/wp-content/uploads/2019/11/chicken-angara-kabab-2-679x1024.jpg"
            ),
            FoodData(
                esmghaza = "lazania",
                poolghaza = "22",
                fasele = "40",
                rating = 1.5F,
                urlimage = "https://i.pinimg.com/236x/05/a6/70/05a6707e3123f6799707957c1d88a549.jpg"
            ),
            FoodData(
                esmghaza = "pasta",
                poolghaza = "18",
                fasele = "45",
                rating = 2F,
                urlimage = "https://hips.hearstapps.com/hmg-prod/images/delish-bucatinipasta-028-ls-1607552701.jpg"
            ),
            FoodData(
                esmghaza = "sushi",
                poolghaza = "10",
                fasele = "65",
                rating = 3F,
                urlimage = "https://media-cdn.tripadvisor.com/media/photo-s/19/3b/00/06/sushi-place.jpg"
            ),
            FoodData(
                esmghaza = "salad",
                poolghaza = "1",
                fasele = "95",
                rating = 5F,
                urlimage = "https://www.acouplecooks.com/wp-content/uploads/2019/05/Chopped-Salad-008.jpg"
            ),


            )
        foodDao.insertallfood(food)
    }
    private fun showalldata() {
        val allffood = foodDao.getallfoods()
        madapter = RecyclerAdapterFood(ArrayList(allffood), this)
        binding.recycler.adapter = madapter
        binding.recycler.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)


    }
    override fun clickonitem(poo: Int, foodd: FoodData) {
        val changedialog = AlertDialog.Builder(this).create()
        val changedview = AlertChangeBinding.inflate(layoutInflater)
        changedialog.setView(changedview.root)
        changedialog.show()
        changedview.edtesm1.setText(foodd.esmghaza)
        changedview.edtpool1.setText(foodd.poolghaza)
        changedview.edturl1.setText(foodd.urlimage)
        changedview.edtfasele1.setText(foodd.fasele)
        changedview.btntaiidadd1.setOnClickListener {
            val esmghaza = changedview.edtesm1.text.toString()
            val poolghaza = changedview.edtpool1.text.toString()
            val urlimage = changedview.edturl1.text.toString()
            val fasele = changedview.edtfasele1.text.toString()
            val changedfood = FoodData(id = foodd.id, esmghaza = esmghaza, poolghaza =  poolghaza, fasele =  fasele,  rating = (foodd.rating), urlimage = urlimage)
            madapter.changefood(changedfood, poo)
            foodDao.updatedata(changedfood)
            changedialog.dismiss()
        }
        changedview.btncancle.setOnClickListener {
            changedialog.dismiss()
        }
    }
    override fun longclickitem(po: Int, food: FoodData) {
        val removedialog = AlertDialog.Builder(this).create()
        val removeview = AlertRemoveBinding.inflate(layoutInflater)
        removedialog.setView(removeview.root)
        removedialog.show()
        removeview.button.setOnClickListener {
            madapter.removefood(food, po)
            removedialog.dismiss()
            foodDao.deletefood(food)
        }


    }
}