package com.example.hellosample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hellosample.ui.theme.HelloSampleTheme

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			HelloSampleTheme {
				GreetingScreen(
					// エッジツーエッジ対応。
					modifier = Modifier.safeDrawingPadding()
				)
			}
		}
	}
}

@Composable
fun GreetingScreen(modifier: Modifier = Modifier) {
	var nameInput by remember { mutableStateOf("") }
//	var nameInput = ""
	var greetingText by remember { mutableStateOf("") }
//	var greetingText = ""

	Column(
		modifier = modifier
			// 表示領域を最大限拡張。
			.fillMaxSize()
			// 余白を16dp設定。
			.padding(16.dp),
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		// テキストラベルの表示。
		Text(
			text = "お名前を入力してください。",
			// 文字スタイルを標準本文テキストのものに設定。
			style = MaterialTheme.typography.bodyLarge
		)

		// 名前の入力欄の表示。
		OutlinedTextField(
			value = nameInput,
			onValueChange = { nameInput = it },
			// 横幅を最大に設定。
			modifier = Modifier.fillMaxWidth(),
			// 1行入力に設定。
			singleLine = true
		)

		// ボタンの表示。
		Button(
			onClick = {
				greetingText = "${nameInput}さん、こんにちは!"
			},
			// ボタンの色を設定。ボタンの色設定は、ButtonColorsオブジェクトを渡す。
			colors = ButtonDefaults.buttonColors( // ButtonColorsを生成する関数。
				// ボタンの背景色を設定。
				containerColor = Color(0xFF6750A4)
			),
			// ボタンの形状を角丸に設定。
			shape = RoundedCornerShape(20.dp),
			// 横幅を最大に設定。
			modifier = Modifier.fillMaxWidth()
		) {
			// ボタンのラベルを設定。
			Text(text = "表示")
		}

		if(greetingText.isNotEmpty()) {
			Text(
				text = greetingText,
				// 文字スタイルをセクションの中見出しのものに設定。
				style = MaterialTheme.typography.titleMedium
			)
		}
	}
}

@Preview(showBackground = true)
@Composable
fun GreetingScreenPreview() {
	HelloSampleTheme {
		GreetingScreen()
	}
}
