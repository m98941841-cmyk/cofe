package com.alphahookan.cafe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphahookan.cafe.model.ActiveOrder
import com.alphahookan.cafe.model.OrderStatus
import com.alphahookan.cafe.ui.components.formatPrice
import com.alphahookan.cafe.ui.theme.*

@Composable
fun OrderTrackerScreen(
    activeOrder: ActiveOrder?,
    onAdvanceStatus: () -> Unit,
    onNavigateToMenu: () -> Unit
) {
    if (activeOrder == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.DeliveryDining,
                    contentDescription = null,
                    tint = HookanGold,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "در حال حاضر سفارش فعالی ندارید!",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "به محض ثبت سفارش آنلاین، مراحل آماده‌سازی و ارسال پیک در این صفحه نمایش داده می‌شود.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = onNavigateToMenu,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HookanGold,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("سفارش از منوی آنلاین", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onAdvanceStatus,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(DarkSurfaceVariant)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "بروزرسانی وضعیت",
                            tint = HookanGold
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "پیگیری آنلاین پیک & سفارش 🛵",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = HookanGold
                        )
                        Text(
                            text = "کد پیگیری: ${activeOrder.orderId}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary
                        )
                    }
                }
            }

            // Timeline Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CardBorderGold, RoundedCornerShape(16.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "تایم‌لاین زنده وضعیت ارسال",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = HookanGold,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.End
                        )

                        // Progress Indicator
                        LinearProgressIndicator(
                            progress = { activeOrder.status.progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = HookanGold,
                            trackColor = DarkSurfaceVariant,
                        )

                        // Timeline Steps
                        OrderStatus.values().forEach { status ->
                            val isCompleted = status.ordinal <= activeOrder.status.ordinal
                            val isCurrent = status == activeOrder.status

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    color = when {
                                        isCurrent -> HookanGold
                                        isCompleted -> SuccessGreen
                                        else -> DarkSurfaceVariant
                                    },
                                    shape = CircleShape,
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        if (isCompleted) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = Color.Black,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else {
                                            Text(
                                                text = (status.ordinal + 1).toString(),
                                                color = TextSecondary,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }

                                Column(
                                    horizontalAlignment = Alignment.End,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(end = 12.dp)
                                ) {
                                    Text(
                                        text = "${status.iconEmoji} ${status.titleFa}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isCurrent) FontWeight.Black else FontWeight.Normal,
                                        color = if (isCurrent) HookanGold else if (isCompleted) TextPrimary else TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Order Details Summary Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CardBorderGold, RoundedCornerShape(16.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "مشخصات تحویل & فاکتور",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = HookanGold
                        )

                        Divider(color = CardBorderGold.copy(alpha = 0.5f))

                        Text("شیوه تحویل: ${activeOrder.deliveryType.titleFa}", color = TextPrimary)
                        Text("محل تحویل: ${activeOrder.addressOrTable}", color = TextSecondary, fontSize = 12.sp)
                        Text("زمان تخمینی: حدود ${activeOrder.estimatedMinutes} دقیقه", color = HookanAmber, fontSize = 12.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(formatPrice(activeOrder.grandTotalTomans), color = TextGold, fontWeight = FontWeight.Bold)
                            Text("مبلغ کل:", color = TextPrimary)
                        }
                    }
                }
            }

            // Simulation Action Button
            item {
                OutlinedButton(
                    onClick = onAdvanceStatus,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = HookanGold),
                    border = ButtonDrawColorBorder(HookanGold),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("شبیه‌سازی پیشرفت پیک به مرحله بعد 🛵", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun ButtonDrawColorBorder(color: Color) = androidx.compose.foundation.BorderStroke(1.dp, color)
