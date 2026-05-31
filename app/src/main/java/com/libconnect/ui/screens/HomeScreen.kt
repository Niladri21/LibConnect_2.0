package com.libconnect.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libconnect.ui.theme.*

// ── Home Screen ───────────────────────────────────────────────────────────────

@Composable
fun HomeScreen(
    book: LastReadBook = sampleBook,
    feed: List<FeedItem> = sampleFeed
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightSage)
            .systemBarsPadding()
    ) {
        // Header
        LibConnectHeader(userName = "Aritra")

        // Scrollable body — two cards fill 2/3 of remaining height
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top card — last opened file
            LastReadCard(book = book, modifier = Modifier.weight(1.2f))

            // Bottom card — social feed
            SocialFeedCard(items = feed, modifier = Modifier.weight(1f))
        }

        // Bottom nav bar
        LibConnectNavBar()
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
fun LibConnectHeader(userName: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(HeaderBg)
            .padding(start = 24.dp, end = 24.dp, top = 10.dp, bottom = 18.dp)
    ) {
        // Brand row
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text       = "LibConnect",
                color      = BrandText,
                fontSize   = 26.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = (-0.5).sp
            )
            Spacer(Modifier.width(5.dp))
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(BrandDot)
                    .padding(bottom = 2.dp)
                    .align(Alignment.Bottom)
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text       = "Good morning, $userName",
            color      = GreetingText,
            fontSize   = 12.sp,
            fontWeight = FontWeight.Light,
            letterSpacing = 0.04.sp
        )
    }
}

// ── Last Read Card ────────────────────────────────────────────────────────────

@Composable
fun LastReadCard(book: LastReadBook, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(White)
    ) {
        // Card header row
        CardHeaderRow(label = "CONTINUE READING", actionText = "Open")

        // Doc body
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            DocIcon()
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text       = book.title,
                    color      = TextDark,
                    fontSize   = 14.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines   = 1,
                    overflow   = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text       = "${book.author} · ${book.format} · ${book.totalPages} pages",
                    color      = TextMuted,
                    fontSize   = 11.sp,
                    fontWeight = FontWeight.Light
                )
                Spacer(Modifier.height(7.dp))
                // Progress bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(ProgressBg)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(book.progressPercent / 100f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(3.dp))
                            .background(ProgressFill)
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text     = "${book.progressPercent}% complete · ${book.chapter}",
                    color    = TextMuted,
                    fontSize = 10.sp
                )
            }
        }

        // Tags row
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            book.tags.forEachIndexed { i, tag ->
                TagChip(
                    label = tag,
                    bg    = if (i % 2 == 0) LightSage else PaleMint,
                    fg    = if (i % 2 == 0) SageGreen else DeepTeal
                )
            }
        }
    }
}

// ── Social Feed Card ──────────────────────────────────────────────────────────

@Composable
fun SocialFeedCard(items: List<FeedItem>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(White)
    ) {
        CardHeaderRow(label = "SOCIAL FEED", actionText = "See all")

        Column(modifier = Modifier.weight(1f)) {
            items.forEachIndexed { index, item ->
                FeedRow(item = item)
                if (index < items.lastIndex) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(MintWhite)
                    )
                }
            }
        }
    }
}

@Composable
fun FeedRow(item: FeedItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        val (bg, fg) = when (item.initials.first()) {
            'S'  -> AvatarGreenA to AvatarTextA
            'M'  -> AvatarGreenB to AvatarTextB
            else -> AvatarGreenC to AvatarTextC
        }
        // Avatar
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(bg),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text       = item.initials,
                color      = fg,
                fontSize   = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.02.sp
            )
        }

        // Text
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text       = item.name,
                color      = TextDark,
                fontSize   = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(1.dp))
            Text(
                text     = item.text,
                color    = TextMid,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.Light,
                lineHeight = 15.4.sp
            )
        }

        Text(
            text      = item.timeAgo,
            color     = TextMuted,
            fontSize  = 10.sp,
            modifier  = Modifier.padding(top = 2.dp)
        )
    }
}

// ── Bottom Nav Bar ────────────────────────────────────────────────────────────

sealed class NavItem(val label: String) {
    object Home     : NavItem("Home")
    object Library  : NavItem("Library")
    object Social   : NavItem("SM")
    object Profile  : NavItem("Profile")
    object Settings : NavItem("Settings")
}

@Composable
fun LibConnectNavBar(selected: NavItem = NavItem.Home) {
    val items = listOf(
        NavItem.Home,
        NavItem.Library,
        NavItem.Social,
        NavItem.Profile,
        NavItem.Settings
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White)
    ) {
        // Top divider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(NavBarBorder)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            items.forEach { item ->
                val isActive = item == selected
                NavBarItem(item = item, isActive = isActive)
            }
        }

        // Home indicator bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(HomeBar)
            )
        }
    }
}

@Composable
fun NavBarItem(item: NavItem, isActive: Boolean) {
    val textColor = if (isActive) DeepTeal else TextLight

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // Active dot
        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(if (isActive) DeepTeal else Color.Transparent)
        )

        Spacer(Modifier.height(4.dp))

        NavIcon(item = item, tint = if (isActive) DeepTeal else TextLight)

        Spacer(Modifier.height(4.dp))

        Text(
            text       = item.label,
            color      = textColor,
            fontSize   = 9.sp,
            fontWeight = if (isActive) FontWeight.Medium else FontWeight.Normal,
            letterSpacing = 0.04.sp
        )
    }
}

// ── Shared sub-components ─────────────────────────────────────────────────────

@Composable
fun CardHeaderRow(label: String, actionText: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text          = label,
            color         = SageGreen,
            fontSize      = 10.sp,
            fontWeight    = FontWeight.Medium,
            letterSpacing = 0.1.sp
        )
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(LightSage)
                .padding(horizontal = 10.dp, vertical = 3.dp)
        ) {
            Text(
                text       = actionText,
                color      = SageGreen,
                fontSize   = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
    // Divider
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(CardBorder)
    )
}

@Composable
fun DocIcon() {
    Box(
        modifier = Modifier
            .width(42.dp)
            .height(52.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(DocIconBg)
    ) {
        // Fold corner triangle effect using a Box overlay
        Box(
            modifier = Modifier
                .size(12.dp)
                .align(Alignment.TopEnd)
                .background(DocIconFold)
        )
        // Line indicators
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 8.dp, top = 18.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            listOf(22.dp, 16.dp, 20.dp, 13.dp).forEach { w ->
                Box(
                    modifier = Modifier
                        .width(w)
                        .height(2.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(SageGreen)
                )
            }
        }
    }
}

@Composable
fun TagChip(label: String, bg: Color, fg: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .padding(horizontal = 9.dp, vertical = 3.dp)
    ) {
        Text(text = label, color = fg, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}

// ── Placeholder nav icons (vector drawables recommended for production) ────────

@Composable
fun NavIcon(item: NavItem, tint: Color) {
    // These use simple Compose canvas shapes as placeholder icons.
    // In production, replace with Icons from material-icons-extended or your own SVG vectors.
    val iconSize = 20.dp
    when (item) {
        NavItem.Home     -> NavIconText("⌂", tint, iconSize)
        NavItem.Library  -> NavIconText("⊟", tint, iconSize)
        NavItem.Social   -> NavIconText("⊞", tint, iconSize)
        NavItem.Profile  -> NavIconText("◉", tint, iconSize)
        NavItem.Settings -> NavIconText("⚙", tint, iconSize)
    }
}

@Composable
fun NavIconText(symbol: String, tint: Color, size: androidx.compose.ui.unit.Dp) {
    Text(text = symbol, color = tint, fontSize = 18.sp)
}
