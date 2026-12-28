package ir.hamsud.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF167447)
private val LightGreen = Color(0xFFEAF5EE)
private val Gold = Color(0xFFE2B64B)
private val Background = Color(0xFFF7F9F7)
private val Dark = Color(0xFF202820)

private val Vazirmatn = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal)
)

private fun appTypography(): Typography {
    val base = Typography()
    return base.copy(
        displayLarge = base.displayLarge.copy(fontFamily = Vazirmatn),
        displayMedium = base.displayMedium.copy(fontFamily = Vazirmatn),
        displaySmall = base.displaySmall.copy(fontFamily = Vazirmatn),
        headlineLarge = base.headlineLarge.copy(fontFamily = Vazirmatn),
        headlineMedium = base.headlineMedium.copy(fontFamily = Vazirmatn),
        headlineSmall = base.headlineSmall.copy(fontFamily = Vazirmatn),
        titleLarge = base.titleLarge.copy(fontFamily = Vazirmatn),
        titleMedium = base.titleMedium.copy(fontFamily = Vazirmatn),
        titleSmall = base.titleSmall.copy(fontFamily = Vazirmatn),
        bodyLarge = base.bodyLarge.copy(fontFamily = Vazirmatn),
        bodyMedium = base.bodyMedium.copy(fontFamily = Vazirmatn),
        bodySmall = base.bodySmall.copy(fontFamily = Vazirmatn),
        labelLarge = base.labelLarge.copy(fontFamily = Vazirmatn),
        labelMedium = base.labelMedium.copy(fontFamily = Vazirmatn),
        labelSmall = base.labelSmall.copy(fontFamily = Vazirmatn)
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(
                LocalLayoutDirection provides LayoutDirection.Rtl
            ) {
                MaterialTheme(
                    colorScheme = lightColorScheme(
                        primary = Green,
                        secondary = Gold,
                        background = Background
                    ),
                    typography = appTypography()
                ) {
                    HamsudApp()
                }
            }
        }
    }
}

@Composable
fun HamsudApp() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val tabs = listOf(
                    "خانه" to "⌂",
                    "فرصت‌ها" to "🎁",
                    "کیف پول" to "💳",
                    "سوابق" to "📋",
                    "پروفایل" to "👤"
                )

                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Text(item.second, fontSize = 21.sp) },
                        label = { Text(item.first, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Green,
                            selectedTextColor = Green,
                            indicatorColor = LightGreen
                        )
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> OffersScreen()
                2 -> WalletScreen()
                3 -> HistoryScreen()
                4 -> ProfileScreen()
            }
        }
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                "هم‌سود",
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Green
            )
            Text(
                "از فرصت‌های کوچیک جا نمون!",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        Box(
            modifier = Modifier
                .size(45.dp)
                .background(LightGreen, RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("👛", fontSize = 25.sp)
        }
    }
}

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 20.dp)
    ) {
        item { Header() }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Green)
            ) {
                Column(Modifier.padding(22.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "موجودی قابل برداشت",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                        Text("💰", fontSize = 28.sp)
                    }

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "۲۵۰,۰۰۰ تومان",
                        color = Color.White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        "این مبلغ صرفاً نمونه نمایشی است",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 11.sp
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "فرصت‌های پیشنهادی",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Dark
                )
                Text("مشاهده همه ←", color = Green, fontSize = 12.sp)
            }
        }

        item {
            OfferCard(
                "🛍️", "پیشنهاد خرید و ثبت‌نام",
                "با انجام مراحل ساده، پاداش بگیر",
                "۷۰,۰۰۰ تومان", Color(0xFFFFF3DF)
            )
        }

        item {
            OfferCard(
                "📱", "عضویت در سرویس جدید",
                "یک فرصت تازه برای دریافت پاداش",
                "۵۰,۰۰۰ تومان", Color(0xFFE8F1FF)
            )
        }

        item {
            OfferCard(
                "🎁", "فرصت ویژه هم‌سود",
                "پیشنهادهای جذاب را از دست نده",
                "۸۰,۰۰۰ تومان", Color(0xFFF5EAFE)
            )
        }

        item {
            Spacer(Modifier.height(12.dp))
            Text(
                "هم‌سود؛ فرصت‌های کوچک، پاداش‌های واقعی",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                color = Green,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun OfferCard(
    emoji: String,
    title: String,
    description: String,
    reward: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 7.dp)
            .clickable { },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .background(color, RoundedCornerShape(17.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 32.sp)
            }

            Spacer(Modifier.width(13.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Dark
                )
                Spacer(Modifier.height(5.dp))
                Text(description, fontSize = 11.sp, color = Color.Gray)
                Spacer(Modifier.height(8.dp))
                Text(
                    "پاداش: $reward",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )
            }

            Text("‹", fontSize = 25.sp, color = Green)
        }
    }
}

@Composable
fun PageTitle(title: String, subtitle: String) {
    Column(Modifier.padding(20.dp)) {
        Text(
            title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Green
        )
        Spacer(Modifier.height(6.dp))
        Text(subtitle, fontSize = 13.sp, color = Color.Gray)
    }
}

@Composable
fun WalletScreen() {
    Column(Modifier.fillMaxSize()) {
        PageTitle("کیف پول من", "مدیریت موجودی و پاداش‌ها")

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Green)
        ) {
            Column(Modifier.padding(24.dp)) {
                Text("موجودی قابل برداشت", color = Color.White)
                Spacer(Modifier.height(12.dp))
                Text(
                    "۲۵۰,۰۰۰ تومان",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "موجودی نمایشی نسخه آزمایشی",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 11.sp
                )
            }
        }

        InfoCard("⏳", "پاداش‌های در انتظار", "۱۲۰,۰۰۰ تومان")
        InfoCard("✅", "پاداش‌های تأییدشده", "۲۵۰,۰۰۰ تومان")
        InfoCard("💸", "مجموع برداشت‌ها", "۰ تومان")
    }
}

@Composable
fun HistoryScreen() {
    Column(Modifier.fillMaxSize()) {
        PageTitle("سوابق من", "وضعیت فعالیت‌ها و پاداش‌ها")
        InfoCard("🛍️", "فعالیت خرید و ثبت‌نام", "در انتظار بررسی")
        InfoCard("🎁", "پاداش نمونه", "تأییدشده")
        InfoCard("💳", "درخواست برداشت", "هنوز ثبت نشده")
    }
}

@Composable
fun ProfileScreen() {
    Column(Modifier.fillMaxSize()) {
        PageTitle("پروفایل من", "اطلاعات حساب کاربری")
        InfoCard("👤", "اطلاعات شخصی", "مدیریت حساب")
        InfoCard("📞", "شماره موبایل", "در نسخه واقعی تکمیل می‌شود")
        InfoCard("🛟", "پشتیبانی", "ارتباط با هم‌سود")
        InfoCard("⚙️", "تنظیمات", "تنظیمات برنامه")
    }
}

@Composable
fun OffersScreen() {
    Column(Modifier.fillMaxSize()) {
        PageTitle("فرصت‌های هم‌سود", "پیشنهادهای موجود را بررسی کن")

        OfferCard(
            "🛍️", "پیشنهاد خرید و ثبت‌نام",
            "انجام مراحل ساده", "۷۰,۰۰۰ تومان",
            Color(0xFFFFF3DF)
        )

        OfferCard(
            "📱", "عضویت در سرویس جدید",
            "فرصت دریافت پاداش", "۵۰,۰۰۰ تومان",
            Color(0xFFE8F1FF)
        )

        OfferCard(
            "🎁", "فرصت ویژه",
            "پیشنهاد جدید", "۸۰,۰۰۰ تومان",
            Color(0xFFF5EAFE)
        )
    }
}

@Composable
fun InfoCard(
    emoji: String,
    title: String,
    detail: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 7.dp),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 26.sp)
            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Dark
                )
                Spacer(Modifier.height(5.dp))
                Text(detail, fontSize = 12.sp, color = Green)
            }
        }
    }
}
