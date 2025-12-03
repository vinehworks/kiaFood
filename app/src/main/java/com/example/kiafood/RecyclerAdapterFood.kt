package com.example.aminfood
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.kiafood.databinding.ItemvBinding
import jp.wasabeef.glide.transformations.RoundedCornersTransformation
class RecyclerAdapterFood(val mmlist:ArrayList<FoodData>, val click:clicki) :RecyclerView.Adapter<RecyclerAdapterFood.viewholderfood>() {
    inner class viewholderfood(val binding: ItemvBinding) : RecyclerView.ViewHolder(binding.root){
        fun binder(position: Int){

            itemView.setOnClickListener {
                click.clickonitem(adapterPosition, mmlist[adapterPosition])
            }
            itemView.setOnLongClickListener {
                click.longclickitem(adapterPosition , mmlist[adapterPosition])
                true
            }
            binding.esmghaza.text = mmlist[position].esmghaza
            binding.poolghaza.text= mmlist[position].poolghaza + " $"
           binding.textView3.text=mmlist[position].fasele + " kilometers from your home"
            binding.ratingBar.rating = mmlist[position].rating
            Glide.with(binding.root).load(mmlist[position].urlimage)
                .transform(RoundedCornersTransformation(10 , 0))
                .into(binding.imageView)
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewholderfood {
       val binding = ItemvBinding.inflate(LayoutInflater.from(parent.context) , parent , false)
        val vh = viewholderfood(binding)
        return vh
    }
    override fun onBindViewHolder(holder: viewholderfood, position: Int) {
holder.binder(position)
    }
    override fun getItemCount(): Int {
        return mmlist.size
    }
    fun addfood(newfood: FoodData){
        mmlist.add(0 , newfood )
        notifyItemInserted(0)
    }
    fun removefood(oldfood: FoodData, p:Int){
        mmlist.remove(oldfood)
        notifyItemRemoved(p)
    }
    fun changefood(changedfood: FoodData, po:Int){
        mmlist.set(po, changedfood)
        notifyItemChanged(po)
    }
    fun setdata(newArray:ArrayList<FoodData>){
        mmlist.clear()
        mmlist.addAll(newArray)
        notifyDataSetChanged()
    }
}