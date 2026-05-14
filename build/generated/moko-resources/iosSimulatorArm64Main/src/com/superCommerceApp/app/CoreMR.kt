package com.superCommerceApp.app

import dev.icerock.moko.resources.AssetResource
import dev.icerock.moko.resources.ColorResource
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.ResourceContainer
import dev.icerock.moko.resources.ResourcePlatformDetails
import dev.icerock.moko.resources.StringResource
import dev.icerock.moko.resources.utils.loadableBundle
import kotlin.String
import kotlin.collections.List
import platform.Foundation.NSBundle

internal actual object CoreMR {
  private val contentHash: String = "377174344d47de7978bba7b3b48d1531"

  private val bundle: NSBundle by lazy { NSBundle.loadableBundle("com.superCommerceApp.app.main") }

  internal actual object strings : ResourceContainer<StringResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails(bundle)

    public actual val cancel: StringResource = StringResource(resourceId = "cancel", bundle =
        __platformDetails.nsBundle)

    public actual val confirm: StringResource = StringResource(resourceId = "confirm", bundle =
        __platformDetails.nsBundle)

    public actual val ok: StringResource = StringResource(resourceId = "ok", bundle =
        __platformDetails.nsBundle)

    public actual val session_expired: StringResource = StringResource(resourceId =
        "session_expired", bundle = __platformDetails.nsBundle)

    public actual val your_session_expired_login_again: StringResource = StringResource(resourceId =
        "your_session_expired_login_again", bundle = __platformDetails.nsBundle)

    public actual val error: StringResource = StringResource(resourceId = "error", bundle =
        __platformDetails.nsBundle)

    public actual val no_internet_connection_check_connection: StringResource =
        StringResource(resourceId = "no_internet_connection_check_connection", bundle =
        __platformDetails.nsBundle)

    public actual val server_taking_too_long: StringResource = StringResource(resourceId =
        "server_taking_too_long", bundle = __platformDetails.nsBundle)

    public actual val something_went_wrong_try_again: StringResource = StringResource(resourceId =
        "something_went_wrong_try_again", bundle = __platformDetails.nsBundle)

    public actual val error_occured: StringResource = StringResource(resourceId = "error_occured",
        bundle = __platformDetails.nsBundle)

    public actual val network_available: StringResource = StringResource(resourceId =
        "network_available", bundle = __platformDetails.nsBundle)

    public actual val error_connection: StringResource = StringResource(resourceId =
        "error_connection", bundle = __platformDetails.nsBundle)

    public actual val minimum_allowed_date_is_s: StringResource = StringResource(resourceId =
        "minimum_allowed_date_is_s", bundle = __platformDetails.nsBundle)

    public actual val maximum_allowed_date_is_s: StringResource = StringResource(resourceId =
        "maximum_allowed_date_is_s", bundle = __platformDetails.nsBundle)

    public actual val minimum_allowed_time_is_s: StringResource = StringResource(resourceId =
        "minimum_allowed_time_is_s", bundle = __platformDetails.nsBundle)

    public actual val maximum_allowed_time_is_s: StringResource = StringResource(resourceId =
        "maximum_allowed_time_is_s", bundle = __platformDetails.nsBundle)

    public actual val choose_from_library: StringResource = StringResource(resourceId =
        "choose_from_library", bundle = __platformDetails.nsBundle)

    public actual val take_photo: StringResource = StringResource(resourceId = "take_photo", bundle
        = __platformDetails.nsBundle)

    public actual val remove_current_photo: StringResource = StringResource(resourceId =
        "remove_current_photo", bundle = __platformDetails.nsBundle)

    public actual val something_went_wrong: StringResource = StringResource(resourceId =
        "something_went_wrong", bundle = __platformDetails.nsBundle)

    public actual val try_again: StringResource = StringResource(resourceId = "try_again", bundle =
        __platformDetails.nsBundle)

    public actual val no_results: StringResource = StringResource(resourceId = "no_results", bundle
        = __platformDetails.nsBundle)

    public actual val search_here: StringResource = StringResource(resourceId = "search_here",
        bundle = __platformDetails.nsBundle)

    public actual val hi_good_day: StringResource = StringResource(resourceId = "hi_good_day",
        bundle = __platformDetails.nsBundle)

    public actual val toolbar_edit_icon: StringResource = StringResource(resourceId =
        "toolbar_edit_icon", bundle = __platformDetails.nsBundle)

    public actual val oops: StringResource = StringResource(resourceId = "oops", bundle =
        __platformDetails.nsBundle)

    public actual val retry: StringResource = StringResource(resourceId = "retry", bundle =
        __platformDetails.nsBundle)

    public actual override fun values(): List<StringResource> = listOf(cancel, confirm, ok,
        session_expired, your_session_expired_login_again, error,
        no_internet_connection_check_connection, server_taking_too_long,
        something_went_wrong_try_again, error_occured, network_available, error_connection,
        minimum_allowed_date_is_s, maximum_allowed_date_is_s, minimum_allowed_time_is_s,
        maximum_allowed_time_is_s, choose_from_library, take_photo, remove_current_photo,
        something_went_wrong, try_again, no_results, search_here, hi_good_day, toolbar_edit_icon,
        oops, retry)
  }

  internal actual object images : ResourceContainer<ImageResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails(bundle)

    public actual val ic_empty_search_icon: ImageResource = ImageResource(assetImageName =
        "ic_empty_search_icon", bundle = __platformDetails.nsBundle)

    public actual val ic_arrow_back: ImageResource = ImageResource(assetImageName = "ic_arrow_back",
        bundle = __platformDetails.nsBundle)

    public actual val ic_delete: ImageResource = ImageResource(assetImageName = "ic_delete", bundle
        = __platformDetails.nsBundle)

    public actual val no_image: ImageResource = ImageResource(assetImageName = "no_image", bundle =
        __platformDetails.nsBundle)

    public actual val ic_camera: ImageResource = ImageResource(assetImageName = "ic_camera", bundle
        = __platformDetails.nsBundle)

    public actual val ic_close: ImageResource = ImageResource(assetImageName = "ic_close", bundle =
        __platformDetails.nsBundle)

    public actual val ic_photo_library: ImageResource = ImageResource(assetImageName =
        "ic_photo_library", bundle = __platformDetails.nsBundle)

    public actual val ic_default_notifications_icon: ImageResource = ImageResource(assetImageName =
        "ic_default_notifications_icon", bundle = __platformDetails.nsBundle)

    public actual val ic_bottom_sheet_drag: ImageResource = ImageResource(assetImageName =
        "ic_bottom_sheet_drag", bundle = __platformDetails.nsBundle)

    public actual val ic_capture: ImageResource = ImageResource(assetImageName = "ic_capture",
        bundle = __platformDetails.nsBundle)

    public actual val ic_error: ImageResource = ImageResource(assetImageName = "ic_error", bundle =
        __platformDetails.nsBundle)

    public actual val img_gray_placeholder: ImageResource = ImageResource(assetImageName =
        "img_gray_placeholder", bundle = __platformDetails.nsBundle)

    public actual val img_white_placeholder: ImageResource = ImageResource(assetImageName =
        "img_white_placeholder", bundle = __platformDetails.nsBundle)

    public actual override fun values(): List<ImageResource> = listOf(ic_empty_search_icon,
        ic_arrow_back, ic_delete, no_image, ic_camera, ic_close, ic_photo_library,
        ic_default_notifications_icon, ic_bottom_sheet_drag, ic_capture, ic_error,
        img_gray_placeholder, img_white_placeholder)
  }

  internal actual object colors : ResourceContainer<ColorResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails(bundle)

    public actual val textColor: ColorResource = ColorResource(name = "textColor", bundle =
        __platformDetails.nsBundle)

    public actual val primary: ColorResource = ColorResource(name = "primary", bundle =
        __platformDetails.nsBundle)

    public actual val phone_color: ColorResource = ColorResource(name = "phone_color", bundle =
        __platformDetails.nsBundle)

    public actual val neutral: ColorResource = ColorResource(name = "neutral", bundle =
        __platformDetails.nsBundle)

    public actual val onNeutral: ColorResource = ColorResource(name = "onNeutral", bundle =
        __platformDetails.nsBundle)

    public actual val neutralContainer: ColorResource = ColorResource(name = "neutralContainer",
        bundle = __platformDetails.nsBundle)

    public actual val onNeutralContainer: ColorResource = ColorResource(name = "onNeutralContainer",
        bundle = __platformDetails.nsBundle)

    public actual override fun values(): List<ColorResource> = listOf(textColor, primary,
        phone_color, neutral, onNeutral, neutralContainer, onNeutralContainer)
  }

  internal actual object assets : ResourceContainer<AssetResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails(bundle)

    public actual val loading_indicator_anim_json: AssetResource = AssetResource(originalPath =
        "loading_indicator_anim.json", fileName = "loading_indicator_anim", extension = "json",
        bundle = __platformDetails.nsBundle)

    public actual override fun values(): List<AssetResource> = listOf(loading_indicator_anim_json)
  }
}
