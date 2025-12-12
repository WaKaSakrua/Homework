package com.example.myhomework2.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherResponse {
    @SerializedName("status")
    private String status;

    @SerializedName("lives")
    private List<Live> lives;

    // Getters
    public String getStatus() { return status; }
    public List<Live> getLives() { return lives; }

    // 实时天气实体
    public static class Live {
        @SerializedName("province")
        private String province;
        @SerializedName("city")
        private String city;
        @SerializedName("weather")
        private String weather;
        @SerializedName("temperature")
        private String temperature;
        @SerializedName("winddirection")
        private String winddirection;
        @SerializedName("windpower")
        private String windpower;
        @SerializedName("humidity")
        private String humidity;
        @SerializedName("reporttime")
        private String reporttime;

        // Getters
        public String getProvince() { return province; }
        public String getCity() { return city; }
        public String getWeather() { return weather; }
        public String getTemperature() { return temperature; }
        public String getWinddirection() { return winddirection; }
        public String getWindpower() { return windpower; }
        public String getHumidity() { return humidity; }
        public String getReporttime() { return reporttime; }
    }
}