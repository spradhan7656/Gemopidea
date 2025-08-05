package com.rixosys.coreNetwork.model.game

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Result(
    val background_image: String,
    val id: Int,
    val name: String,
)