package com.example.dashcam.ui.screen

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dashcam.R
import com.example.dashcam.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    isLoggedIn: Boolean,
    onNavigateToLogin: () -> Unit,
    onNavigateToCamera: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(3000)
        if (isLoggedIn) {
            onNavigateToCamera()
        } else {
            onNavigateToLogin()
        }
    }

    val logoScale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "logoScale"
    )

    val logoAlpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(1200, easing = FastOutSlowInEasing),
        label = "logoAlpha"
    )

    val textAlpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(1000, delayMillis = 400, easing = FastOutSlowInEasing),
        label = "textAlpha"
    )

    val dividerWidth by animateDpAsState(
        targetValue = 200.dp,
        animationSpec = tween(800, delayMillis = 600, easing = FastOutSlowInEasing),
        label = "dividerWidth"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A0E27),
                        DashlyBackground,
                        Color(0xFF1A1F3A),
                        Color(0xFF0F1419)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(48.dp)
        ) {
            Box(
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
            ) {
                DashlyLogo()
            }
            
            Spacer(modifier = Modifier.height(56.dp))
            
            Text(
                text = "Dashly",
                style = MaterialTheme.typography.displayLarge,
                color = White,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 3.sp,
                modifier = Modifier.alpha(textAlpha)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Box(
                modifier = Modifier
                    .width(dividerWidth)
                    .height(5.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                DashlyPrimary,
                                ElectricBlue,
                                VividPurple,
                                RecordingRed,
                                Color.Transparent
                            )
                        ),
                        shape = RoundedCornerShape(3.dp)
                    )
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(
                modifier = Modifier
                    .alpha(textAlpha),
                colors = CardDefaults.cardColors(
                    containerColor = GlassSurface.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Box(
                    modifier = Modifier.background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                DashlyPrimary.copy(alpha = 0.15f),
                                VividPurple.copy(alpha = 0.1f),
                                Color.Transparent
                            )
                        )
                    )
                ) {
                    Text(
                        text = "VOTRE SÉCURITÉ SUR LA ROUTE",
                        style = MaterialTheme.typography.labelLarge,
                        color = White,
                        letterSpacing = 2.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 28.dp, vertical = 14.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(80.dp))
            
            Box(
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(52.dp)
                        .alpha(pulseAlpha),
                    color = DashlyPrimary,
                    strokeWidth = 5.5.dp,
                    trackColor = GlassSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Composable
fun DashlyLogo() {
    Box(
        modifier = Modifier.size(240.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.size(220.dp),
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = GlassSurface.copy(alpha = 0.3f)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 20.dp
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                DashlyPrimary.copy(alpha = 0.25f),
                                ElectricBlue.copy(alpha = 0.15f),
                                VividPurple.copy(alpha = 0.1f),
                                Color.Transparent
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.witoutbg),
                    contentDescription = "Dashly Logo",
                    modifier = Modifier.size(180.dp)
                )
            }
        }
    }
}
