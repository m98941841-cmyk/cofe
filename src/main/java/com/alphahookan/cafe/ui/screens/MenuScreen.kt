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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphahookan.cafe.model.CategoryType
import com.alphahookan.cafe.model.MenuItem
import com.alphahookan.cafe.ui.components.MenuItemCard
import com.alphahookan.cafe.ui.theme.*

@Composable
fun MenuScreen(
    menuItems: List<MenuItem>,
    selectedCategory: CategoryType?,
    searchQuery: String,
    onSelectCategory: (CategoryType?) -> Unit,
    onUpdateSearchQuery: (String) -> Unit,
    onAddToCart: (MenuItem) -> Unit
) {
    val filteredItems = menuItems.filter { item ->
        val matchesCategory = selectedCategory == null || item.category == selectedCategory
        val matchesSearch = searchQuery.isBlank() ||
                item.name.contains(searchQuery, ignoreCase = true) ||
                item.description.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Search Bar Section
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onUpdateSearchQuery,
            placeholder = {
                Text(
                    "جستجو در منو (قهوه، ماکتیل، قلیان، دسر...)",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            },
            trailingIcon = {
                Icon(Icons.Default.Search, contentDescription = "جستجو", tint = HookanGold)
            },
            leadingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onUpdateSearchQuery("") }) {
                        Icon(Icons.Default.Close, contentDescription = "پاکسازی", tint = TextSecondary)
                    }
                }
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = HookanGold,
                unfocusedBorderColor = CardBorderGold,
                focusedContainerColor = DarkSurface,
                unfocusedContainerColor = DarkSurface,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        )

        // Category Horizontal Tabs
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            // "All" tab
            item {
                CategoryChip(
                    title = "همه آیتم‌ها 🍽️",
                    isSelected = selectedCategory == null,
                    onClick = { onSelectCategory(null) }
                )
            }

            items(CategoryType.values()) { category ->
                CategoryChip(
                    title = "${category.titleFa} ${category.iconEmoji}",
                    isSelected = selectedCategory == category,
                    onClick = { onSelectCategory(category) }
                )
            }
        }

        // Section Title & Items Count
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredItems.size} آیتم موجود",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )

            Text(
                text = selectedCategory?.titleFa ?: "منوی کامل کافه آلفا هوکان",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = HookanGold
            )
        }

        // Menu Items List
        if (filteredItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔍", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "آیتمی با این مشخصات یافت نشد!",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        "لطفاً عبارات دیگری را جستجو کنید.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredItems) { item ->
                    MenuItemCard(item = item, onAddToCart = onAddToCart)
                }
            }
        }
    }
}

@Composable
fun CategoryChip(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        color = if (isSelected) HookanGold else DarkSurface,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .border(
                width = 1.dp,
                color = if (isSelected) HookanGold else CardBorderGold,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
    ) {
        Text(
            text = title,
            color = if (isSelected) Color.Black else TextPrimary,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}
