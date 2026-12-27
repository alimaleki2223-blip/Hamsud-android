package ir.hamsud.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF167447)
private val Pale = Color(0xFFF3F8F4)
private val Gold = Color(0xFFE2B64B)
private val Ink = Color(0xFF1E2A23)

data class Offer(val title: String, val provider: String, val reward: String, val detail: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HamSoodApp() }
    }
}

@Composable
fun HamSoodApp() {
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Offer?>(null) }

    val offers = listOf(
        Offer("افتتاح حساب و انجام اولین تراکنش", "خدمات مالی", "۷۰٬۰۰۰ تومان", "با ثبت‌نام از طریق لینک هم‌سود و انجام شرایط اعلام‌شده، پاداش آزمایشی دریافت می‌کنی."),
        Offer("ثبت‌نام در یک سرویس آنلاین", "خدمات دیجیتال", "۴۵٬۰۰۰ تومان", "این یک پیشنهاد نمایشی است. شرایط واقعی هر پیشنهاد قبل از شروع نمایش داده می‌شود."),
        Offer("خرید اول از فروشگاه", "خرید آنلاین", "۳۵٬۰۰۰ تومان", "پاداش پس از تأیید انجام شرایط، به کیف پول هم‌سود اضافه می‌شود.")
    )

    MaterialTheme(colorScheme = lightColorScheme(primary = Green, background = Pale)) {
        Scaffold(
            containerColor = Pale,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = tab == 0,
                        onClick = { tab = 0; selected = null },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("خانه") }
                    )
                    NavigationBarItem(
                        selected = tab == 1,
                        onClick = { tab = 1; selected = null },
                        icon = { Text("▣", fontSize = 22.sp) },
                        label = { Text("کیف پول") }
                    )
                    NavigationBarItem(
                        selected = tab == 2,
                        onClick = { tab = 2; selected = null },
                        icon = { Icon(Icons.Default.Menu, null) },
                        label = { Text("سوابق") }
                    )
                    NavigationBarItem(
                        selected = tab == 3,
                        onClick = { tab = 3; selected = null },
                        icon = { Icon(Icons.Default.Person, null) },
                        label = { Text("حساب من") }
                    )
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                if (selected != null) {
                    OfferDetail(selected!!) { selected = null }
                } else when (tab) {
                    0 -> HomeScreen(offers, onSelect = { selected = it })
                    1 -> WalletScreen()
                    2 -> HistoryScreen()
                    else -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun Header(subtitle: String) {
    Column(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp, vertical = 18.dp)) {
        Text("هم‌سود", color = Green, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Color.Gray, fontSize = 13.sp)
    }
}

@Composable
fun HomeScreen(offers: List<Offer>, onSelect: (Offer) -> Unit) {
    Header("از فرصت‌های کوچیک جا نمون!")
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Green), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("با هم‌سود پاداش بگیر", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("فرصت‌ها رو ببین، شرایط رو انجام بده و پاداشت رو دریافت کن.", color = Color.White.copy(alpha = .9f))
                    Spacer(Modifier.height(14.dp))
                    Text("پیشنهادهای فعال", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        items(offers) { offer ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSelect(offer) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(18.dp)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(44.dp).background(Pale, CircleShape), contentAlignment = Alignment.Center) {
                        Text("＋", color = Green, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(offer.title, color = Ink, fontWeight = FontWeight.Bold)
                        Text(offer.provider, color = Color.Gray, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(offer.reward, color = Green, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("مشاهده", color = Color.Gray, fontSize = 11.sp)
                    }
                }
            }
        }
        item { Text("مبالغ و پیشنهادها در این نسخه صرفاً نمایشی هستند.", color = Color.Gray, fontSize = 11.sp) }
    }
}

@Composable
fun OfferDetail(offer: Offer, onBack: () -> Unit) {
    Header("جزئیات فرصت")
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("‹ بازگشت", color = Green, modifier = Modifier.clickable { onBack() })
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text(offer.provider, color = Green, fontSize = 13.sp)
                Text(offer.title, color = Ink, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                Text("پاداش این فرصت", color = Color.Gray)
                Text(offer.reward, color = Green, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(12.dp))
                Text(offer.detail, color = Ink, lineHeight = 24.sp)
            }
        }
        Button(onClick = {}, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Green)) {
            Text("شروع فرصت (نمایشی)")
        }
        Text("این دکمه در نسخه آزمایشی به سرویس بیرونی متصل نیست.", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
fun WalletScreen() {
    Header("کیف پول من")
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = Green), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(22.dp)) {
                Text("موجودی قابل برداشت", color = Color.White.copy(alpha = .85f))
                Text("۱۲۵٬۰۰۰ تومان", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(14.dp))
                Text("در انتظار تأیید: ۴۵٬۰۰۰ تومان", color = Color.White)
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Text("برداشت وجه", fontWeight = FontWeight.Bold, color = Ink)
                Text("در نسخه نهایی، پس از تأیید پاداش و ثبت کارت بانکی به نام خودت فعال می‌شود.", color = Color.Gray)
                Spacer(Modifier.height(10.dp))
                OutlinedButton(onClick = {}, enabled = false) { Text("درخواست برداشت") }
            }
        }
        Text("موجودی‌ها آزمایشی هستند و ارزش مالی واقعی ندارند.", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
fun HistoryScreen() {
    Header("سوابق من")
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        HistoryRow("پاداش ثبت‌نام سرویس آنلاین", "در انتظار بررسی", "+۴۵٬۰۰۰ تومان", Gold)
        HistoryRow("پاداش پیشنهاد فروشگاهی", "تأیید شده", "+۳۵٬۰۰۰ تومان", Green)
        Text("این سوابق نمونه و غیرواقعی هستند.", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
fun HistoryRow(title: String, status: String, amount: String, color: Color) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = Ink)
                Text(status, color = color, fontSize = 12.sp)
            }
            Text(amount, color = Ink, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}

@Composable
fun ProfileScreen() {
    Header("حساب من")
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Text("کاربر مهمان", fontWeight = FontWeight.Bold, color = Ink)
                Text("برای استفاده از امکانات واقعی، ورود با شماره موبایل اضافه خواهد شد.", color = Color.Gray)
            }
        }
        listOf("اطلاعات حساب", "کارت بانکی", "راهنما و پشتیبانی", "قوانین و شرایط").forEach {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Text(it, Modifier.fillMaxWidth().padding(17.dp), color = Ink)
            }
        }
    }
}
