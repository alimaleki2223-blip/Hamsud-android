package ir.hamsud.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF167447)
private val GreenDark = Color(0xFF105A37)
private val LightGreen = Color(0xFFEAF5EE)
private val Gold = Color(0xFFE2B64B)
private val Background = Color(0xFFF7F9F7)
private val Dark = Color(0xFF202820)
private val Muted = Color(0xFF788078)
private val Vazirmatn = FontFamily(Font(R.font.vazirmatn_regular, FontWeight.Normal))

private fun appTypography(): Typography {
    val b = Typography()
    return b.copy(
        displayLarge = b.displayLarge.copy(fontFamily = Vazirmatn),
        displayMedium = b.displayMedium.copy(fontFamily = Vazirmatn),
        displaySmall = b.displaySmall.copy(fontFamily = Vazirmatn),
        headlineLarge = b.headlineLarge.copy(fontFamily = Vazirmatn),
        headlineMedium = b.headlineMedium.copy(fontFamily = Vazirmatn),
        headlineSmall = b.headlineSmall.copy(fontFamily = Vazirmatn),
        titleLarge = b.titleLarge.copy(fontFamily = Vazirmatn),
        titleMedium = b.titleMedium.copy(fontFamily = Vazirmatn),
        titleSmall = b.titleSmall.copy(fontFamily = Vazirmatn),
        bodyLarge = b.bodyLarge.copy(fontFamily = Vazirmatn),
        bodyMedium = b.bodyMedium.copy(fontFamily = Vazirmatn),
        bodySmall = b.bodySmall.copy(fontFamily = Vazirmatn),
        labelLarge = b.labelLarge.copy(fontFamily = Vazirmatn),
        labelMedium = b.labelMedium.copy(fontFamily = Vazirmatn),
        labelSmall = b.labelSmall.copy(fontFamily = Vazirmatn)
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                MaterialTheme(
                    colorScheme = lightColorScheme(
                        primary = Green,
                        onPrimary = Color.White,
                        secondary = Gold,
                        background = Background,
                        surface = Color.White,
                        onSurface = Dark
                    ),
                    typography = appTypography()
                ) { HamsudApp() }
            }
        }
    }
}

private data class Opportunity(
    val id: Int,
    val icon: String,
    val title: String,
    val category: String,
    val reward: Int,
    val time: String,
    val description: String,
    val kind: String,
    val steps: List<String>
)

private data class ActivityRecord(val title: String, val amount: String, val status: String, val date: String)
private data class Notice(val title: String, val body: String, val date: String, val read: Boolean = false)

@Composable
fun HamsudApp() {
    var loggedIn by remember { mutableStateOf(false) }
    var phone by remember { mutableStateOf("") }
    var otpStage by remember { mutableStateOf(false) }
    var otp by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf(0) }
    var page by remember { mutableStateOf("main") }
    var selectedOpportunity by remember { mutableStateOf<Opportunity?>(null) }
    var walletBalance by remember { mutableIntStateOf(250000) }
    var pendingBalance by remember { mutableIntStateOf(120000) }
    var reservedBalance by remember { mutableIntStateOf(0) }
    var totalWithdrawn by remember { mutableIntStateOf(0) }
    var pushEnabled by remember { mutableStateOf(true) }
    var showDemoMessage by remember { mutableStateOf(false) }
    var demoMessage by remember { mutableStateOf("") }
    var searchText by remember { mutableStateOf("") }
    var offerSort by remember { mutableStateOf("جدیدترین") }
    var offerCategory by remember { mutableStateOf("همه دسته‌ها") }
    var historyFilter by remember { mutableStateOf("همه") }
    var dateFilter by remember { mutableStateOf("همه موارد") }
    var withdrawalAmount by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var ticketText by remember { mutableStateOf("") }
    var ticketCategory by remember { mutableStateOf("حساب کاربری") }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showWithdrawDialog by remember { mutableStateOf(false) }
    var showTicketDialog by remember { mutableStateOf(false) }
    var showFaqDialog by remember { mutableStateOf(false) }
    var showNotifications by remember { mutableStateOf(false) }

    val opportunities = remember {
        listOf(
            Opportunity(1, "📱", "ثبت‌نام در سرویس جدید", "ثبت‌نام در سرویس‌ها", 70000, "حدود ۵ دقیقه", "با ثبت‌نام در سرویس معرفی‌شده و تکمیل مراحل لازم، امکان دریافت پاداش فراهم می‌شود.", "ویژه", listOf("راهنمای فرصت را مطالعه کن.", "با انتخاب ادامه، به سرویس مقصد هدایت می‌شوی.", "اطلاعات لازم را مستقیماً در سرویس مقصد وارد کن.", "ثبت‌نام از طریق گزارش معتبر بررسی می‌شود.")),
            Opportunity(2, "🎯", "انجام مأموریت ساده", "مأموریت و فعالیت", 50000, "حدود ۳ دقیقه", "یک فعالیت مشخص را طبق راهنما انجام بده و منتظر بررسی مدیریت بمان.", "زمان‌دار · ۲ روز باقی‌مانده", listOf("شرح مأموریت را بخوان.", "مراحل را به‌ترتیب انجام بده.", "در صورت نیاز مدرک خواسته‌شده را ارسال کن.", "نتیجه بررسی در سوابق نمایش داده می‌شود.")),
            Opportunity(3, "🤝", "معرفی مشتری جدید", "معرفی و جذب مشتری", 80000, "حدود ۱۰ دقیقه", "با معرفی مشتری واجد شرایط به سرویس همکار، پس از تأیید گزارش، پاداش دریافت می‌کنی.", "ظرفیت محدود · ۱۲ مورد", listOf("شرایط مشتری واجد شرایط را بخوان.", "از روش معرفی اعلام‌شده استفاده کن.", "ثبت مشتری توسط سرویس همکار بررسی می‌شود.", "پس از تأیید، پاداش در کیف پول ثبت می‌شود.")),
            Opportunity(4, "✨", "نصب و استفاده از اپلیکیشن", "نصب و استفاده از اپلیکیشن‌ها", 60000, "حدود ۷ دقیقه", "اپلیکیشن معرفی‌شده را از منبع رسمی نصب و مراحل اعلام‌شده را تکمیل کن.", "جدید", listOf("شرایط دستگاه و حساب را بررسی کن.", "اپلیکیشن را از منبع رسمی نصب کن.", "مراحل داخل اپلیکیشن را تکمیل کن.", "وضعیت فعالیت در هم‌سود بررسی می‌شود."))
        )
    }

    val notices = remember {
        mutableStateListOf(
            Notice("به هم‌سود خوش آمدید", "فرصت‌های تازه را در صفحه اصلی ببینید.", "امروز"),
            Notice("فرصت جدید اضافه شد", "یک فرصت تازه در دسته مأموریت‌ها منتشر شده است.", "امروز"),
            Notice("یادآوری کیف پول", "موجودی و سوابق آزمایشی شما در کیف پول قابل مشاهده است.", "دیروز", true)
        )
    }

    val records = remember {
        mutableStateListOf(
            ActivityRecord("ثبت‌نام در سرویس جدید", "۷۰,۰۰۰ تومان", "در انتظار بررسی", "امروز"),
            ActivityRecord("پاداش نمونه", "۵۰,۰۰۰ تومان", "تأیید شده", "دیروز"),
            ActivityRecord("درخواست برداشت آزمایشی", "۱۰۰,۰۰۰ تومان", "در انتظار بررسی", "این هفته")
        )
    }

    val favorites = remember { mutableStateListOf<Int>() }

    if (!loggedIn) {
        LoginScreen(phone, { phone = it }, otpStage, { otpStage = it }, otp, { otp = it }) {
            if (otpStage && otp == "1234") {
                loggedIn = true
                demoMessage = "ورود آزمایشی انجام شد. کد ۱۲۳۴ فقط برای پیش‌نمایش است."
                showDemoMessage = true
            } else if (!otpStage && phone.length >= 10) {
                otpStage = true
            }
        }
        if (showDemoMessage) MessageDialog(demoMessage) { showDemoMessage = false }
        return
    }

    if (showDemoMessage) MessageDialog(demoMessage) { showDemoMessage = false }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("درخواست حذف حساب") },
            text = { Text("این نسخه آزمایشی به سرور متصل نیست؛ حذف واقعی حساب انجام نمی‌شود. در نسخه عملیاتی، ابتدا موجودی و پرداخت‌های در جریان تعیین تکلیف می‌شوند.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    demoMessage = "درخواست حذف در نسخه نمایشی ثبت نمی‌شود."
                    showDemoMessage = true
                }) { Text("متوجه شدم") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("انصراف") }
            }
        )
    }

    if (showWithdrawDialog) {
        AlertDialog(
            onDismissRequest = { showWithdrawDialog = false },
            title = { Text("درخواست برداشت آزمایشی") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("موجودی قابل برداشت: ${walletBalance.toString()} تومان")
                    OutlinedTextField(
                        cardNumber,
                        { cardNumber = it.filter(Char::isDigit).take(16) },
                        label = { Text("شماره کارت ۱۶ رقمی") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                    OutlinedTextField(
                        withdrawalAmount,
                        { withdrawalAmount = it.filter(Char::isDigit) },
                        label = { Text("مبلغ به تومان") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                    Text("در نسخه واقعی، مالکیت کارت باید با نام صاحب حساب تطبیق داده شود.", color = Muted, fontSize = 11.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = withdrawalAmount.toIntOrNull()
                    if (cardNumber.length == 16 && amount != null && amount > 0 && amount <= walletBalance) {
                        walletBalance -= amount
                        reservedBalance += amount
                        records.add(0, ActivityRecord("درخواست برداشت به کارت ${cardNumber.takeLast(4)}", "$amount تومان", "در انتظار بررسی", "همین حالا"))
                        showWithdrawDialog = false
                        withdrawalAmount = ""
                        demoMessage = "درخواست برداشت فقط در حافظه همین نسخه آزمایشی ثبت شد؛ وجهی منتقل نمی‌شود."
                        showDemoMessage = true
                    } else {
                        demoMessage = "شماره کارت باید ۱۶ رقم و مبلغ باید معتبر و کمتر از موجودی باشد."
                        showDemoMessage = true
                    }
                }) { Text("ثبت درخواست") }
            },
            dismissButton = {
                TextButton(onClick = { showWithdrawDialog = false }) { Text("انصراف") }
            }
        )
    }

    if (showTicketDialog) {
        AlertDialog(
            onDismissRequest = { showTicketDialog = false },
            title = { Text("ثبت درخواست پشتیبانی") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("موضوع: $ticketCategory")
                    OutlinedTextField(ticketText, { ticketText = it }, label = { Text("شرح درخواست") }, minLines = 3)
                    Text("پس از ثبت، پاسخ مدیریت در همان درخواست نمایش داده می‌شود. گفت‌وگوی رفت‌وبرگشتی در تیکت فعال نیست.", fontSize = 11.sp, color = Muted)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    showTicketDialog = false
                    demoMessage = if (ticketText.isNotBlank()) "تیکت آزمایشی ثبت شد؛ اتصال واقعی به پشتیبانی در نسخه سروری انجام می‌شود." else "لطفاً شرح درخواست را وارد کن."
                    showDemoMessage = true
                    ticketText = ""
                }) { Text("ثبت تیکت") }
            },
            dismissButton = {
                TextButton(onClick = { showTicketDialog = false }) { Text("انصراف") }
            }
        )
    }

    if (showFaqDialog) {
        AlertDialog(
            onDismissRequest = { showFaqDialog = false },
            title = { Text("سؤالات متداول") },
            text = {
                Text("• حساب کاربری: ورود با شماره موبایل و کد تأیید انجام می‌شود.\n\n• فرصت‌ها: شرایط هر فرصت در صفحه جزئیات نوشته شده است.\n\n• پاداش‌ها: پس از بررسی مدیریت به کیف پول اضافه می‌شوند.\n\n• برداشت: درخواست‌ها پس از بررسی و از مسیر پرداخت واقعی انجام می‌شوند.\n\n• حریم خصوصی: اطلاعات را فقط در سرویس مقصد و در صورت نیاز همان سرویس وارد کنید.")
            },
            confirmButton = {
                TextButton(onClick = { showFaqDialog = false; showTicketDialog = true }) {
                    Text("ثبت درخواست پشتیبانی")
                }
            },
            dismissButton = {
                TextButton(onClick = { showFaqDialog = false }) { Text("بستن") }
            }
        )
    }

    if (page == "favorites") {
        FavoriteScreen(
            opportunities.filter { favorites.contains(it.id) },
            onBack = { page = "main" },
            onOpen = { selectedOpportunity = it; page = "detail" }
        )
        return
    }

    if (page == "detail" || page == "guide" || page == "steps") {
        val opportunity = selectedOpportunity
        OpportunityFlow(
            opportunity = opportunity,
            page = page,
            onBack = { page = if (page == "steps") "guide" else if (page == "guide") "detail" else "main" },
            onGuide = { page = "guide" },
            onContinue = { page = "steps" },
            onFinish = {
                records.add(0, ActivityRecord(opportunity?.title ?: "فعالیت", "${opportunity?.reward ?: 0} تومان", "در انتظار بررسی", "همین حالا"))
                page = "main"
                selectedTab = 3
                demoMessage = "فعالیت در نسخه نمایشی برای بررسی ثبت شد؛ پاداش هنوز تأیید نشده است."
                showDemoMessage = true
            },
            isFavorite = opportunity?.let { favorites.contains(it.id) } == true,
            onFavorite = {
                opportunity?.let {
                    if (favorites.contains(it.id)) favorites.remove(it.id) else favorites.add(it.id)
                }
            }
        )
        return
    }

    if (showNotifications) {
        NotificationsScreen(notices, onBack = { showNotifications = false })
        return
    }

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val tabs = listOf("خانه" to "⌂", "فرصت‌ها" to "✦", "کیف پول" to "▣", "سوابق" to "▤", "پروفایل" to "●")
                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index; page = "main" },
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
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selectedTab) {
                0 -> HomeScreen(
                    balance = walletBalance,
                    onNotifications = { showNotifications = true },
                    onWallet = { selectedTab = 2 },
                    onAllOffers = { selectedTab = 1 },
                    onOpen = { selectedOpportunity = it; page = "detail" },
                    opportunities = opportunities
                )
                1 -> OffersScreen(
                    opportunities = opportunities,
                    searchText = searchText,
                    onSearch = { searchText = it },
                    sort = offerSort,
                    onSort = { offerSort = it },
                    category = offerCategory,
                    onCategory = { offerCategory = it },
                    onOpen = { selectedOpportunity = it; page = "detail" }
                )
                2 -> WalletScreen(
                    balance = walletBalance,
                    pending = pendingBalance,
                    reserved = reservedBalance,
                    withdrawn = totalWithdrawn,
                    records = records,
                    onWithdraw = { showWithdrawDialog = true }
                )
                3 -> HistoryScreen(
                    records,
                    searchText,
                    { searchText = it },
                    historyFilter,
                    { historyFilter = it },
                    dateFilter,
                    { dateFilter = it }
                )
                4 -> ProfileScreen(
                    phone = phone,
                    pushEnabled = pushEnabled,
                    onPush = { pushEnabled = it },
                    onNotifications = { showNotifications = true },
                    onFaq = { showFaqDialog = true },
                    onSupport = { showTicketDialog = true },
                    onDelete = { showDeleteDialog = true },
                    onFavorites = { page = "favorites" },
                    onLogout = { loggedIn = false; otpStage = false; selectedTab = 0 },
                    onDemo = {
                        demoMessage = "این بخش در نسخه نمایشی است و برای فعال شدن به سرور نیاز دارد."
                        showDemoMessage = true
                    }
                )
            }
        }
    }
}

@Composable
private fun LoginScreen(
    phone: String,
    onPhone: (String) -> Unit,
    otpStage: Boolean,
    onOtpStage: (Boolean) -> Unit,
    otp: String,
    onOtp: (String) -> Unit,
    onSubmit: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().background(Background).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.hamsud_logo),
            contentDescription = "لوگوی هم‌سود",
            modifier = Modifier.size(104.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.height(18.dp))
        Text("هم‌سود", fontSize = 34.sp, color = Green, fontWeight = FontWeight.ExtraBold)
        Text("از فرصت‌های کوچیک جا نمون!", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(28.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    if (otpStage) "تأیید شماره موبایل" else "به هم‌سود خوش آمدید",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Dark
                )
                Text(
                    if (otpStage) "کد آزمایشی ۱۲۳۴ را وارد کن." else "برای ورود، شماره موبایلت را وارد کن.",
                    color = Muted,
                    fontSize = 12.sp
                )
                if (!otpStage) {
                    OutlinedTextField(
                        phone,
                        onPhone,
                        label = { Text("شماره موبایل") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    OutlinedTextField(
                        otp,
                        onOtp,
                        label = { Text("کد تأیید") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Button(
                    onClick = onSubmit,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(if (otpStage) "تأیید و ورود آزمایشی" else "دریافت کد تأیید")
                }
                if (otpStage) {
                    TextButton(onClick = { onOtpStage(false); onOtp("") }) {
                        Text("ویرایش شماره موبایل")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            "نسخه نمایشی؛ ارسال پیامک و تطبیق هویت هنوز به سرویس مجاز متصل نشده است.",
            color = Muted,
            fontSize = 10.sp
        )
        Text(
            "اطلاعات هویتی سرویس‌های همکار را فقط مستقیماً در وب‌سایت یا برنامه همان سرویس وارد کنید.",
            color = Muted,
            fontSize = 10.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun HomeScreen(
    balance: Int,
    onNotifications: () -> Unit,
    onWallet: () -> Unit,
    onAllOffers: () -> Unit,
    onOpen: (Opportunity) -> Unit,
    opportunities: List<Opportunity>
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 22.dp)) {
        item {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 17.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("سلام، به هم‌سود خوش آمدید", fontSize = 19.sp, color = Dark, fontWeight = FontWeight.Bold)
                    Text("از فرصت‌های کوچیک جا نمون!", fontSize = 11.sp, color = Muted)
                }
                Box(
                    Modifier.size(44.dp).background(LightGreen, RoundedCornerShape(14.dp)).clickable { onNotifications() },
                    contentAlignment = Alignment.Center
                ) {
                    Text("🔔", fontSize = 22.sp)
                }
            }
        }
        item {
            Card(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Green)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("موجودی قابل برداشت", color = Color.White)
                        Text("💰", fontSize = 25.sp)
                    }
                    Text("${balance} تومان", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Text("موجودی نمونه در نسخه آزمایشی", color = Color.White.copy(alpha = .8f), fontSize = 10.sp)
                    TextButton(onClick = onWallet) {
                        Text("رفتن به کیف پول ←", color = Color.White)
                    }
                }
            }
        }
        item { SectionHeader("فرصت‌های ویژه", "مشاهده همه", onAllOffers) }
        item { OpportunityCard(opportunities[0], "ویژه", onOpen) }
        item { SectionHeader("زمان‌دار و ظرفیت‌محدود", "همه فرصت‌ها", onAllOffers) }
        item { OpportunityCard(opportunities[1], "۲ روز باقی‌مانده", onOpen) }
        item { OpportunityCard(opportunities[2], "۱۲ ظرفیت باقی‌مانده", onOpen) }
        item { SectionHeader("جدیدترین فرصت‌ها", "مشاهده همه", onAllOffers) }
        items(opportunities.drop(3)) { OpportunityCard(it, "جدید", onOpen) }
        item {
            Text(
                "دسته‌بندی فرصت‌ها",
                modifier = Modifier.padding(start = 20.dp, top = 18.dp, bottom = 8.dp),
                color = Dark,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
        item {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("ثبت‌نام", "مأموریت", "معرفی مشتری", "اپلیکیشن").forEach {
                    AssistChip(onClick = onAllOffers, label = { Text(it, fontSize = 10.sp) })
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, action: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = Dark, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text(action, color = Green, fontSize = 11.sp, modifier = Modifier.clickable { onClick() })
    }
}

@Composable
private fun OpportunityCard(item: Opportunity, label: String, onOpen: (Opportunity) -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).clickable { onOpen(item) },
        shape = RoundedCornerShape(19.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(58.dp).background(LightGreen, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(item.icon, fontSize = 28.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Dark)
                Text(item.category, fontSize = 10.sp, color = Muted)
                Text("پاداش ${item.reward} تومان", fontSize = 13.sp, color = Green, fontWeight = FontWeight.Bold)
                Text("⏱ ${item.time}  •  $label", fontSize = 9.sp, color = Muted)
            }
            Text("‹", fontSize = 24.sp, color = Green)
        }
    }
}

@Composable
private fun OffersScreen(
    opportunities: List<Opportunity>,
    searchText: String,
    onSearch: (String) -> Unit,
    sort: String,
    onSort: (String) -> Unit,
    category: String,
    onCategory: (String) -> Unit,
    onOpen: (Opportunity) -> Unit
) {
    val categories = listOf("همه دسته‌ها", "ثبت‌نام در سرویس‌ها", "مأموریت و فعالیت", "معرفی و جذب مشتری", "نصب و استفاده از اپلیکیشن‌ها")
    val filtered = opportunities
        .filter { it.title.contains(searchText, true) || it.category.contains(searchText, true) }
        .filter { category == "همه دسته‌ها" || it.category == category }

    val sorted = when (sort) {
        "بیشترین پاداش" -> filtered.sortedByDescending { it.reward }
        "کمترین پاداش" -> filtered.sortedBy { it.reward }
        "کوتاه‌ترین زمان" -> filtered.sortedBy { it.time.filter(Char::isDigit).toIntOrNull() ?: Int.MAX_VALUE }
        else -> filtered.sortedByDescending { it.id }
    }

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 20.dp)) {
        item { PageTitle("فرصت‌های هم‌سود", "فرصت مناسب خود را پیدا کنید") }
        item {
            OutlinedTextField(
                searchText,
                onSearch,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                label = { Text("جست‌وجوی فرصت") },
                singleLine = true
            )
        }
        item {
            Text("دسته‌بندی", modifier = Modifier.padding(start = 18.dp, top = 12.dp), color = Dark, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Column(Modifier.padding(horizontal = 12.dp)) {
                categories.chunked(2).forEach { group ->
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        group.forEach { item ->
                            FilterChip(
                                selected = category == item,
                                onClick = { onCategory(item) },
                                label = { Text(item, fontSize = 9.sp) }
                            )
                        }
                    }
                }
            }
        }
        item {
            Text("مرتب‌سازی", modifier = Modifier.padding(start = 18.dp, top = 8.dp), color = Dark, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Row(
                Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                listOf("جدیدترین", "بیشترین پاداش", "کمترین پاداش", "کوتاه‌ترین زمان").forEach {
                    FilterChip(
                        selected = sort == it,
                        onClick = { onSort(it) },
                        label = { Text(it, fontSize = 9.sp) }
                    )
                }
            }
        }
        items(sorted) { OpportunityCard(it, it.kind, onOpen) }
        if (sorted.isEmpty()) {
            item { Text("فرصتی با این مشخصات پیدا نشد.", modifier = Modifier.padding(24.dp), color = Muted) }
        }
    }
}

@Composable
private fun OpportunityFlow(
    opportunity: Opportunity?,
    page: String,
    onBack: () -> Unit,
    onGuide: () -> Unit,
    onContinue: () -> Unit,
    onFinish: () -> Unit,
    isFavorite: Boolean,
    onFavorite: () -> Unit
) {
    if (opportunity == null) return

    Column(Modifier.fillMaxSize().background(Background)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("‹ بازگشت", color = Green, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.weight(1f))
            Text("جزئیات فرصت", color = Dark, fontWeight = FontWeight.Bold)
        }
        LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(bottom = 20.dp)) {
            item {
                Card(
                    Modifier.fillMaxWidth().padding(16.dp),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(opportunity.icon, fontSize = 38.sp)
                        Text(opportunity.title, fontSize = 21.sp, color = Dark, fontWeight = FontWeight.Bold)
                        Text(opportunity.category, color = Muted, fontSize = 11.sp)
                        Text("${opportunity.reward} تومان", color = Green, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                        Text("زمان تقریبی: ${opportunity.time}", color = Muted, fontSize = 11.sp)
                        Text(opportunity.description, modifier = Modifier.padding(top = 14.dp), color = Dark, fontSize = 13.sp)
                        TextButton(onClick = onFavorite) {
                            Text(if (isFavorite) "♥ حذف از علاقه‌مندی‌ها" else "♡ افزودن به علاقه‌مندی‌ها")
                        }
                    }
                }
            }
            if (page == "guide") {
                item {
                    InfoPanel(
                        "راهنمای انجام فرصت",
                        "مبلغ پاداش: ${opportunity.reward} تومان\n\nمراحل را با دقت انجام بده. اطلاعات هویتی موردنیاز سرویس مقصد را فقط مستقیماً در سایت یا اپلیکیشن همان سرویس وارد کن.\n\nپس از بررسی مدیریت، نتیجه در سوابق نمایش داده می‌شود."
                    )
                }
            } else if (page == "steps") {
                item {
                    InfoPanel(
                        "مراحل انجام",
                        opportunity.steps.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n\n") + "\n\nوضعیت پس از ارسال: در انتظار بررسی مدیریت"
                    )
                }
            }
        }
        Button(
            onClick = when (page) {
                "detail" -> onGuide
                "guide" -> onContinue
                else -> onFinish
            },
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
            shape = RoundedCornerShape(15.dp)
        ) {
            Text(
                when (page) {
                    "detail" -> "انجام این فرصت"
                    "guide" -> "متوجه شدم، ادامه"
                    else -> "ثبت انجام فرصت برای بررسی"
                }
            )
        }
    }
}

@Composable
private fun WalletScreen(
    balance: Int,
    pending: Int,
    reserved: Int,
    withdrawn: Int,
    records: List<ActivityRecord>,
    onWithdraw: () -> Unit
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 20.dp)) {
        item { PageTitle("کیف پول من", "مدیریت موجودی و پاداش‌ها") }
        item {
            Card(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Green)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("موجودی قابل برداشت", color = Color.White)
                    Text("$balance تومان", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                    Text("موجودی نمایشی نسخه آزمایشی", color = Color.White.copy(alpha = .8f), fontSize = 10.sp)
                    Button(
                        onClick = onWithdraw,
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Green)
                    ) {
                        Text("درخواست برداشت")
                    }
                }
            }
        }
        item { InfoCard("⏳", "پاداش‌های در انتظار", "$pending تومان") }
        item { InfoCard("🔒", "مبلغ رزروشده برای برداشت", "$reserved تومان") }
        item { InfoCard("💸", "مجموع برداشت‌های پرداخت‌شده", "$withdrawn تومان") }
        item { SectionHeader("تراکنش‌های اخیر", "", {}) }
        items(records.take(5)) { InfoCard("•", it.title, "${it.amount} | ${it.status} | ${it.date}") }
        item {
            Text(
                "رسیدها فقط داخل برنامه نمایش داده می‌شوند. پرداخت واقعی در این نسخه فعال نیست.",
                modifier = Modifier.padding(18.dp),
                color = Muted,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
private fun HistoryScreen(
    records: List<ActivityRecord>,
    search: String,
    onSearch: (String) -> Unit,
    filter: String,
    onFilter: (String) -> Unit,
    dateFilter: String,
    onDateFilter: (String) -> Unit
) {
    val filtered = records.filter {
        val matchesSearch = it.title.contains(search, true) || it.amount.contains(search)
        val matchesStatus = filter == "همه" || it.status == filter
        val matchesDate = when (dateFilter) {
            "امروز" -> it.date == "امروز" || it.date == "همین حالا"
            "۷ روز اخیر" -> it.date in listOf("امروز", "همین حالا", "دیروز", "این هفته")
            "۳۰ روز اخیر", "۳ ماه اخیر", "همه موارد" -> true
            else -> true
        }
        matchesSearch && matchesStatus && matchesDate
    }

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 20.dp)) {
        item { PageTitle("سوابق من", "فعالیت‌ها و تراکنش‌های شما") }
        item {
            OutlinedTextField(
                search,
                onSearch,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                label = { Text("جست‌وجو در سوابق") },
                singleLine = true
            )
        }
        item {
            Row(
                Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                listOf("همه", "در انتظار بررسی", "تأیید شده", "رد شده").forEach {
                    FilterChip(selected = filter == it, onClick = { onFilter(it) }, label = { Text(it, fontSize = 9.sp) })
                }
            }
        }
        item {
            Row(Modifier.padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                listOf("همه موارد", "امروز", "۷ روز اخیر", "۳۰ روز اخیر", "۳ ماه اخیر").forEach {
                    FilterChip(selected = dateFilter == it, onClick = { onDateFilter(it) }, label = { Text(it, fontSize = 9.sp) })
                }
            }
        }
        items(filtered) { InfoCard("📋", it.title, "${it.amount} • ${it.status} • ${it.date}") }
        if (filtered.isEmpty()) {
            item { Text("موردی پیدا نشد.", modifier = Modifier.padding(24.dp), color = Muted) }
        }
        item {
            InfoPanel(
                "جزئیات سوابق",
                "با انتخاب هر مورد در نسخه کامل، تاریخ، ساعت، مبلغ، وضعیت، کد پیگیری و توضیحات کامل نمایش داده خواهد شد."
            )
        }
    }
}

@Composable
private fun ProfileScreen(
    phone: String,
    pushEnabled: Boolean,
    onPush: (Boolean) -> Unit,
    onNotifications: () -> Unit,
    onFaq: () -> Unit,
    onSupport: () -> Unit,
    onDelete: () -> Unit,
    onFavorites: () -> Unit,
    onLogout: () -> Unit,
    onDemo: () -> Unit
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
        item { PageTitle("پروفایل من", "مدیریت حساب و امنیت") }
        item { InfoCard("👤", "اطلاعات شخصی", "نام کاربر آزمایشی | وضعیت هویت: نمونه") }
        item { InfoCard("📱", "شماره موبایل", if (phone.isBlank()) "ثبت نشده" else phone) }
        item { InfoCard("🪪", "احراز هویت", "در نسخه عملیاتی با سرویس مجاز انجام می‌شود") }
        item {
            InfoCard(
                "♡",
                "علاقه‌مندی‌ها",
                "فرصت‌های ذخیره‌شده",
                Modifier.clickable { onFavorites() }
            )
        }
        item {
            InfoCard(
                "💳",
                "مدیریت کارت‌های بانکی",
                "افزودن و مدیریت کارت‌های متعلق به خود کاربر",
                Modifier.clickable { onDemo() }
            )
        }
        item { InfoCard("🔐", "دستگاه‌های متصل", "مشاهده آخرین ورود و خروج از نشست‌های دیگر") }
        item {
            InfoCard(
                "🛟",
                "پشتیبانی",
                "ثبت درخواست یا تماس مستقیم با پشتیبانی",
                Modifier.clickable { onSupport() }
            )
        }
        item {
            InfoCard(
                "❔",
                "سؤالات متداول",
                "پاسخ پرسش‌های پرتکرار",
                Modifier.clickable { onFaq() }
            )
        }
        item {
            InfoCard(
                "🔔",
                "مرکز اعلان‌ها",
                "مشاهده و مدیریت اعلان‌ها",
                Modifier.clickable { onNotifications() }
            )
        }
        item {
            Card(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(17.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("اعلان‌های پوش گوشی", fontWeight = FontWeight.Bold, color = Dark)
                        Text("اعلان داخل برنامه همیشه فعال می‌ماند", color = Muted, fontSize = 10.sp)
                    }
                    Switch(checked = pushEnabled, onCheckedChange = onPush)
                }
            }
        }
        item {
            InfoCard(
                "🛡️",
                "امنیت و حریم خصوصی",
                "اطلاعات هویتی فقط برای اهداف اعلام‌شده و طبق الزامات قانونی پردازش می‌شود.",
                Modifier.clickable { onDemo() }
            )
        }
        item {
            InfoCard(
                "🗑️",
                "درخواست حذف حساب",
                "پس از تعیین تکلیف موجودی و پرداخت‌های در جریان",
                Modifier.clickable { onDelete() }
            )
        }
        item {
            InfoCard(
                "↪",
                "خروج از حساب",
                "خروج از حساب کاربری",
                Modifier.clickable { onLogout() }
            )
        }
        item {
            InfoPanel(
                "اطلاعیه نسخه آزمایشی",
                "شماره تماس پشتیبانی، مدیریت کارت، تغییر شماره، حذف حساب، مدیریت نشست‌ها و سایر عملیات حساس تا اتصال سرور واقعی صرفاً نمایشی هستند."
            )
        }
    }
}

@Composable
private fun NotificationsScreen(
    notices: androidx.compose.runtime.snapshots.SnapshotStateList<Notice>,
    onBack: () -> Unit
) {
    var unreadOnly by remember { mutableStateOf(false) }
    val visible = notices.filter { !unreadOnly || !it.read }

    Column(Modifier.fillMaxSize().background(Background)) {
        Row(
            Modifier.fillMaxWidth().padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("اعلان‌ها", color = Green, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("بازگشت", color = Green, modifier = Modifier.clickable { onBack() })
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FilterChip(selected = !unreadOnly, onClick = { unreadOnly = false }, label = { Text("همه اعلان‌ها") })
                Spacer(Modifier.width(6.dp))
                FilterChip(selected = unreadOnly, onClick = { unreadOnly = true }, label = { Text("خوانده‌نشده‌ها") })
            }
            Text(
                "علامت‌گذاری همه به‌عنوان خوانده‌شده",
                color = Green,
                fontSize = 10.sp,
                modifier = Modifier.clickable {
                    for (index in notices.indices) {
                        notices[index] = notices[index].copy(read = true)
                    }
                }
            )
        }
        LazyColumn {
            items(visible) { n ->
                val index = notices.indexOf(n)
                InfoCard(
                    if (n.read) "○" else "●",
                    n.title,
                    "${n.body}\n${n.date}",
                    Modifier.clickable {
                        if (index >= 0) notices[index] = notices[index].copy(read = true)
                    }
                )
            }
        }
        Text(
            "اعلان‌های پوش با تنظیمات گوشی و تنظیمات داخل برنامه کنترل می‌شوند.",
            color = Muted,
            fontSize = 10.sp,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
private fun FavoriteScreen(
    items: List<Opportunity>,
    onBack: () -> Unit,
    onOpen: (Opportunity) -> Unit
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 20.dp)) {
        item {
            Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("علاقه‌مندی‌های من", color = Green, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Text("بازگشت", color = Green, modifier = Modifier.clickable { onBack() })
            }
        }
        items(items) { OpportunityCard(it, "ذخیره‌شده", onOpen) }
        if (items.isEmpty()) {
            item { Text("هنوز فرصتی ذخیره نکرده‌ای.", color = Muted, modifier = Modifier.padding(22.dp)) }
        }
    }
}

@Composable
private fun PageTitle(title: String, subtitle: String) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
        Text(title, fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Green)
        Text(subtitle, fontSize = 11.sp, color = Muted)
    }
}

@Composable
private fun InfoCard(
    emoji: String,
    title: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    Card(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).then(modifier),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(42.dp).background(LightGreen, RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 21.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Dark)
                Text(detail, fontSize = 10.sp, color = Muted)
            }
            Text("‹", color = Green, fontSize = 22.sp)
        }
    }
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Card(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = LightGreen)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 14.sp)
            Text(body, color = Dark, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
private fun MessageDialog(message: String, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("هم‌سود") },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onClose) { Text("متوجه شدم") }
        }
    )
}
