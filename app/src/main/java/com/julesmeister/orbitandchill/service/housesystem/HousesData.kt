package com.julesmeister.orbitandchill.service.housesystem

import com.julesmeister.orbitandchill.data.HousePosition

data class HousesData(
    val houses: List<HousePosition>,
    val ascendant: Double,
    val midheaven: Double
)
