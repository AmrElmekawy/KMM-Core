package com.superCommerceApp.app

import com.superCommerceCore.R
import dev.icerock.moko.resources.AssetResource
import dev.icerock.moko.resources.ColorResource
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.ResourceContainer
import dev.icerock.moko.resources.ResourcePlatformDetails
import dev.icerock.moko.resources.StringResource
import kotlin.String
import kotlin.collections.List

internal actual object CoreMR {
  private val contentHash: String = "377174344d47de7978bba7b3b48d1531"

  internal actual object strings : ResourceContainer<StringResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails()

    public actual val cancel: StringResource = StringResource(R.string.cancel)

    public actual val confirm: StringResource = StringResource(R.string.confirm)

    public actual val ok: StringResource = StringResource(R.string.ok)

    public actual val session_expired: StringResource = StringResource(R.string.session_expired)

    public actual val your_session_expired_login_again: StringResource =
        StringResource(R.string.your_session_expired_login_again)

    public actual val error: StringResource = StringResource(R.string.error)

    public actual val no_internet_connection_check_connection: StringResource =
        StringResource(R.string.no_internet_connection_check_connection)

    public actual val server_taking_too_long: StringResource =
        StringResource(R.string.server_taking_too_long)

    public actual val something_went_wrong_try_again: StringResource =
        StringResource(R.string.something_went_wrong_try_again)

    public actual val error_occured: StringResource = StringResource(R.string.error_occured)

    public actual val network_available: StringResource = StringResource(R.string.network_available)

    public actual val error_connection: StringResource = StringResource(R.string.error_connection)

    public actual val minimum_allowed_date_is_s: StringResource =
        StringResource(R.string.minimum_allowed_date_is_s)

    public actual val maximum_allowed_date_is_s: StringResource =
        StringResource(R.string.maximum_allowed_date_is_s)

    public actual val minimum_allowed_time_is_s: StringResource =
        StringResource(R.string.minimum_allowed_time_is_s)

    public actual val maximum_allowed_time_is_s: StringResource =
        StringResource(R.string.maximum_allowed_time_is_s)

    public actual val choose_from_library: StringResource =
        StringResource(R.string.choose_from_library)

    public actual val take_photo: StringResource = StringResource(R.string.take_photo)

    public actual val remove_current_photo: StringResource =
        StringResource(R.string.remove_current_photo)

    public actual val something_went_wrong: StringResource =
        StringResource(R.string.something_went_wrong)

    public actual val try_again: StringResource = StringResource(R.string.try_again)

    public actual val no_results: StringResource = StringResource(R.string.no_results)

    public actual val search_here: StringResource = StringResource(R.string.search_here)

    public actual val hi_good_day: StringResource = StringResource(R.string.hi_good_day)

    public actual val toolbar_edit_icon: StringResource = StringResource(R.string.toolbar_edit_icon)

    public actual val oops: StringResource = StringResource(R.string.oops)

    public actual val retry: StringResource = StringResource(R.string.retry)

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
        ResourcePlatformDetails()

    public actual val ic_empty_search_icon: ImageResource =
        ImageResource(R.drawable.ic_empty_search_icon)

    public actual val ic_arrow_back: ImageResource = ImageResource(R.drawable.ic_arrow_back)

    public actual val ic_delete: ImageResource = ImageResource(R.drawable.ic_delete)

    public actual val no_image: ImageResource = ImageResource(R.drawable.no_image)

    public actual val ic_camera: ImageResource = ImageResource(R.drawable.ic_camera)

    public actual val ic_close: ImageResource = ImageResource(R.drawable.ic_close)

    public actual val ic_photo_library: ImageResource = ImageResource(R.drawable.ic_photo_library)

    public actual val ic_default_notifications_icon: ImageResource =
        ImageResource(R.drawable.ic_default_notifications_icon)

    public actual val ic_bottom_sheet_drag: ImageResource =
        ImageResource(R.drawable.ic_bottom_sheet_drag)

    public actual val ic_capture: ImageResource = ImageResource(R.drawable.ic_capture)

    public actual val ic_error: ImageResource = ImageResource(R.drawable.ic_error)

    public actual val img_gray_placeholder: ImageResource =
        ImageResource(R.drawable.img_gray_placeholder)

    public actual val img_white_placeholder: ImageResource =
        ImageResource(R.drawable.img_white_placeholder)

    public actual override fun values(): List<ImageResource> = listOf(ic_empty_search_icon,
        ic_arrow_back, ic_delete, no_image, ic_camera, ic_close, ic_photo_library,
        ic_default_notifications_icon, ic_bottom_sheet_drag, ic_capture, ic_error,
        img_gray_placeholder, img_white_placeholder)
  }

  internal actual object colors : ResourceContainer<ColorResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails()

    public actual val textColor: ColorResource = ColorResource(R.color.textColor)

    public actual val primary: ColorResource = ColorResource(R.color.primary)

    public actual val phone_color: ColorResource = ColorResource(R.color.phone_color)

    public actual val neutral: ColorResource = ColorResource(R.color.neutral)

    public actual val onNeutral: ColorResource = ColorResource(R.color.onNeutral)

    public actual val neutralContainer: ColorResource = ColorResource(R.color.neutralContainer)

    public actual val onNeutralContainer: ColorResource = ColorResource(R.color.onNeutralContainer)

    public actual override fun values(): List<ColorResource> = listOf(textColor, primary,
        phone_color, neutral, onNeutral, neutralContainer, onNeutralContainer)
  }

  internal actual object assets : ResourceContainer<AssetResource> {
    public actual override val __platformDetails: ResourcePlatformDetails =
        ResourcePlatformDetails()

    public actual val loading_indicator_anim_json: AssetResource = AssetResource(path =
        "loading_indicator_anim.json")

    public actual override fun values(): List<AssetResource> = listOf(loading_indicator_anim_json)
  }
}
