package com.strike.accounting

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "invoices")
data class Invoice(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val invoiceNumber: String,
    val type: String,
    val customerId: Long? = null,
    val supplierName: String = "",
    val date: Long = System.currentTimeMillis(),
    val subtotal: Long = 0,
    val discount: Long = 0,
    val additionalExpenses: Long = 0,
    val total: Long = 0,
    val paidAmount: Long = 0,
    val notes: String = "",
    val isDelivered: Boolean = true
)
