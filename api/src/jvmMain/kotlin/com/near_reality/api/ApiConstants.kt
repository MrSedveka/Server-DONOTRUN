package com.near_reality.api

object ApiConstants {

    val AES_SECRET: String = System.getenv("NR_AES_SECRET") ?: "CHANGE_ME_LOCAL_ONLY"
}
