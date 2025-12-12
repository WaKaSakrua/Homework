package com.example.myhomework2;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import com.example.myhomework2.model.WeatherResponse;
import com.google.gson.Gson;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import java.io.IOException;

public class MainActivity extends Activity {
    // 替换为你的高德地图有效API Key
    private static final String API_KEY = "26fdb2736f60c76bd30b19436c719738";
    private static final String CITY_CODE = "110101"; // 北京东城区
    private static final String REQUEST_URL =
            "https://restapi.amap.com/v3/weather/weatherInfo?city=" + CITY_CODE + "&key=" + API_KEY;

    private TextView tvWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 强制设置窗口背景为白色（兜底）
        getWindow().getDecorView().setBackgroundColor(0xFFFFFFFF);

        // 加载布局
        setContentView(R.layout.activity_main);

        // 初始化文本控件
        tvWeather = findViewById(R.id.tv_weather);
        // 兜底：控件找不到则代码创建
        if (tvWeather == null) {
            tvWeather = new TextView(this);
            tvWeather.setLayoutParams(new android.view.ViewGroup.LayoutParams(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT));
            tvWeather.setBackgroundColor(0xFFFFFFFF);
            tvWeather.setTextColor(0xFF000000);
            tvWeather.setPadding(20, 20, 20, 20);
            tvWeather.setText("控件加载失败，兜底显示");
            setContentView(tvWeather);
        }

        // 发起天气请求
        fetchWeatherData();
    }

    /**
     * 请求并显示天气数据
     */
    private void fetchWeatherData() {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(REQUEST_URL).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                // 主线程更新错误信息
                new Handler(Looper.getMainLooper()).post(() ->
                        tvWeather.setText("请求失败：\n" + e.getMessage())
                );
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful() && response.body() != null) {
                    String json = response.body().string();
                    // 解析并显示数据（主线程）
                    new Handler(Looper.getMainLooper()).post(() -> parseAndShowWeather(json));
                } else {
                    new Handler(Looper.getMainLooper()).post(() ->
                            tvWeather.setText("请求失败，状态码：" + response.code())
                    );
                }
            }
        });
    }

    /**
     * 解析天气数据并显示
     */
    private void parseAndShowWeather(String json) {
        try {
            WeatherResponse response = new Gson().fromJson(json, WeatherResponse.class);
            if (!"1".equals(response.getStatus())) {
                tvWeather.setText("API返回错误：\n" + json);
                return;
            }

            if (response.getLives() == null || response.getLives().isEmpty()) {
                tvWeather.setText("未获取到天气数据\n" + json);
                return;
            }

            // 拼接天气信息
            WeatherResponse.Live live = response.getLives().get(0);
            StringBuilder sb = new StringBuilder();
            sb.append("📍 地区：").append(live.getProvince()).append(" - ").append(live.getCity()).append("\n");
            sb.append("🌤️ 天气：").append(live.getWeather()).append("\n");
            sb.append("🌡️ 温度：").append(live.getTemperature()).append("°C\n");
            sb.append("💨 风向：").append(live.getWinddirection()).append("\n");
            sb.append("🌬️ 风力：").append(live.getWindpower()).append("级\n");
            sb.append("💧 湿度：").append(live.getHumidity()).append("%\n");
            sb.append("\n📅 更新时间：").append(live.getReporttime());

            // 显示最终数据
            tvWeather.setText(sb.toString());

        } catch (Exception e) {
            tvWeather.setText("解析失败：\n" + e.getMessage() + "\n\n原始数据：" + json);
        }
    }
}