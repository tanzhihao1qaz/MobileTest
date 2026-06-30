package com.example.mobiletest.data.objectbox.converter

import com.example.mobiletest.model.entity.Segment
import com.example.mobiletest.util.JsonUtil
import io.objectbox.converter.PropertyConverter

class SegmentsConverter : PropertyConverter<List<Segment>, String> {

    override fun convertToDatabaseValue(entityProperty: List<Segment>?): String {
        return JsonUtil.json.encodeToString(entityProperty ?: emptyList())
    }

    override fun convertToEntityProperty(databaseValue: String?): List<Segment> {
        if (databaseValue.isNullOrBlank()) {
            return emptyList()
        }
        return JsonUtil.json.decodeFromString(databaseValue)
    }
}