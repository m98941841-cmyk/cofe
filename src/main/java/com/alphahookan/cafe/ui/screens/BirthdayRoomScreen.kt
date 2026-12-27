package com.alphahookan.cafe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphahookan.cafe.model.BirthdayRoomBooking
import com.alphahookan.cafe.ui.components.formatPrice
import com.alphahookan.cafe.ui.theme.*

@Composable
fun BirthdayRoomScreen(
    bookings: List<BirthdayRoomBooking>,
    onSubmitBirthdayBooking: (
        name: String, phone: String, date: String, time: String, guests: Int,
        decoration: String, cake: Boolean, music: Boolean, desc: String
    ) -> Unit
) {
    var nameText by remember { mutableStateOf("") }
    var phoneText by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf("پایان همین هفته") }
    var timeSlotText by remember { mutableStateOf("ساعت ۱۹:۰۰ الی ۲۲:۰۰") }
    var guestsCount by remember { mutableStateOf(10) }

    var selectedDecoration by remember { mutableStateOf("بادکنک‌آرایی و دیزاین طلایی-مشکی VIP") }
    var includesCake by remember { mutableStateOf(true) }
    var includesMusic by remember { mutableStateOf(true) }
    var specialDescText by remember { mutableStateOf("") }

    val decorationOptions = listOf(
        "بادکنک‌آرایی و دیزاین طلایی-مشکی VIP",
        "شمع‌آرایی رمانتیک & گل‌آرایی",
        "تم اختصاصی سفارش مشتری"
    )

    val timeSlots = listOf(
        "ساعت ۱۶:۰۰ الی ۱۹:۰۰",
        "ساعت ۱۹:۰۰ الی ۲۲:۰۰",
        "ساعت ۲۲:۰۰ الی ۱ بامداد"
    )

    val basePrice: Long = 1500000
    val cakePrice: Long = if (includesCake) 400000 else 0
    val musicPrice: Long = if (includesMusic) 350000 else 0
    val totalPrice = basePrice + cakePrice + musicPrice

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Birthday Banner
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, CardBorderGold, RoundedCornerShape(18.dp))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(" 🥳 🎂 ", fontSize = 24.sp)
                        Text(
                            text = "اتاق تولد & مراسم VIP کافه آلفا",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = HookanGold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "برگزاری جشن‌های خاطره‌انگیز در اتاق اختصاصی دیزاین‌شده با جدیدترین تم‌ها، سیستم صوتی، نورپردازی مدرن و پذیرایی ویژه.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        textAlign = TextAlign.End,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // Birthday Reservation Form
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
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "تنظیمات و رزرو سالن تولد",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = HookanGold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )

                    // Customer Name
                    OutlinedTextField(
                        value = nameText,
                        onValueChange = { nameText = it },
                        label = { Text("نام رزروکننده") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = HookanGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HookanGold,
                            unfocusedBorderColor = CardBorderGold,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Phone
                    OutlinedTextField(
                        value = phoneText,
                        onValueChange = { phoneText = it },
                        label = { Text("شماره همراه") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = HookanGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HookanGold,
                            unfocusedBorderColor = CardBorderGold,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Date & Time
                    OutlinedTextField(
                        value = dateText,
                        onValueChange = { dateText = it },
                        label = { Text("تاریخ برگزاری مراسم") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HookanGold,
                            unfocusedBorderColor = CardBorderGold,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Time Slot
                    Column(horizontalAlignment = Alignment.End) {
                        Text("سانس زمانی اختصاصی:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            timeSlots.forEach { slot ->
                                FilterChip(
                                    selected = timeSlotText == slot,
                                    onClick = { timeSlotText = slot },
                                    label = { Text(slot, fontSize = 10.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HookanGold,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }
                    }

                    // Decoration Selector
                    Column(horizontalAlignment = Alignment.End) {
                        Text("دیزاین و تم اتاق تولد:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        decorationOptions.forEach { style ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedDecoration = style },
                                horizontalArrangement = Arrangement.End
                            ) {
                                Text(style, color = TextPrimary, fontSize = 12.sp)
                                RadioButton(
                                    selected = selectedDecoration == style,
                                    onClick = { selectedDecoration = style },
                                    colors = RadioButtonDefaults.colors(selectedColor = HookanGold)
                                )
                            }
                        }
                    }

                    // Add-ons Checkboxes
                    Text("خدمات و گزینه‌های سفارشی:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = includesCake,
                            onCheckedChange = { includesCake = it },
                            colors = CheckboxDefaults.colors(checkedColor = HookanGold, checkmarkColor = Color.Black)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("کیک سفارشی آلفا (+۴۰۰,۰۰۰)", color = TextPrimary, fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.Cake, contentDescription = null, tint = HookanGold)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = includesMusic,
                            onCheckedChange = { includesMusic = it },
                            colors = CheckboxDefaults.colors(checkedColor = HookanGold, checkmarkColor = Color.Black)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("اجرای موزیک زنده / دی‌جی اختصاصی (+۳۵۰,۰۰۰)", color = TextPrimary, fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.MusicNote, contentDescription = null, tint = HookanGold)
                        }
                    }

                    // Special Notes
                    OutlinedTextField(
                        value = specialDescText,
                        onValueChange = { specialDescText = it },
                        label = { Text("توضیحات یا درخواست سورپرایز ویژه") },
                        placeholder = { Text("مثلاً: پخش کلیپ سوپرایز، نام متولد...") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HookanGold,
                            unfocusedBorderColor = CardBorderGold,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Total Calculation Banner
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            formatPrice(totalPrice),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = TextGold
                        )
                        Text("برآورد برچسب هزینه ورودی:", color = TextSecondary, fontSize = 12.sp)
                    }

                    // Submit Button
                    Button(
                        onClick = {
                            if (nameText.isNotBlank() && phoneText.isNotBlank()) {
                                onSubmitBirthdayBooking(
                                    nameText, phoneText, dateText, timeSlotText,
                                    guestsCount, selectedDecoration, includesCake, includesMusic, specialDescText
                                )
                            }
                        },
                        enabled = nameText.isNotBlank() && phoneText.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HookanGold,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Text("ثبت رزرو اختصاصی سالن تولد 🥳", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // List of Existing Birthday Bookings
        if (bookings.isNotEmpty()) {
            item {
                Text(
                    text = "رزروهای اتاق تولد شما 🎂",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HookanGold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
            }

            items(bookings) { bth ->
                BirthdayBookingCardItem(booking = bth)
            }
        }
    }
}

@Composable
fun BirthdayBookingCardItem(booking: BirthdayRoomBooking) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorderGold, RoundedCornerShape(14.dp))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = HookanGold.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        booking.status,
                        color = HookanGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    "کد رزرو: ${booking.id}",
                    style = MaterialTheme.typography.titleSmall,
                    color = HookanGold,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("متقاضی: ${booking.customerName} (${booking.phoneNumber})", color = TextPrimary)
            Text("دیزاین: ${booking.decorationStyle}", color = TextSecondary, fontSize = 12.sp)
            Text("زمان برگزاری: ${booking.dateStr} - ${booking.timeStr}", color = HookanAmber, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
