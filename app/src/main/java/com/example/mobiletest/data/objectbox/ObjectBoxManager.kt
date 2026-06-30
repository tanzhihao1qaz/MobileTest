package com.example.mobiletest.data.objectbox

import com.example.mobiletest.BuildConfig
import com.example.mobiletest.common.Global
import com.example.mobiletest.model.entity.Book
import com.example.mobiletest.model.MyObjectBox
import com.example.mobiletest.model.entity.BookCacheEntity
import io.objectbox.android.Admin


object ObjectBoxManager {

    private val store by lazy(mode = LazyThreadSafetyMode.SYNCHRONIZED) {
        val store = MyObjectBox.builder()
            .androidContext(Global.context)
            .name("bookDb")
            .build()
        if (BuildConfig.DEBUG) {
            val started = Admin(store).start(Global.context)
        }
        store
    }

    val bookBox by lazy { store.boxFor(Book::class.java) }
    val bookCacheBox by lazy { store.boxFor(BookCacheEntity::class.java) }

}