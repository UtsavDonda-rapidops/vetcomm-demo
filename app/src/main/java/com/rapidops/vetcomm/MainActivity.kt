package com.rapidops.vetcomm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rapidops.vetcomm.ui.theme.VetcommTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Handle Google Assistant feature parameter
        val feature = intent.getStringExtra("feature")
        val screenType = when (feature?.lowercase()) {
            "activity screen", "activity", "activities", "activity view", "activity page",
            "show activities", "open activities", "my activities" -> "activity_tasks"
            "tasks", "task list", "my tasks", "task screen", "task view",
            "to do", "todo" -> "tasks"
            else -> null
        }

        setContent {
            VetcommTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    when (screenType) {
                        "activity_tasks" -> {
                            ActivityScreen(modifier = Modifier.padding(innerPadding))
                        }
                        "tasks" -> {
                            TasksScreen(modifier = Modifier.padding(innerPadding))
                        }
                        else -> {
                            Greeting(
                                name = "Android",
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun ActivityScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Activity Screen - Your Tasks and Activities",
        modifier = modifier
    )
}

@Composable
fun TasksScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Tasks Screen - Your Task List",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    VetcommTheme {
        Greeting("Android")
    }
}

@Preview(showBackground = true)
@Composable
fun ActivityScreenPreview() {
    VetcommTheme {
        ActivityScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun TasksScreenPreview() {
    VetcommTheme {
        TasksScreen()
    }
}