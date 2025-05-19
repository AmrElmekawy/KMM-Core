package com.superCommerceCore.util

class BaseUrlHelper {

    companion object {

        fun getBaseUrl(flavor: String): String {

            return when (flavor) {
                "alsadhan" -> SADHAN_BASE_URL
                "dokan" -> DOKAN_BASE_URL
                "nabda" -> NABDA_BASE_URL
                "tarshouby" -> ALTARSHOUBY_BASE_URL
                "alaml" -> ALAML_BASE_URL
                else -> SPAR_BASE_URL
            }
        }

        //Tarshouby
        const val ALTARSHOUBY_BASE_URL = "https://api.alabdellatif-tarshouby.com/api/"
        const val ALTARSHOUBY_REFERER_URL = "https://alabdellatif-tarshouby.com/"

        //doss
        const val DOSS_BASE_URL = "https://api.doss-online.com/api/"
        const val DOSS_REFERER_URL = "https://doss-online.com/"

        //nabda
        const val NABDA_BASE_URL = "https://api.nabdaonline.com/api/"
        const val NABDA_REFERER_URL = "https://nabdaonline.com/"

        //alaml
        const val ALAML_BASE_URL = "https://masterapi.witheldokan.com/api/"
        const val ALAML_REFERER_URL = "https://alamalpharmacies.witheldokan.com/"

        //khalil
        const val KHALIL_BASE_URL = "https://masterapi.witheldokan.com/api/"
        const val KHALIL_REFERER_URL = "https://khalilpharmacy.com/"

        //balbid
        const val BALBID_BASE_URL = "https://balbid-storeapi.witheldokan.com/api/"
        const val BALBID_REFERER_URL = "https://balbid-store.witheldokan.com/"

        //Sadhan
        const val SADHAN_BASE_URL = "https://sadhanmarketapi.witheldokan.com/api/"
        const val SADHAN_REFERER_URL = "https://sadhanmarket.witheldokan.com/"

        //SPAR
        const val SPAR_BASE_URL = "https://sparmarketapi.witheldokan.com/api/"
        const val SPAR_REFERER_URL = "https://sparmarket.witheldokan.com/"

        //Dokan
        const val DOKAN_BASE_URL = "https://hotfixapi.el-dokan.com/api/"
        const val DOKAN_REFERER_URL = "https://hotfix.el-dokan.com/"

    }
}