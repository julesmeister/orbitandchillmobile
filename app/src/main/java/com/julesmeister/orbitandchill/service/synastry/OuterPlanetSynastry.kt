package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation
import com.julesmeister.orbitandchill.service.synastry.outer.SunOuterPlanetSynastry
import com.julesmeister.orbitandchill.service.synastry.outer.MoonOuterPlanetSynastry
import com.julesmeister.orbitandchill.service.synastry.outer.VenusOuterPlanetSynastry
import com.julesmeister.orbitandchill.service.synastry.outer.MarsOuterPlanetSynastry
import com.julesmeister.orbitandchill.service.synastry.outer.MercuryOuterPlanetSynastry

/**
 * Outer planet and other special synastry aspects
 * Includes Jupiter, Saturn, Uranus, Neptune, Pluto aspects to personal planets
 * These aspects bring generational, karmic, and transformational themes to relationships
 *
 * This file has been refactored into modular components:
 * - SunOuterPlanetSynastry: Sun aspects to outer planets
 * - MoonOuterPlanetSynastry: Moon aspects to outer planets
 * - VenusOuterPlanetSynastry: Venus aspects to outer planets
 * - MarsOuterPlanetSynastry: Mars aspects to outer planets
 * - MercuryOuterPlanetSynastry: Mercury aspects to outer planets
 */
object OuterPlanetSynastry {
    val interpretations = mapOf<String, SynastryInterpretation>()
        .plus(SunOuterPlanetSynastry.interpretations)
        .plus(MoonOuterPlanetSynastry.interpretations)
        .plus(VenusOuterPlanetSynastry.interpretations)
        .plus(MarsOuterPlanetSynastry.interpretations)
        .plus(MercuryOuterPlanetSynastry.interpretations)
}
