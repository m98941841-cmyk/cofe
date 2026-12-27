package com.alphahookan.cafe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventSeat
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
import com.alphahookan.cafe.model.TableBooking
import com.alphahookan.cafe.ui.theme.*

@Composable
fun TableBookingScreen(
    bookings: List<TableBooking>,
    onSubmitBooking: (name: String, phone: String, guests: Int, date: String, time: String, area: String) -> Unit
) {
    var nameText by remember { mutableStateOf("") }
    var phoneText by remember { mutableStateOf("") }
    var guestsCount by remember { mutableStateOf(2) }
    var selectedDate by remember { mutableStateOf("امشب (امروز)") }
    var selectedTime by remember { mutableStateOf("ساعت ۲۰:۰۰") }
    var selectedArea by remember { mutableStateOf("سالن اصلی VIP") }

    val dateOptions = listOf("امشب (امروز)", "فردا شب", "دو روز آینده")
    val timeOptions = listOf("ساعت ۱۸:۰۰", "ساعت ۲۰:۰۰", "ساعت ۲۱:۳۰", "ساعت ۲۳:۰۰")
    val areaOptions = listOf("سالن اصلی VIP", "تراس & فضای باز", "بخش دنج رمانتیک")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Banner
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
                    horizontalAlignment = Alignment.End
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(" 🍽️ ", fontSize = 24.sp)
                        Text(
                            text = "رزرو آنلاین میز کافه آلفا هوکان",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = HookanGold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "میز دلخواه خود را در سالن، تراس یا بخش VIP قبل از حضور به صورت تضمینی رزرو کنید.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        textAlign = TextAlign.End
                    )
                }
            }
        }

        // Registration Form Card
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
                        text = "فرم درخواست رزرو میز",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = HookanGold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )

                    // Name
                    OutlinedTextField(
                        value = nameText,
                        onValueChange = { nameText = it },
                        label = { Text("نام و نام خانوادگی") },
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
                        label = { Text("شماره همراه جهت تایید SMS") },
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

                    // Guest Count Selector
                    Column(horizontalAlignment = Alignment.End) {
                        Text("تعداد نفرات: $guestsCount نفر", color = TextPrimary, fontWeight = FontWeight.Bold)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 6.dp)
                        ) {
                            (1..6).forEach { count ->
                                FilterChip(
                                    selected = guestsCount == count,
                                    onClick = { guestsCount = count },
                                    label = { Text("$count نفر") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HookanGold,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }
                    }

                    // Seating Area Selector
                    Column(horizontalAlignment = Alignment.End) {
                        Text("موقعیت میز:", color = TextPrimary, fontWeight = FontWeight.Bold)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 6.dp)
                        ) {
                            areaOptions.forEach { area ->
                                FilterChip(
                                    selected = selectedArea == area,
                                    onClick = { selectedArea = area },
                                    label = { Text(area) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HookanGold,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }
                    }

                    // Date & Time Selectors
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                            Text("تاریخ:", fontSize = 12.sp, color = TextSecondary)
                            dateOptions.forEach { date ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.clickable { selectedDate = date }
                                ) {
                                    Text(date, fontSize = 12.sp, color = TextPrimary)
                                    RadioButton(
                                        selected = selectedDate == date,
                                        onClick = { selectedDate = date },
                                        colors = RadioButtonDefaults.colors(selectedColor = HookanGold)
                                    )
                                }
                            }
                        }

                        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                            Text("زمان:", fontSize = 12.sp, color = TextSecondary)
                            timeOptions.forEach { time ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.clickable { selectedTime = time }
                                ) {
                                    Text(time, fontSize = 12.sp, color = TextPrimary)
                                    RadioButton(
                                        selected = selectedTime == time,
                                        onClick = { selectedTime = time },
                                        colors = RadioButtonDefaults.colors(selectedColor = HookanGold)
                                    )
                                }
                            }
                        }
                    }

                    // Submit Button
                    Button(
                        onClick = {
                            if (nameText.isNotBlank() && phoneText.isNotBlank()) {
                                onSubmitBooking(nameText, phoneText, guestsCount, selectedDate, selectedTime, selectedArea)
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
                            .height(48.dp)
                    ) {
                        Text("ثبت و رزرو نهایی میز 🍽️", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // List of Existing Bookings
        if (bookings.isNotEmpty()) {
            item {
                Text(
                    text = "رزروهای فعال شما 📋",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HookanGold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
            }

            items(bookings) { booking ->
                BookingCardItem(booking = booking)
            }
        }
    }
}

@Composable
fun BookingCardItem(booking: TableBooking) {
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
                    color = SuccessGreen.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        booking.status,
                        color = SuccessGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    "کد پیگیری: ${booking.id}",
                    style = MaterialTheme.typography.titleSmall,
                    color = HookanGold,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("متقاضی: ${booking.customerName} (${booking.phoneNumber})", color = TextPrimary)
            Text("تعداد نفرات: ${booking.guestsCount} نفر | موقعیت: ${booking.area}", color = TextSecondary, fontSize = 12.sp)
            Text("زمان: ${booking.dateStr} - ${booking.timeStr}", color = HookanAmber, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
