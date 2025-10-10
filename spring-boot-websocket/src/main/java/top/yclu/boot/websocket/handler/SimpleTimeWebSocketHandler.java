package top.yclu.boot.websocket.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;


@Slf4j
@Component
public class SimpleTimeWebSocketHandler implements WebSocketHandler {
    // 使用线程安全的 ConcurrentHashMap 存储 WebSocket 会话
    private static final Map<String, WebSocketSession> SESSIONS = new ConcurrentHashMap<>();

    // 日期时间格式化器
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    // 【新增】随机数生成器
    private final Random random = new Random();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        SESSIONS.put(session.getId(), session);
        log.info("新的WebSocket连接建立，会话ID: {}, 当前连接数: {}", session.getId(), SESSIONS.size());
        // 连接建立后立即发送一条欢迎消息
        String welcomeMessage = "🎉 欢迎连接时间推送服务！\n";
        sendMsg(session, welcomeMessage);
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        // 处理客户端发送的消息
        String payload = message.getPayload().toString();
        log.info("收到客户端消息: {}, 会话ID: {}", payload, session.getId());
        if ("ping".equalsIgnoreCase(payload.trim())) {
            sendMsg(session, "pong");
        } else if ("weather".equalsIgnoreCase(payload.trim())) {
            // 添加天气命令处理
            sendMsg(session, getRandomMessage());
        } else if ("status".equalsIgnoreCase(payload.trim())) {
            // 添加状态命令处理
            sendMsg(session, getDeviceStatus());
        } else {
            String response = "收到消息: " + payload + "\n发送 'ping' 测试连接\n发送 'weather' 获取天气\n发送 'status' 获取设备状态";
            sendMsg(session, response);
        }

    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误，会话ID: {}", session.getId(), exception);
        SESSIONS.remove(session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        SESSIONS.remove(session.getId());
        log.info("WebSocket连接关闭，会话ID: {}, 关闭状态: {}, 当前连接数: {}", session.getId(), closeStatus, SESSIONS.size());
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    /**
     * 定时任务：每5秒钟推送当前时间
     */
    @Scheduled(fixedRate = 5000)
    public void sendPeriodicMood() {
        if (SESSIONS.isEmpty()) {
            log.debug("当前没有活跃的WebSocket连接");
            return;
        }
        log.info("开始执行定时时间推送任务，当前连接数: {}", SESSIONS.size());
        String timeInfo = String.format("⏰ %s", LocalDateTime.now().format(timeFormatter));
        // 向所有连接的客户端推送消息
        SESSIONS.values().removeIf(session -> {
            try {
                if (session.isOpen()) {
                    // 调用下面封装的私有方法，向指定的会话发送消息
                    sendMsg(session, timeInfo);
                    // 保留会话
                    return false;
                } else {
                    log.warn("发现已关闭的会话，将其移除: {}", session.getId());
                    // 移除会话
                    return true;
                }
            } catch (Exception e) {
                log.error("发送消息失败，移除会话: {}", session.getId(), e);
                // 移除有问题的会话
                return true;
            }
        });
    }
    /**
     * 【新增】定时任务：每8秒推送随机消息（天气、一言等）
     */
    @Scheduled(fixedRate = 8000)
    public void sendRandomInfo() {
        if (SESSIONS.isEmpty()) {
            log.debug("当前没有活跃的WebSocket连接");
            return;
        }
        log.info("开始执行随机消息推送任务，当前连接数: {}", SESSIONS.size());
        String randomMessage = getRandomMessage();
        // 向所有连接的客户端推送消息
        SESSIONS.values().removeIf(session -> {
            try {
                if (session.isOpen()) {
                    sendMsg(session, randomMessage);
                    return false;
                } else {
                    log.warn("发现已关闭的会话，将其移除: {}", session.getId());
                    return true;
                }
            } catch (Exception e) {
                log.error("发送随机消息失败，移除会话: {}", session.getId(), e);
                return true;
            }
        });
    }

    /**
     * 【新增】获取随机消息内容（天气、随机一言等）
     */
    private String getRandomMessage() {
        String[] messages = {
                "🌤️ 今日天气：晴，温度 25°C，适宜外出",
                "💭 随机一言：人生没有白走的路，每一步都算数",
                "📚 学习提示：坚持每天学习，积累就是力量",
                "🌟 励志语录：成功的秘诀在于坚持到最后一刻",
                "🌧️ 天气提醒：明天有雨，记得带伞",
                "💡 温馨提示：合理安排时间，注意休息"
        };
        return messages[random.nextInt(messages.length)];
    }
    /**
     * 【新增】定时任务：每10秒推送设备状态
     */
    @Scheduled(fixedRate = 10000)
    public void sendDeviceMonitor() {
        if (SESSIONS.isEmpty()) {
            log.debug("当前没有活跃的WebSocket连接");
            return;
        }
        log.info("开始执行设备监控推送任务，当前连接数: {}", SESSIONS.size());
        String deviceStatus = getDeviceStatus();
        // 向所有连接的客户端推送消息
        SESSIONS.values().removeIf(session -> {
            try {
                if (session.isOpen()) {
                    sendMsg(session, deviceStatus);
                    return false;
                } else {
                    log.warn("发现已关闭的会话，将其移除: {}", session.getId());
                    return true;
                }
            } catch (Exception e) {
                log.error("发送设备状态失败，移除会话: {}", session.getId(), e);
                return true;
            }
        });
    }

    /**
     * 【新增】获取模拟设备状态
     */
    private String getDeviceStatus() {
        // 模拟CPU占用率 (20% - 90%)
        int cpuUsage = 20 + random.nextInt(70);
        // 模拟内存占用率 (30% - 85%)
        int memoryUsage = 30 + random.nextInt(55);
        // 模拟磁盘使用率 (40% - 95%)
        int diskUsage = 40 + random.nextInt(55);

        return String.format(
                "🖥️ 设备监控报告:\n" +
                        "📊 CPU 占用率: %d%%\n" +
                        "💾 内存占用率: %d%%\n" +
                        "💿 磁盘使用率: %d%%\n" +
                        "⏰ 报告时间: %s",
                cpuUsage, memoryUsage, diskUsage,
                LocalDateTime.now().format(timeFormatter)
        );
    }

    /**
     * 发送消息到指定的WebSocket会话
     *
     * @param session WebSocket会话
     * @param message 要发送的消息
     */
    private void sendMsg(WebSocketSession session, String message) {
        try {
            if (session.isOpen()) {
                TextMessage textMessage = new TextMessage(message);
                session.sendMessage(textMessage);
                log.debug("消息发送成功，会话ID: {}", session.getId());
            }
        } catch (Exception e) {
            log.error("发送消息失败，会话ID: {}", session.getId(), e);
        }
    }
}