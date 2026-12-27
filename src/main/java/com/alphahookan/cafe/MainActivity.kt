package com.alphahookan.cafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alphahookan.cafe.ui.components.*
import com.alphahookan.cafe.ui.screens.*
import com.alphahookan.cafe.ui.theme.AlphaHookanTheme
import com.alphahookan.cafe.ui.theme.DarkBackground
import com.alphahookan.cafe.ui.theme.HookanGold
import com.alphahookan.cafe.viewmodel.CafeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AlphaHookanTheme {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen(
    viewModel: CafeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: NavDestination.Home.route

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.userNotificationMessage) {
        uiState.userNotificationMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.dismissNotification()
        }
    }

    Scaffold(
        topBar = {
            HookanTopHeader(
                activeOrderCount = if (uiState.activeOrder != null) 1 else 0,
                cartItemCount = uiState.cartItems.sumOf { it.quantity },
                onCartClick = { navController.navigate(NavDestination.Cart.route) },
                onTrackerClick = { navController.navigate(NavDestination.OrderTracker.route) },
                onManagerChatClick = { navController.navigate(NavDestination.ManagerChat.route) }
            )
        },
        bottomBar = {
            HookanBottomNavBar(
                currentRoute = currentRoute,
                cartBadgeCount = uiState.cartItems.sumOf { it.quantity },
                onNavigate = { dest ->
                    navController.navigate(dest.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = HookanGold,
                    contentColor = Color.Black
                )
            }
        },
        containerColor = DarkBackground
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = NavDestination.Home.route,
                modifier = Modifier.fillMaxSize()
            ) {
                composable(NavDestination.Home.route) {
                    HomeScreen(
                        popularItems = uiState.menuItems.filter { it.isPopular },
                        onAddToCart = { item -> viewModel.addToCart(item) },
                        onNavigate = { dest -> navController.navigate(dest.route) }
                    )
                }

                composable(NavDestination.Menu.route) {
                    MenuScreen(
                        menuItems = uiState.menuItems,
                        selectedCategory = uiState.selectedCategory,
                        searchQuery = uiState.searchQuery,
                        onSelectCategory = { cat -> viewModel.selectCategory(cat) },
                        onUpdateSearchQuery = { query -> viewModel.updateSearchQuery(query) },
                        onAddToCart = { item -> viewModel.addToCart(item) }
                    )
                }

                composable(NavDestination.Cart.route) {
                    CartScreen(
                        cartItems = uiState.cartItems,
                        selectedDeliveryType = uiState.selectedDeliveryType,
                        onAddToCart = { item -> viewModel.addToCart(item) },
                        onRemoveFromCart = { item -> viewModel.removeFromCart(item) },
                        onSetDeliveryType = { type -> viewModel.setDeliveryType(type) },
                        onSubmitOrder = { addressOrTable ->
                            viewModel.submitOrder(addressOrTable)
                            navController.navigate(NavDestination.OrderTracker.route)
                        },
                        onNavigateToMenu = { navController.navigate(NavDestination.Menu.route) }
                    )
                }

                composable(NavDestination.Gallery.route) {
                    GalleryScreen(galleryItems = uiState.galleryItems)
                }

                composable(NavDestination.CommunityChat.route) {
                    CommunityChatScreen(
                        messages = uiState.communityMessages,
                        onSendMessage = { text -> viewModel.sendCommunityMessage(text) }
                    )
                }

                composable(NavDestination.ManagerChat.route) {
                    ManagerChatScreen(
                        messages = uiState.managerMessages,
                        onSendMessage = { text -> viewModel.sendManagerMessage(text) }
                    )
                }

                composable(NavDestination.TableBooking.route) {
                    TableBookingScreen(
                        bookings = uiState.tableBookings,
                        onSubmitBooking = { name, phone, guests, date, time, area ->
                            viewModel.addTableBooking(name, phone, guests, date, time, area)
                        }
                    )
                }

                composable(NavDestination.BirthdayRoom.route) {
                    BirthdayRoomScreen(
                        bookings = uiState.birthdayBookings,
                        onSubmitBirthdayBooking = { name, phone, date, time, guests, dec, cake, music, desc ->
                            viewModel.addBirthdayBooking(name, phone, date, time, guests, dec, cake, music, desc)
                        }
                    )
                }

                composable(NavDestination.OrderTracker.route) {
                    OrderTrackerScreen(
                        activeOrder = uiState.activeOrder,
                        onAdvanceStatus = { viewModel.advanceOrderStatus() },
                        onNavigateToMenu = { navController.navigate(NavDestination.Menu.route) }
                    )
                }
            }
        }
    }
}
