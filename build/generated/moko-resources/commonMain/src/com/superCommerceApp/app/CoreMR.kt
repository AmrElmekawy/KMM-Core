package com.superCommerceApp.app

import dev.icerock.moko.resources.AssetResource
import dev.icerock.moko.resources.ColorResource
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.ResourceContainer
import dev.icerock.moko.resources.ResourcePlatformDetails
import dev.icerock.moko.resources.StringResource
import kotlin.collections.List

internal expect object CoreMR {
  internal object strings : ResourceContainer<StringResource> {
    public override val __platformDetails: ResourcePlatformDetails

    public val cancel: StringResource

    public val confirm: StringResource

    public val ok: StringResource

    public val session_expired: StringResource

    public val your_session_expired_login_again: StringResource

    public val error: StringResource

    public val no_internet_connection_check_connection: StringResource

    public val server_taking_too_long: StringResource

    public val something_went_wrong_try_again: StringResource

    public val error_occured: StringResource

    public val network_available: StringResource

    public val error_connection: StringResource

    public val minimum_allowed_date_is_s: StringResource

    public val maximum_allowed_date_is_s: StringResource

    public val minimum_allowed_time_is_s: StringResource

    public val maximum_allowed_time_is_s: StringResource

    public val choose_from_library: StringResource

    public val take_photo: StringResource

    public val remove_current_photo: StringResource

    public val something_went_wrong: StringResource

    public val try_again: StringResource

    public val no_results: StringResource

    public val search_here: StringResource

    public val hi_good_day: StringResource

    public val toolbar_edit_icon: StringResource

    public val oops: StringResource

    public val retry: StringResource

    public override fun values(): List<StringResource>
  }

  internal object images : ResourceContainer<ImageResource> {
    public override val __platformDetails: ResourcePlatformDetails

    public val ic_empty_search_icon: ImageResource

    public val ic_arrow_back: ImageResource

    public val ic_delete: ImageResource

    public val no_image: ImageResource

    public val ic_camera: ImageResource

    public val ic_close: ImageResource

    public val ic_photo_library: ImageResource

    public val ic_default_notifications_icon: ImageResource

    public val ic_bottom_sheet_drag: ImageResource

    public val ic_capture: ImageResource

    public val ic_error: ImageResource

    public val img_gray_placeholder: ImageResource

    public val img_white_placeholder: ImageResource

    public override fun values(): List<ImageResource>
  }

  internal object colors : ResourceContainer<ColorResource> {
    public override val __platformDetails: ResourcePlatformDetails

    public val textColor: ColorResource

    public val primary: ColorResource

    public val phone_color: ColorResource

    public val neutral: ColorResource

    public val onNeutral: ColorResource

    public val neutralContainer: ColorResource

    public val onNeutralContainer: ColorResource

    public override fun values(): List<ColorResource>
  }

  internal object assets : ResourceContainer<AssetResource> {
    public override val __platformDetails: ResourcePlatformDetails

    public val loading_indicator_anim_json: AssetResource

    public override fun values(): List<AssetResource>
  }
}
