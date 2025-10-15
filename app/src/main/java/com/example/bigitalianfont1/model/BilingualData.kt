package com.example.bigitalianfont1.model

import com.google.gson.annotations.SerializedName

data class BilingualData(
    @SerializedName("key") val key: String,
    @SerializedName("title") val title: String,
    @SerializedName("audio") val audio: Audio,
    @SerializedName("defaults") val defaults: Defaults,
    @SerializedName("pairs") val pairs: List<Pair>
)

data class Audio(
    @SerializedName("it") val it: String,
    @SerializedName("en") val en: String
)

data class Defaults(
    @SerializedName("frontMs") val frontMs: Int,
    @SerializedName("backMs") val backMs: Int,
    @SerializedName("gapMs") val gapMs: Int
)

data class Pair(
    @SerializedName("id") val id: String,
    @SerializedName("it") val it: Segment,
    @SerializedName("en") val en: Segment
)

data class Segment(
    @SerializedName("text") val text: String,
    @SerializedName("start") val start: Double,
    @SerializedName("end") val end: Double
)
