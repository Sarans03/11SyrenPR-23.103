package com.example.a11syrenpr_23103;


import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Получаем ссылку на кота
        ImageView catImageView = findViewById(R.id.cat);
        // Анимация для кота
        Animation catAnimation = AnimationUtils.loadAnimation(this, R.anim.cat_animation);
        // Присоединяем анимацию
        catImageView.startAnimation(catAnimation);

        // Получаем ссылку на солнце
        ImageView sunImageView = findViewById(R.id.sun);
        // Анимация для восхода солнца
        Animation sunRiseAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_rise);
        // Подключаем анимацию к нужному View
        sunImageView.startAnimation(sunRiseAnimation);

        // Получаем ссылку на часы
        ImageView clockImageView = findViewById(R.id.clock);
        // Анимация для вращения часов
        Animation clockTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.clock_turn);
        // Присоединяем анимацию
        clockImageView.startAnimation(clockTurnAnimation);

        // Получаем ссылку на часовую стрелку
        ImageView hourImageView = findViewById(R.id.hour_hand);
        // Анимация для стрелки
        Animation hourTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.hour_turn);
        // Присоединяем анимацию
        hourImageView.startAnimation(hourTurnAnimation);
    }
}