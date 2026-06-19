package com.example.smartlabapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun OnboardingScreen(navController: NavController) {
    var currentPage by remember { mutableStateOf(0) }

    val brandColor = Color(0xFF57A9FF)

    val pages = listOf(
        OnboardingPage(
            title = "Анализы",
            description = "Экспресс сбор и получение проб",
            icon = R.drawable.ic_analyses
        ),
        OnboardingPage(
            title = "Уведомления",
            description = "Вы быстро узнаете о результатах",
            icon = R.drawable.ic_notifications
        ),
        OnboardingPage(
            title = "Мониторинг",
            description = "Отслеживайте свое здоровье",
            icon = R.drawable.ic_monitoring
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            // СВАЙПЫ — ПРОСТОЙ ВАРИАНТ
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    if (dragAmount > 50f && currentPage > 0) {
                        // Свайп вправо → предыдущая страница
                        currentPage--
                    } else if (dragAmount < -50f && currentPage < pages.size - 1) {
                        // Свайп влево → следующая страница
                        currentPage++
                    }
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // ============================================================
            // 1. ЛОГОТИП В ПРАВОМ ВЕРХНЕМ УГЛУ (ТОЛЬКО ИКОНКА)
            // ============================================================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_logo),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(40.dp)
                        .align(Alignment.TopEnd)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ============================================================
            // 2. ЗАГОЛОВОК ПО ЦЕНТРУ
            // ============================================================
            Text(
                text = pages[currentPage].title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = brandColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ============================================================
            // 3. ОПИСАНИЕ ПО ЦЕНТРУ
            // ============================================================
            Text(
                text = pages[currentPage].description,
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ============================================================
            // 4. ТРИ ТОЧКИ ПО ЦЕНТРУ
            // ============================================================
            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(pages.size) { index ->
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == currentPage) brandColor
                                else Color.LightGray
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ============================================================
            // 5. ИКОНКА ПО ЦЕНТРУ (ПОД ТОЧКАМИ)
            // ============================================================
            Image(
                painter = painterResource(id = pages[currentPage].icon),
                contentDescription = null,
                modifier = Modifier.size(150.dp)
            )
        }

        // ============================================================
        // 6. КНОПКА "ПРОПУСТИТЬ / ЗАВЕРШИТЬ" В ЛЕВОМ ВЕРХНЕМ УГЛУ
        // ============================================================
        Text(
            text = if (currentPage == pages.size - 1) "Завершить" else "Пропустить",
            color = brandColor,
            fontSize = 16.sp,
            modifier = Modifier
                .padding(16.dp)
                .clickable {
                    navController.navigate("main") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
        )
    }
}

// ============================================================
// ДАТА-КЛАСС ДЛЯ СТРАНИЦ ОНБОРДИНГА
// ============================================================
data class OnboardingPage(
    val title: String,
    val description: String,
    val icon: Int
)