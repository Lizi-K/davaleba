package adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.davaleba.databinding.FragmentProductItemBinding
import model.Product

class RecyclerViewAdapter(
    private val itemList: List<Product> // შეგიძლიათ საჭიროების მიხედვით შეცვალოთ ListAdapter-ში
) : ListAdapter<Product, RecyclerViewAdapter.ListHolder>(Comparator()) {

    private var mListener: OnItemClickListener? = null

    interface OnItemClickListener {
        fun onItemClick(position: Int)
    }

    fun setOnItemClickListener(listener: OnItemClickListener) {
        mListener = listener
    }

    inner class ListHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val binding = FragmentProductItemBinding.bind(itemView)

        fun bind(item: Product) {
            binding.prodtitle.text = item.name
            binding.prodDescription.text = item.description
            binding.priceQuantity.text = item.price.toString()
            Glide.with(binding.root.context).load(item.picture).into(binding.prodImg)
        }

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    mListener?.onItemClick(position)
                }
            }
        }
    }

    class Comparator : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_product_item, parent, false)
        return ListHolder(view)
    }

    override fun onBindViewHolder(holder: ListHolder, position: Int) {
        holder.bind(getItem(position))
    }
}