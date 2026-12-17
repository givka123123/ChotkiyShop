package com.chotkiy.shop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReviewAdapter(
    private val reviews: List<Review>
) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtAvatar: TextView = view.findViewById(R.id.txtAvatar)
        val txtAuthor: TextView = view.findViewById(R.id.txtAuthor)
        val txtDate: TextView = view.findViewById(R.id.txtDate)
        val txtStars: TextView = view.findViewById(R.id.txtStars)
        val txtReviewText: TextView = view.findViewById(R.id.txtReviewText)
        val txtSize: TextView = view.findViewById(R.id.txtSize)
        val txtVerified: TextView = view.findViewById(R.id.txtVerified)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]
        holder.txtAvatar.text = review.author.firstOrNull()?.uppercase() ?: "?"
        holder.txtAuthor.text = review.author
        holder.txtDate.text = review.date
        holder.txtStars.text = starsToString(review.rating)
        holder.txtReviewText.text = review.text

        if (review.size.isNotEmpty()) {
            holder.txtSize.visibility = View.VISIBLE
            holder.txtSize.text = "Размер: ${review.size}"
        } else {
            holder.txtSize.visibility = View.GONE
        }

        holder.txtVerified.visibility = if (review.verified) View.VISIBLE else View.GONE
    }

    override fun getItemCount() = reviews.size

    private fun starsToString(rating: Int): String {
        return "★".repeat(rating) + "☆".repeat(5 - rating)
    }
}