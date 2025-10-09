////package top.yclu.boot.schedule.service;
////
////import com.alibaba.fastjson2.JSONObject;
////import jakarta.annotation.Resource;
////import lombok.extern.slf4j.Slf4j;
////import okhttp3.OkHttpClient;
////import okhttp3.Request;
////import okhttp3.Response;
////import org.springframework.beans.factory.annotation.Value;
////import org.springframework.mail.SimpleMailMessage;
////import org.springframework.mail.javamail.JavaMailSender;
////import org.springframework.scheduling.annotation.Scheduled;
////import org.springframework.stereotype.Service;
////
////import java.io.IOException;
////import java.time.LocalDate;
////import java.time.format.DateTimeFormatter;
////
/////**
//// * 每日天气早报服务
//// */
////@Slf4j
////@Service
////public class DailyWeatherService {
////    private final OkHttpClient okHttpClient = new OkHttpClient();
////
////    @Resource
////    private JavaMailSender mailSender;
////
////    // 从配置文件注入参数
////    @Value("${weather.api.key}")
////    private String weatherApiKey;
////
////    @Value("${weather.api.city}")
////    private String cityId;
////
////    @Value("${weather.api.url}")
////    private String weatherApiUrl;
////
////    @Value("${spring.mail.username}")
////    private String fromEmail;
////
////    @Value("${email.recipients}")
////    private String[] toEmails;
////
////
////    /**
////     * 定时任务，每天7:20执行
////     */
////    @Scheduled(cron = "0 46 0 * * ?")
////    public void sendDailyWeather() {
////        try {
////            // 1. 调用和风天气API获取天气预报
////            String weatherResponse = getWeatherData();
////            if (weatherResponse == null) {
////                log.error("【天气早报】获取天气数据失败");
////                return;
////            }
////            // 2. 解析API响应（提取当天天气）
////            JSONObject weatherJson = JSONObject.parseObject(weatherResponse);
////            JSONObject todayWeather = weatherJson.getJSONArray("daily").getJSONObject(0);
////            // 提取天气相关信息
////            // 日期
////            String date = todayWeather.getString("fxDate");
////            // 最高温
////            String tempMax = todayWeather.getString("tempMax");
////            // 最低温
////            String tempMin = todayWeather.getString("tempMin");
////            // 白天天气（如“晴”）
////            String textDay = todayWeather.getString("textDay");
////            // 白天风向
////            String windDirDay = todayWeather.getString("windDirDay");
////            // 白天风力
////            String windScaleDay = todayWeather.getString("windScaleDay");
////
////            // 3. 构造邮件内容
////            String subject = String.format("【每日天气早报】%s 南京天气", LocalDate.parse(date).format(DateTimeFormatter.ofPattern("yyyy年MM月dd日")));
////            String content = String.format("""
////                    📅 日期：%s
////                    🌤️ 天气：%s
////                    🌡️ 温度：%s℃ ~ %s℃
////                    💨 风向：%s
////                    🌬️ 风力：%s级
////                    💡 提示：出门请根据天气增减衣物，注意交通安全！""", date, textDay, tempMin, tempMax, windDirDay, windScaleDay);
////            // 4. 发送邮件
////            sendEmail(subject, content);
////            log.info("【天气早报】邮件发送成功，收件人：{}", String.join(",", toEmails));
////
////        } catch (Exception e) {
////            log.error("【天气早报】执行失败", e);
////        }
////    }
////
////
////    /**
////     * 调用和风天气API,获取3天天气预报
////     *
////     * @return API响应（JSON格式）
////     */
////    private String getWeatherData() throws IOException {
////        // 构造API请求URL（含城市ID和API密钥）
////        String requestUrl = String.format("%s?location=%s&key=%s", weatherApiUrl, cityId, weatherApiKey);
////        Request request = new Request.Builder().url(requestUrl).build();
////        try (Response response = okHttpClient.newCall(request).execute()) {
////            if (response.isSuccessful() && response.body() != null) {
////                return response.body().string();
////            }
////            return null;
////        }
////
////    }
////
////    /**
////     * 发送邮件方法
////     *
////     * @param subject 邮件主题
////     * @param content 邮件内容
////     */
////    private void sendEmail(String subject, String content) {
////        SimpleMailMessage message = new SimpleMailMessage();
////        message.setFrom(fromEmail);
////        message.setTo(toEmails);
////        message.setSubject(subject);
////        message.setText(content);
////        mailSender.send(message);
////    }
////}
//package top.yclu.boot.schedule.service;
//
//import com.alibaba.fastjson2.JSONObject;
//import jakarta.annotation.Resource;
//import lombok.extern.slf4j.Slf4j;
//import okhttp3.OkHttpClient;
//import okhttp3.Request;
//import okhttp3.Response;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//
//import java.io.IOException;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.concurrent.TimeUnit;
//
///**
// * 每日天气早报服务
// */
//@Slf4j
//@Service
//public class DailyWeatherService {
//
//    private final OkHttpClient okHttpClient = new OkHttpClient.Builder()
//            .connectTimeout(10, TimeUnit.SECONDS)
//            .readTimeout(10, TimeUnit.SECONDS)
//            .build();
//
//    @Resource
//    private JavaMailSender mailSender;
//
//    @Value("${weather.api.key}")
//    private String weatherApiKey;
//
//    @Value("${weather.api.city}")
//    private String cityId;
//
//    @Value("${weather.api.url}")
//    private String weatherApiUrl;
//
//    @Value("${spring.mail.username}")
//    private String fromEmail;
//
//    @Value("${email.recipients}")
//    private String[] toEmails;
//
//    /**
//     * 定时任务，每天7:20执行
//     */
//    @Scheduled(cron = "0 58 12 * * ?")
//    public void sendDailyWeather() {
//        log.info("【天气早报】开始执行定时任务");
//        try {
//            // 1. 调用和风天气API获取天气预报
//            String weatherResponse = getWeatherData();
//            if (weatherResponse == null) {
//                log.error("【天气早报】获取天气数据失败");
//                sendErrorEmail("获取天气数据失败，请检查API配置");
//                return;
//            }
//
//            // 2. 解析API响应
//            JSONObject weatherJson = JSONObject.parseObject(weatherResponse);
//
//            // 检查API返回状态
//            if (!"200".equals(weatherJson.getString("code"))) {
//                String errorMsg = weatherJson.getString("message") != null ?
//                        weatherJson.getString("message") : "API返回错误";
//                log.error("【天气早报】API返回错误: {}", errorMsg);
//                sendErrorEmail("天气API返回错误: " + errorMsg);
//                return;
//            }
//
//            JSONObject todayWeather = weatherJson.getJSONArray("daily").getJSONObject(0);
//
//            // 提取天气信息
//            String date = todayWeather.getString("fxDate");
//            String tempMax = todayWeather.getString("tempMax");
//            String tempMin = todayWeather.getString("tempMin");
//            String textDay = todayWeather.getString("textDay");
//            String windDirDay = todayWeather.getString("windDirDay");
//            String windScaleDay = todayWeather.getString("windScaleDay");
//
//            // 3. 构造邮件内容
//            String subject = String.format("【每日天气早报】%s 南京天气",
//                    LocalDate.parse(date).format(DateTimeFormatter.ofPattern("yyyy年MM月dd日")));
//
//            String content = String.format("""
//                    📅 日期：%s
//                    🌤️ 天气：%s
//                    🌡️ 温度：%s℃ ~ %s℃
//                    💨 风向：%s
//                    🌬️ 风力：%s级
//
//                    💡 温馨提示：出门请根据天气增减衣物，注意交通安全！
//
//                    ---
//                    数据来源：和风天气""",
//                    date, textDay, tempMin, tempMax, windDirDay, windScaleDay);
//
//            // 4. 发送邮件
//            sendEmail(subject, content);
//            log.info("【天气早报】邮件发送成功，收件人：{}", String.join(",", toEmails));
//
//        } catch (Exception e) {
//            log.error("【天气早报】执行失败", e);
//            sendErrorEmail("天气早报服务执行异常: " + e.getMessage());
//        }
//    }
//
//    /**
//     * 调用和风天气API
//     */
//    private String getWeatherData() throws IOException {
//        String requestUrl = String.format("%s?location=%s&key=%s", weatherApiUrl, cityId, weatherApiKey);
//        log.info("【天气API】请求URL: {}", requestUrl.replace(weatherApiKey, "***"));
//
//        Request request = new Request.Builder()
//                .url(requestUrl)
//                .addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
//                .build();
//
//        try (Response response = okHttpClient.newCall(request).execute()) {
//            log.info("【天气API】响应状态: {}", response.code());
//
//            if (response.isSuccessful() && response.body() != null) {
//                String responseBody = response.body().string();
//                log.info("【天气API】响应内容: {}", responseBody);
//                return responseBody;
//            } else {
//                log.error("【天气API】请求失败，状态码: {}", response.code());
//                if (response.body() != null) {
//                    String errorBody = response.body().string();
//                    log.error("【天气API】错误信息: {}", errorBody);
//                }
//                return null;
//            }
//        }
//    }
//
//    /**
//     * 发送邮件方法
//     */
//    private void sendEmail(String subject, String content) {
//        try {
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setFrom(fromEmail);
//            message.setTo(toEmails);
//            message.setSubject(subject);
//            message.setText(content);
//            mailSender.send(message);
//        } catch (Exception e) {
//            log.error("【邮件发送】失败", e);
//        }
//    }
//
//    /**
//     * 发送错误通知邮件
//     */
//    private void sendErrorEmail(String errorMsg) {
//        try {
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setFrom(fromEmail);
//            message.setTo(toEmails);
//            message.setSubject("【天气早报异常通知】");
//            message.setText("天气早报服务执行异常：\n\n" + errorMsg + "\n\n请及时检查系统日志。");
//            mailSender.send(message);
//        } catch (Exception e) {
//            log.error("【错误邮件发送】失败", e);
//        }
//    }
//}