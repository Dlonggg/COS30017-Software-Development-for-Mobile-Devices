package com.example.rentwithintent.model

import android.os.Parcel
import android.os.Parcelable

data class Instrument(
    val name: String,
    val price: Int,
    val rating: Float,
    val category: String,
    val imageRes: Int,
    var isRented: Boolean = false
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readFloat(),
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeInt(price)
        parcel.writeFloat(rating)
        parcel.writeString(category)
        parcel.writeInt(imageRes)
        parcel.writeByte(if (isRented) 1 else 0)
    }

    override fun describeContents() = 0

    companion object CREATOR : Parcelable.Creator<Instrument> {
        override fun createFromParcel(parcel: Parcel) = Instrument(parcel)
        override fun newArray(size: Int): Array<Instrument?> = arrayOfNulls(size)
    }
}
