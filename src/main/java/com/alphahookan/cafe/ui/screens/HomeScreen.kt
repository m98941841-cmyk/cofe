package com.alphahookan.cafe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphahookan.cafe.model.CafeManagementInfo
import com.alphahookan.cafe.model.MenuItem
import com.alphahookan.cafe.ui.components.MenuItemCard
import com.alphahookan.cafe.ui.components.NavDestination
import com.alphahookan.cafe.ui.components.formatPrice
import com.alphahookan.cafe.ui.theme.*

@Composable
fun HomeScreen(
    popularItems: List<MenuItem>,
    onAddToCart: (MenuItem) -> Unit,
    onNavigate: (NavDestination) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Hero Luxury Banner
        item {
            HeroBanner(onNavigate = onNavigate)
        }

        // Management Card Banner (Mr. Hossein Siyahi)
        item {
            Spacer(modifier = Modifier.height(12.dp))
            ManagementBanner(onNavigate = onNavigate)
        }

        // Quick Shortcuts Section
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "دسترسی سریع & امکانات 🚀",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = HookanGold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                textAlign = TextAlign.End
            )
            Spacer(modifier = Modifier.height(10.dp))
            QuickShortcutsGrid(onNavigate = onNavigate)
        }

        // Popular Items Horizontal Section
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { onNavigate(NavDestination.Menu) }) {
                    Text("مشاهده همه منو ➔", color = HookanAmber, fontSize = 12.sp)
                }
                Text(
                    text = "پیشنهادهای ویژه آلفا ⭐",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HookanGold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(popularItems) { item ->
                    PopularItemCard(item = item, onAddToCart = onAddToCart)
                }
            }
        }

        // All Popular Vertical Items
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "پرطرفدارترین‌های این هفته 🔥",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = HookanGold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                textAlign = TextAlign.End
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(popularItems) { item ->
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                MenuItemCard(item = item, onAddToCart = onAddToCart)
            }
        }

        // VIP Features Footer Card
        item {
            Spacer(modifier = Modifier.height(20.dp))
            VipFeaturesBanner()
        }
    }
}

@Composable
fun HeroBanner(onNavigate: (NavDestination) -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .border(width = 1.dp, color = CardBorderGold, shape = RoundedCornerShape(20.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            DarkSurfaceVariant,
                            DarkSurface,
                            DarkBackground
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.End) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = HookanGold,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "ALPHA HOOKAN",
                            color = Color.Black,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = "کافه آلفا هوکان ✨",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = HookanGold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "تجربه‌ای ماندگار و لوکس از نوشیدنی‌های تخصصی، بار سرد لاکچری، قلیان‌های VIP و اتاق اختصاصی تولد در محیطی فوق‌العاده شیک.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.End,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onNavigate(NavDestination.Gallery) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurfaceVariant,
                            contentColor = HookanGold
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, HookanGold, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("گالری عکس کافه 📸", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }

                    Button(
                        onClick = { onNavigate(NavDestination.Menu) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HookanGold,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("منوی آنلاین ☕", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ManagementBanner(onNavigate: (NavDestination) -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(width = 1.dp, color = HookanGold, shape = RoundedCornerShape(16.dp))
            .clickable { onNavigate(NavDestination.ManagerChat) }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { onNavigate(NavDestination.ManagerChat) }) {
                    Text("چت مستقیم با مدیر ➔", color = HookanGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = CafeManagementInfo.MANAGER_NAME,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = HookanGold
                    )
                    Text(
                        text = CafeManagementInfo.MANAGER_TITLE,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = CafeManagementInfo.MANAGER_MESSAGE,
                style = MaterialTheme.typography.bodySmall,
                color = TextPrimary,
                textAlign = TextAlign.End,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun QuickShortcutsGrid(onNavigate: (NavDestination) -> Unit) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ShortcutCard(
                title = "گالری عکس کافه",
                subtitle = "دموی محیط سالن و تراس",
                emoji = "📸",
                icon = Icons.Default.PhotoLibrary,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(NavDestination.Gallery) }
            )
            ShortcutCard(
                title = "چت‌روم اعضا",
                subtitle = "گفتگو و تبادل نظر مشتریان",
                emoji = "💬",
                icon = Icons.Default.Chat,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(NavDestination.CommunityChat) }
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ShortcutCard(
                title = "رزرو میز سالن/تراس",
                subtitle = "انتخاب موقعیت دلخواه",
                emoji = "🍽️",
                icon = Icons.Default.EventSeat,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(NavDestination.TableBooking) }
            )
            ShortcutCard(
                title = "اتاق تولد VIP",
                subtitle = "با خدمات دیزاین و تم",
                emoji = "🥳",
                icon = Icons.Default.Cake,
                modifier = Modifier.weight(1f),
                onClick = { onNavigate(NavDestination.BirthdayRoom) }
            )
        }
    }
}

@Composable
fun ShortcutCard(
    title: String,
    subtitle: String,
    emoji: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .border(1.dp, CardBorderGold, RoundedCornerShape(14.dp))
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textAlign = TextAlign.End
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    textAlign = TextAlign.End
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(DarkSurfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 20.sp)
            }
        }
    }
}

@Composable
fun PopularItemCard(
    item: MenuItem,
    onAddToCart: (MenuItem) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .width(170.dp)
            .border(1.dp, CardBorderGold, RoundedCornerShape(16.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.End
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkSurface),
                contentAlignment = Alignment.Center
            ) {
                Text(item.emojiIcon, fontSize = 42.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                maxLines = 1,
                textAlign = TextAlign.End
            )

            Text(
                text = formatPrice(item.priceTomans),
                style = MaterialTheme.typography.bodyMedium,
                color = TextGold,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { onAddToCart(item) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = HookanGold,
                    contentColor = Color.Black
                ),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("افزودن به سبد", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun VipFeaturesBanner() {
    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(1.dp, CardBorderGold, RoundedCornerShape(16.dp))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "امکانات و مزیای کافه آلفا هوکان 🌟",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = HookanGold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                VipFeatureBadge(icon = "📶", title = "وای‌فای رایگان")
                VipFeatureBadge(icon = "🅿️", title = "پارکینگ اختصاصی")
                VipFeatureBadge(icon = "🎵", title = "موسیقی زنده")
                VipFeatureBadge(icon = "💨", title = "سرویس VIP قلیان")
            }
        }
    }
}

@Composable
fun VipFeatureBadge(icon: String, title: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 22.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Text(title, fontSize = 10.sp, color = TextSecondary)
    }
}
