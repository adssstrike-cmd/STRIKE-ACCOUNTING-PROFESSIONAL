package com.strike.accounting

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        Customer::class,
        Product::class,
        Invoice::class,
        InvoiceItem::class,
        Payment::class
    ],
    version = 1,
    exportSchema = true
)
abstract class StrikeDatabase : RoomDatabase() {

    abstract fun customerDao(): CustomerDao

    abstract fun productDao(): ProductDao

    abstract fun invoiceDao(): InvoiceDao

    abstract fun invoiceItemDao(): InvoiceItemDao

    abstract fun paymentDao(): PaymentDao
}
