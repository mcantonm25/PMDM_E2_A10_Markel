package com.mcantonm25.pmdme2a10.model

import kotlinx.serialization.Serializable

@Serializable
data class Bidaia(
    val id: Int,
    val helmuga: String,
    val herrialdea: String,
    val iraupenaEgunak: Int,
    val deskribapena: String
)
