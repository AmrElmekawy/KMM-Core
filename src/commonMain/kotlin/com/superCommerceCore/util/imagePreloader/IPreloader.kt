package com.superCommerceCore.util.imagePreloader

val Class = IPreloader::class

interface IPreloader {
    fun preloadImages(vararg urls: String)
}