package com.strike.accounting

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String = "",
    val model: String = "",
    val purchaseCost: Long = 0,
    val shippingCost: Long = 0,
    val otherCost: Long = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)
