package com.julesmeister.orbitandchill.ui.utils

/**
 * Capitalizes the first character of a string.
 * Shorthand for .replaceFirstChar { it.uppercase() }
 */
fun String.capitalizedFirst(): String = replaceFirstChar { it.uppercase() }
