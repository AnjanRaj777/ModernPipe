<h1 align="center"><b>ModernPipe</b></h1>
<h4 align="center">A modern, refreshed Android streaming front-end built on top of <a href="https://github.com/TeamNewPipe/NewPipe">NewPipe</a>.</h4>

<p align="center">
<a href="https://www.gnu.org/licenses/gpl-3.0" alt="License: GPLv3"><img src="https://img.shields.io/badge/License-GPL%20v3-blue.svg"></a>
</p>

<hr>
<p align="center"><a href="#whats-new-in-modernpipe">What's New</a> &bull; <a href="#supported-services">Supported Services</a> &bull; <a href="#features">Features</a> &bull; <a href="#building">Building</a> &bull; <a href="#license">License</a></p>
<hr>

> [!note]
> **ModernPipe** is an unofficial UI-focused modification of [NewPipe](https://newpipe.net). It preserves NewPipe's privacy-first, account-free, Google-Play-Services-free architecture while modernizing the interface and player experience.

## What's New in ModernPipe

- **Modernized App Shell**: Redesigned bottom navigation bar (`yt_bottom_nav_bg.xml`, `yt_bottom_nav_item_active.xml`) and updated color palette (`colors.xml`, `colors_services.xml`).
- **Refreshed Video Player**:
  - Updated player overlay layout (`player.xml`) with top and bottom gradient scrims (`player_top_gradient.xml`, `player_bottom_gradient.xml`).
  - Circle and pill-style player control buttons (`player_circle_button_bg.xml`, `player_pill_button_bg.xml`).
  - Custom seekbar progress and thumb styling (`player_seekbar_progress.xml`, `player_seekbar_thumb.xml`).
  - Enhanced gesture handling and player UI logic (`MainPlayerGestureListener.kt`, `VideoPlayerUi.java`, `Player.java`).
- **Updated Content & Detail Layouts**:
  - Modern pill action buttons and duration badges (`yt_action_pill_bg.xml`, `yt_duration_pill_bg.xml`).
  - Redesigned video detail screen (`fragment_video_detail.xml`), channel header & tabs (`fragment_channel.xml`, `subscription_header.xml`), feed group cards (`feed_group_card_item.xml`), and stream/playlist items (`list_stream_item.xml`, `list_stream_grid_item.xml`, `list_stream_card_item.xml`, `list_playlist_item.xml`, `list_playlist_bookmark_item.xml`).
- **Front-End Documentation**: Includes [FRONTEND_INVENTORY.md](/FRONTEND_INVENTORY.md) mapping all UI screens, layouts, and theme resources.

## Supported Services

Inherited from NewPipe:

* YouTube and YouTube Music
* PeerTube (and its instances)
* Bandcamp
* SoundCloud
* media.ccc.de

## Features

* Watch videos at resolutions up to 4K without needing an account
* Background audio playback & Picture-in-Picture (Popup) mode
* Live streams, subtitles/closed captions, and playback speed/pitch controls
* Local playlists, channel subscriptions, feed groups, and watch history
* Download videos, audio streams, and subtitles
* Privacy-focused: no proprietary Google Play Services or tracking

## Building

Clone this repository and build with Gradle / Android Studio:

```bash
git clone https://github.com/AnjanRaj777/ModernPipe.git
cd ModernPipe
./gradlew assembleDebug
```

## License

[![GNU GPLv3 Image](https://www.gnu.org/graphics/gplv3-127x51.png)](https://www.gnu.org/licenses/gpl-3.0.en.html)

ModernPipe is Free Software based on [NewPipe](https://github.com/TeamNewPipe/NewPipe), licensed under the [GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.en.html) or any later version.
