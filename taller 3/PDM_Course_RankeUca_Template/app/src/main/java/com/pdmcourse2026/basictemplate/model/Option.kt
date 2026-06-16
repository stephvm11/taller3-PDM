package com.pdmcourse2026.basictemplate.model

import com.pdmcourse2026.basictemplate.data.database.entities.OptionEntity

data class Option(
    val id: Int = 0,
    val name: String,
    val imageUrl: String,
    val questionId: Int = 0,
)

