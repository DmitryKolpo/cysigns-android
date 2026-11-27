package com.demacia.cysigns.data

/**
 * Broad sign groups, as taught for the Cyprus theory test.
 *
 * Road markings and police hand signals have no group of their own: they are filed
 * by what they tell the driver (a "stop" signal or a no-parking line is prohibitory,
 * a "proceed" signal is mandatory, a lane layout is informational).
 */
enum class SignCategory {
    Warning,
    Prohibitory,
    Mandatory,
    Informational,
}
