package com.example.byoktranslator.presentation.screen.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SettingsScreen() {
    Column() {
        Text("설정화면입니다.")
        Row(){
            Text("프롬프트 프리셋 설정")
            Text("API키 설정")
            Text("파라미터 설정")
        }
        if(false){
            //프롬프트 프리셋 설정 화면
            Text("프리셋 고르기")// 여기 안에서 프리셋 JSON 저장, 불러오기 가능
            Text("ChatML 사용")// 하나로 뭉치고 파싱 다르게
        }

        if(false){
            //API키 설정 화면
            Text("제공사 설정") //Claude, OAI, Google, Custom
            Text("모델 설정") //고르기, 써넣기
            Text("API키 입력")
        }

        if(false){
            //파라미터 설정 화면
            //온도, topp, 기타등등
        }
    }

}