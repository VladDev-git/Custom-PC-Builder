package com.custompcset.finebuilder.data.converters

import androidx.room.TypeConverter
import com.custompcset.finebuilder.domain.model.ComponentType

class Converters {

    @TypeConverter
    fun fromType(type: ComponentType): String = type.name

    @TypeConverter
    fun toType(value: String): ComponentType = ComponentType.valueOf(value)
}