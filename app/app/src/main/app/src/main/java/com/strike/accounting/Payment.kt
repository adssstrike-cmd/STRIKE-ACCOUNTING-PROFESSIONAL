package com.strike.accounting

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payments")
data class Payment(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val invoiceId: Long,
    val customerId: Long? = null,
    val amount: Long,
    val paymentDate: Long = System.currentTimeMillis(),
    val paymentMethod: String = "CASH",
    val notes: String = ""
)
