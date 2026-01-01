package com.example.byoktranslator.presentation.screen.template

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun TemplateScreen() {
    Column() {
        Text("프롬프트 설정 화면입니다.")
        Row(){
            Text("프리셋 편집")
            Text("변수/토글 설정")
        }

        //대충 리스식 프롬프트편집화면...
    }
}