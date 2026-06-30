package com.example.mobiletest.model.entity

import io.objectbox.annotation.Entity
import io.objectbox.annotation.Id

@Entity
data class BookCacheEntity(
    @Id
    var id: Long = 1,
    // BookResponse json
    var json: String = "",
    var updateTime: Long = 0

)