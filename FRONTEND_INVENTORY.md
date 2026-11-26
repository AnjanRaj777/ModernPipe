# NewPipe Front-End & Functions Inventory

Reference list of NewPipe's front-end components, layouts, and functions in `app/src/main/` and `shared/src/commonMain/`.

---

## 1. App Shell & Navigation
- **Main Activity**: `app/src/main/java/org/schabi/newpipe/MainActivity.java`
  - Layouts: `activity_main.xml`, `drawer_layout.xml`, `drawer_header.xml`, `toolbar_layout.xml`, `toolbar_search_layout.xml`
  - Features: Top app bar, slide-out navigation drawer, service switcher, search bar, and main fragment host.
- **Main Tabs Container**: `app/src/main/java/org/schabi/newpipe/fragments/MainFragment.java`
  - Layout: `fragment_main.xml`
  - Features: Top `TabLayout` + swipeable `ViewPager` hosting user-configured home tabs (`TabsManager`, `TabsJsonHelper`, `ChooseTabsFragment`).
- **Routing & Error Activities**:
  - `RouterActivity.java` (handles external URLs/intents)
  - `ErrorActivity.kt` (`activity_error.xml`)
  - `ReCaptchaActivity.java` (`activity_recaptcha.xml`)
  - `PanicResponderActivity.java`, `ExitActivity.kt`

---

## 2. Home, Feeds & Library Functions
- **What's New (Subscriptions Feed)**: `local/feed/FeedFragment.kt` (`fragment_feed.xml`)
  - Feed group chips & headers: `feed_group_card_item.xml`, `feed_group_card_grid_item.xml`, `feed_group_add_new_item.xml`, `feed_group_add_new_grid_item.xml`, `feed_group_reorder_item.xml`, `feed_item_carousel.xml`.
- **Kiosk / Trending / Live**: `fragments/list/kiosk/DefaultKioskFragment.java`, `KioskFragment.java` (`fragment_kiosk.xml`).
- **Subscriptions & Import**:
  - `local/subscription/SubscriptionFragment.kt` (`fragment_subscription.xml`, `subscription_header.xml`, `subscription_groups_header.xml`, `list_empty_view_subscriptions.xml`)
  - `local/subscription/SubscriptionsImportFragment.java` (`fragment_import.xml`)
- **Bookmarks & Local Playlists**:
  - `local/bookmark/BookmarkFragment.java` (`fragment_bookmarks.xml`)
  - `local/playlist/LocalPlaylistFragment.java` (`local_playlist_header.xml`, `playlist_control.xml`)
- **Watch History & Statistics**:
  - `local/history/StatisticsPlaylistFragment.java` (`statistic_playlist_control.xml`)

---

## 3. Search
- **Search Screen**: `fragments/list/search/SearchFragment.java`
  - Layouts: `fragment_search.xml`, `toolbar_search_layout.xml`, `item_search_suggestion.xml`
  - Features: Search input, search history/suggestions, content-type filters, and search results list.

---

## 4. Video Detail, Comments & Player
- **Video Detail Screen**: `fragments/detail/VideoDetailFragment.java` (`fragment_video_detail.xml`)
  - Features: Draggable/collapsible player sheet, title/channel info, action bar (Subscribe, Playlist, Download, Share, Background, Popup), and nested tabs:
    - **Description & Chapters**: `fragments/detail/DescriptionFragment.java`, `BaseDescriptionFragment.java` (`fragment_description.xml`, `item_metadata.xml`, `item_metadata_tags.xml`, `item_stream_segment.xml`).
    - **Comments & Replies**: `fragments/list/comments/CommentsFragment.java`, `CommentRepliesFragment.java` (`fragment_comments.xml`, `list_comment_item.xml`, `comment_replies_header.xml`).
    - **Related Videos**: `fragments/list/videos/RelatedItemsFragment.java` (`fragment_related_items.xml`, `related_items_header.xml`).
- **Video / Popup / Background Player**:
  - `player/ui/VideoPlayerUi.java`, `MainPlayerUi.java`, `PopupPlayerUi.java`
  - `player/gesture/BasePlayerGestureListener.kt`, `MainPlayerGestureListener.kt`, `PopupPlayerGestureListener.kt`
  - Layouts: `player.xml`, `player_fast_seek_overlay.xml`, `player_fast_seek_seconds_view.xml`, `player_popup_close_overlay.xml`
- **Play Queue**: `player/PlayQueueActivity.java` (`activity_player_queue_control.xml`, `play_queue_item.xml`).

---

## 5. Channel & Remote Playlist Pages
- **Channel Pages**: `fragments/list/channel/ChannelFragment.java`, `ChannelTabFragment.java`, `ChannelAboutFragment.java` (`fragment_channel.xml`, `fragment_channel_tab.xml`, `fragment_channel_videos.xml`).
- **Remote Playlists**: `fragments/list/playlist/PlaylistFragment.java` (`fragment_playlist.xml`, `playlist_header.xml`).

---

## 6. Reusable List & Card Components (`app/src/main/res/layout/`)
- **Video / Stream Items**:
  - `list_stream_item.xml`, `list_stream_grid_item.xml`, `list_stream_card_item.xml`, `list_stream_mini_item.xml`
  - `list_stream_playlist_item.xml`, `list_stream_playlist_grid_item.xml`, `list_stream_playlist_card_item.xml`
- **Channel Items**:
  - `list_channel_item.xml`, `list_channel_grid_item.xml`, `list_channel_card_item.xml`, `list_channel_mini_item.xml`
- **Playlist Items**:
  - `list_playlist_item.xml`, `list_playlist_grid_item.xml`, `list_playlist_card_item.xml`, `list_playlist_bookmark_item.xml`, `list_playlist_mini_item.xml`
- **Common List States**:
  - `list_empty_view.xml`, `error_panel.xml`, `pignate_footer.xml`, `chip.xml`

---

## 7. Downloads
- **Download Manager**: `download/DownloadActivity.java` (`activity_downloader.xml`, `missions.xml`, `missions_header.xml`, `mission_item.xml`, `mission_item_linear.xml`).
- **Download Dialog**: `download_dialog.xml`, `download_loading_dialog.xml`, `stream_quality_item.xml`.

---

## 8. Settings & About (Hybrid XML + Jetpack Compose)
- **Settings Host & Search**: `settings/SettingsActivity.java` (`settings_layout.xml`), `settings/preferencesearch/PreferenceSearchFragment.java` (`settings_preferencesearch_fragment.xml`, `settings_preferencesearch_list_item_result.xml`).
- **XML Preference Fragments**: `MainSettingsFragment`, `AppearanceSettingsFragment`, `ContentSettingsFragment`, `VideoAudioSettingsFragment`, `DownloadSettingsFragment`, `HistorySettingsFragment`, `ExoPlayerSettingsFragment`, `BackupRestoreSettingsFragment`, `UpdateSettingsFragment`, `DebugSettingsFragment`, `NotificationSettingsFragment`, `NotificationsSettingsFragment`, `PlayerNotificationSettingsFragment`, `NotificationModeConfigFragment`.
- **Jetpack Compose Material 3 Screens** (`shared/src/commonMain/kotlin/net/newpipe/app/`):
  - `screen/settings/*SettingsScreen.kt` (SettingsHome, Appearance, Content, VideoAudio, Player, Download, History, Notification, ChannelNotification, PlayerNotification, BackupRestore, Update, Debug)
  - `screen/about/AboutScreen.kt`, `AboutPage.kt`, `LicensePage.kt`, `LicenseDialog.kt`
  - Shared composables: `TopAppBar.kt`, `PreferenceRow.kt`, `SwitchPreference.kt`, `ListPreference.kt`, `MultiSelectListPreference.kt`, `EditTextPreference.kt`, `PreferenceCategoryTitle.kt`, `LibraryListItem.kt`, `LinkListItem.kt`
  - Compose Theme: `theme/Theme.kt`, `theme/Color.kt`, `theme/ServiceTheme.kt`, `theme/Dimens.kt`

---

## 9. Global Themes, Styles & Dialogs (`app/src/main/res/`)
- **Values**: `values/styles.xml`, `values/styles_misc.xml`, `values/styles_services.xml`, `values/colors.xml`, `values/colors_services.xml`, `values/dimens.xml`, `values/attrs.xml`.
- **Dialogs & Pickers**: `dialog_playlists.xml`, `dialog_playback_parameter.xml`, `dialog_feed_group_create.xml`, `dialog_feed_group_reorder.xml`, `dialog_edit_text.xml`, `dialog_title.xml`, `single_choice_dialog_view.xml`, `picker_icon_item.xml`, `picker_subscription_item.xml`, `select_channel_fragment.xml`, `select_feed_group_fragment.xml`, `select_kiosk_fragment.xml`, `select_playlist_fragment.xml`.
