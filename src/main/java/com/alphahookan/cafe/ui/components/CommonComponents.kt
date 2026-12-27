package com.alphahookan.cafe.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphahookan.cafe.model.MenuItem
import com.alphahookan.cafe.ui.theme.*
import java.text.DecimalFormat

sealed class NavDestination(val route: String, val titleFa: String, val icon: ImageVector) {
    object Home : NavDestination("home", "صفحه اصلی", Icons.Default.Home)
    object Menu : NavDestination("menu", "منوی کافه", Icons.Default.RestaurantMenu)
    object Cart : NavDestination("cart", "سبد خرید", Icons.Default.ShoppingCart)
    object Gallery : NavDestination("gallery", "گالری کافه", Icons.Default.PhotoLibrary)
    object CommunityChat : NavDestination("community_chat", "چت اعضا", Icons.Default.Chat)
    object ManagerChat : NavDestination("manager_chat", "گفتگو با مدیر", Icons.Default.SupportAgent)
    object TableBooking : NavDestination("table", "رزرو میز", Icons.Default.EventSeat)
    object BirthdayRoom : NavDestination("birthday", "اتاق تولد", Icons.Default.Cake)
    object OrderTracker : NavDestination("tracker", "پیگیری پیک", Icons.Default.DeliveryDining)
}

fun formatPrice(amountTomans: Long): String {
    val formatter = DecimalFormat("#,###")
    return "${formatter.format(amountTomans)} تومان"
}

@Composable
fun HookanTopHeader(
    activeOrderCount: Int = 0,
    cartItemCount: Int = 0,
    onCartClick: () -> Unit,
    onTrackerClick: () -> Unit,
    onManagerChatClick: () -> Unit
) {
    Surface(
        color = DarkSurface,
        shadowElevation = 8.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = CardBorderGold)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Action Icons (Cart, Tracker, Manager Chat)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                // Manager Chat Button
                IconButton(
                    onClick = onManagerChatClick,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(DarkSurfaceVariant)
                ) {
                    Icon(
                        imageVector = Icons.Default.SupportAgent,
                        contentDescription = "چت با مدیر (آقای حسین سیاهی)",
                        tint = HookanGold
                    )
                }

                // Cart Icon with Badge
                BadgedBox(
                    badge = {
                        if (cartItemCount > 0) {
                            Badge(
                                containerColor = HookanGold,
                                contentColor = Color.Black
                            ) {
                                Text(cartItemCount.toString(), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                ) {
                    IconButton(
                        onClick = onCartClick,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(DarkSurfaceVariant)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "سبد خرید",
                            tint = HookanGold
                        )
                    }
                }

                // Delivery Status Icon
                BadgedBox(
                    badge = {
                        if (activeOrderCount > 0) {
                            Badge(containerColor = SuccessGreen) {
                                Text("۱", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                ) {
                    IconButton(
                        onClick = onTrackerClick,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(DarkSurfaceVariant)
                    ) {
                        Icon(
                            imageVector = Icons.Default.DeliveryDining,
                            contentDescription = "پیگیری سفارش",
                            tint = if (activeOrderCount > 0) SuccessGreen else TextSecondary
                        )
                    }
                }
            }

            // Title and Management Info
            Column(horizontalAlignment = Alignment.End) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = " 👑 ", fontSize = 14.sp)
                    Text(
                        text = "کافه آلفا هوکان",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = HookanGold
                    )
                }
                Text(
                    text = "مدیریت: جناب آقای حسین سیاهی",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

@Composable
fun HookanBottomNavBar(
    currentRoute: String,
    cartBadgeCount: Int,
    onNavigate: (NavDestination) -> Unit
) {
    val items = listOf(
        NavDestination.Home,
        NavDestination.Menu,
        NavDestination.Gallery,
        NavDestination.CommunityChat,
        NavDestination.ManagerChat,
        NavDestination.Cart,
        NavDestination.TableBooking,
        NavDestination.BirthdayRoom,
        NavDestination.OrderTracker
    )

    NavigationBar(
        containerColor = DarkSurface,
        contentColor = HookanGold,
        tonalElevation = 8.dp,
        modifier = Modifier.border(width = 0.5.dp, color = CardBorderGold)
    ) {
        val scrollState = rememberScrollState()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { dest ->
                val selected = currentRoute == dest.route
                NavigationBarItem(
                    selected = selected,
                    onClick = { onNavigate(dest) },
                    icon = {
                        if (dest == NavDestination.Cart && cartBadgeCount > 0) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = HookanGold,
                                        contentColor = Color.Black
                                    ) {
                                        Text(cartBadgeCount.toString())
                                    }
                                }
                            ) {
                                Icon(dest.icon, contentDescription = dest.titleFa)
                            }
                        } else {
                            Icon(dest.icon, contentDescription = dest.titleFa)
                        }
                    },
                    label = {
                        Text(
                            text = dest.titleFa,
                            fontSize = 9.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = HookanGold,
                        indicatorColor = HookanGold,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    ),
                    modifier = Modifier.width(72.dp)
                )
            }
        }
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    onAddToCart: (MenuItem) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .border(1.dp, CardBorderGold, RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Add Button and Price
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onAddToCart(item) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HookanGold,
                        contentColor = Color.Black
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "افزودن",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("افزودن", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }

                Text(
                    text = formatPrice(item.priceTomans),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextGold
                )
            }

            // Item Details
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End
                    ) {
                        if (item.isPopular) {
                            Surface(
                                color = HookanCopper,
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.padding(end = 6.dp)
                            ) {
                                Text(
                                    text = "محبوب 🔥",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            textAlign = TextAlign.End
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        textAlign = TextAlign.End,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "⏱️ آماده‌سازی: ${item.prepTimeMinutes} دقیقه",
                        style = MaterialTheme.typography.labelSmall,
                        color = HookanAmber,
                        textAlign = TextAlign.End
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                // Emoji Avatar Container
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(DarkSurface)
                        .border(1.dp, HookanGold.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.emojiIcon,
                        fontSize = 28.sp
                    )
                }
            }
        }
    }
}
