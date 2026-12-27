package com.pantheon.tv;

import org.json.JSONObject;

/** Open-Meteo, with Japanese WMO descriptions and regional presets. */
final class Weather {
    private Weather() {}
    static double[] location(String key, double lat, double lon) {
        switch (key) {
            case "sapporo": return new double[]{43.06,141.35};
            case "sendai": return new double[]{38.27,140.87};
            case "saitama": return new double[]{35.86,139.65};
            case "yokohama": return new double[]{35.44,139.64};
            case "nagoya": return new double[]{35.18,136.91};
            case "osaka": return new double[]{34.69,135.50};
            case "hiroshima": return new double[]{34.39,132.46};
            case "fukuoka": return new double[]{33.59,130.40};
            case "naha": return new double[]{26.21,127.68};
            case "custom": return new double[]{lat,lon};
            default: return new double[]{35.68,139.69};
        }
    }
    static String fetch(double lat, double lon, String units) throws Exception {
        JSONObject w = new JSONObject(Net.get("https://api.open-meteo.com/v1/forecast?latitude=" + lat
                + "&longitude=" + lon + "&current=temperature_2m,weather_code"
                + "&daily=temperature_2m_max,temperature_2m_min&timezone=auto&forecast_days=1"
                + "&temperature_unit=" + (units.equals("F") ? "fahrenheit" : "celsius")));
        JSONObject cur = w.getJSONObject("current"), day = w.getJSONObject("daily");
        String unit = units.equals("F") ? "°F" : "°C";
        return Math.round(cur.getDouble("temperature_2m")) + unit + " " + describe(cur.getInt("weather_code"))
                + "\n最高 " + Math.round(day.getJSONArray("temperature_2m_max").getDouble(0))
                + "° / 最低 " + Math.round(day.getJSONArray("temperature_2m_min").getDouble(0)) + "°";
    }
    private static String describe(int code) {
        if (code == 0) return "快晴";
        if (code == 1) return "晴れ";
        if (code == 2) return "晴れ時々曇り";
        if (code == 3) return "曇り";
        if (code == 45 || code == 48) return "霧";
        if (code >= 51 && code <= 57) return "霧雨";
        if (code >= 61 && code <= 67) return "雨";
        if (code >= 71 && code <= 77) return "雪";
        if (code >= 80 && code <= 82) return "にわか雨";
        if (code == 85 || code == 86) return "にわか雪";
        if (code >= 95) return "雷雨";
        return "不明";
    }
}
