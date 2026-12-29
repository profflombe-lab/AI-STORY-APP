package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.local.PreferencesManager
import com.example.data.local.TalkDeckDatabase
import com.example.data.repository.TalkDeckRepository
import com.example.ui.viewmodel.AiAssistantViewModel
import com.example.ui.viewmodel.TalkDeckViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val db = TalkDeckDatabase.getInstance(applicationContext)
        val prefs = PreferencesManager(applicationContext)
        val repo = TalkDeckRepository(db.talkDeckDao(), prefs)
        val viewModel = ViewModelProvider(
            this,
            TalkDeckViewModel.Factory(repo, applicationContext)
        )[TalkDeckViewModel::class.java]
        val aiViewModel = ViewModelProvider(
            this,
            AiAssistantViewModel.Factory()
        )[AiAssistantViewModel::class.java]

        setContent {
            TalkDeckApp(
                viewModel = viewModel,
                aiViewModel = aiViewModel
            )
        }
    }
}
