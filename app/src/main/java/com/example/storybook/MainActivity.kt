package com.example.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.storybook.ui.theme.StoryBookTheme
import com.example.uikit.R
import com.example.uikit.components.AppButton
import com.example.uikit.components.AppCard
import com.example.uikit.components.AppCheckbox
import com.example.uikit.components.AppLogOut
import com.example.uikit.components.AppTimer

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StoryBookTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Screen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/**
 * Приложение-витрина с основными composable компонентами.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №2
 */

@Preview(showBackground = true)
@Composable
fun PRScreen(){
    Screen(modifier = Modifier)
}

@Composable
fun Screen(
    modifier: Modifier
){
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        AppButton(
            "Let's Combat!",
            onClick = {}
        )

        Spacer(modifier = modifier.height(10.dp))

        AppCard(
            "Schedule",
            "Easily schedule event/games\n" +
                    "then find like minded players for battle. You up for it?",
            image = com.example.uikit.R.drawable.image_1,
            R.drawable.arrow,
            onClick = {}
        )

        Spacer(modifier = modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            AppCheckbox(
                true,
                onCheckedChange = {}
            )

            AppCheckbox(
                false,
                onCheckedChange = {}
            )
        }

        Spacer(modifier = modifier.height(10.dp))

        AppLogOut(
            onClick = {}
        )

        Spacer(modifier = modifier.height(10.dp))

        AppTimer()

        Spacer(modifier = modifier.height(10.dp))





    }
}

