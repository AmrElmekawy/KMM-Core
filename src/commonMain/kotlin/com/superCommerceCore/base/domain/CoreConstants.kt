package com.superCommerceCore.base.domain

object CoreConstants {
    const val FIRST_PAGE = 1
    const val DEFAULT_PAGE_SIZE = 20
    const val MAX_PAGE_SIZE = 100
    const val SERVER_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
    const val YEAR_MONTH_DAY_DATE_FORMAT = "yyyy-MM-dd"
    const val US_COUNTRY_CODE = "US"
    const val CACHED_REMOTE_CONFIGS = "CACHED_REMOTE_CONFIGS"
    const val KEY_NOTIFICATION_ID = "KEY_NOTIFICATION_ID"
    const val KEY_NOTIFICATION_ITEM_ID = "item_id"
    const val KEY_NOTIFICATION_LIST_TYPE = "type"
    const val KEY_NOTIFICATION_PRODUCT_ID = "product_id"
    const val KEY_NOTIFICATION_TITLE = "title"
    const val KEY_NOTIFICATION_BODY = "body"
    const val KEY_NOTIFICATION_IMAGE = "image"
    const val KEY_NOTIFICATION_DATA = "KEY_NOTIFICATION_DATA"
    const val ENGLISH = "en"
    const val ARABIC = "ar"
    const val AUTO_COMPLETE_COUNT = 10

    // BASE URLs
    private const val BASE_API_PATH = "api/"
    private const val BASE_SUPPER_COMMERCE_URL = "witheldokan.com/$BASE_API_PATH"
    const val MEDICINA_API_URL = "https://supercommerceapi.medicina.ae/$BASE_API_PATH"
    const val MEDICINA_DEBUG_API_URL = "https://medicinatestapi.witheldokan.com/$BASE_API_PATH"
    const val ALMUJTAMA_API_URL = "https://api.almujtamapharmacy.com/$BASE_API_PATH"
    const val ALMUJTAMA_DEV_API_URL = "https://almujtamatestapi.$BASE_SUPPER_COMMERCE_URL"
    const val NAHDETMISR_DEV_API_URL = "https://nahdetmisrtestapi.$BASE_SUPPER_COMMERCE_URL"
    const val NAHDETMISR_DEV_MULTI_API_URL = "https://nahdetmisrmulticountryapi.$BASE_SUPPER_COMMERCE_URL"
    const val TARSHOUBY_API_URL = "https://api.alabdellatif-tarshouby.com/$BASE_API_PATH"
    const val WALEED_TARSHOUBY_API_URL = "https://eltarshoubi.$BASE_SUPPER_COMMERCE_URL"
    const val SALLY_API_URL = "https://sallyapi.$BASE_SUPPER_COMMERCE_URL"
    const val MASTER_API_URL = "https://masterapi.$BASE_SUPPER_COMMERCE_URL"
}