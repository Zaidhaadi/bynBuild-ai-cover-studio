package com.aicoverstudio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Gold = Color(0xFFE0B85A)
private val Background = Color(0xFF101014)
private val Panel = Color(0xFF1B1B22)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Background, surface = Panel)) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { HomeScreen() }
            }
        }
    }
}

@Composable private fun HomeScreen() {
    Surface(Modifier.fillMaxSize(), color = Background) {
        Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 30.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("AI COVER STUDIO", color = Gold, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Text("استوديوك الموسيقي يبدأ هنا", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text("نواة عربية لاستوديو إنتاج موسيقي سحابي.", color = Color(0xFFB7B6C0), fontSize = 15.sp)
            FeatureCard("إنشاء الأغاني والـ Cover", "يتطلب ربط مزود موسيقى موثق ومفاتيح الخادم", "غير مفعّل")
            FeatureCard("تحويل وتدريب الصوت", "يتطلب موافقة موثقة ومحرك GPU سحابي", "غير مفعّل")
            FeatureCard("الحسابات والتخزين", "Supabase وCloudflare R2 غير موصولين بعد", "غير مفعّل")
            Spacer(Modifier.weight(1f))
            Text("الإصدار التأسيسي 0.1.0 · لا تُرفع ملفات أو تُنشأ نتائج وهمية", color = Color(0xFF777681), fontSize = 12.sp)
        }
    }
}

@Composable private fun FeatureCard(title: String, detail: String, state: String) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text(detail, color = Color(0xFFB7B6C0), fontSize = 12.sp)
            }
            Text(state, color = Gold, fontSize = 11.sp, modifier = Modifier.padding(start = 10.dp))
        }
    }
}
