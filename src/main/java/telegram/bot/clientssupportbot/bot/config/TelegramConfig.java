package telegram.bot.clientssupportbot.bot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import telegram.bot.clientssupportbot.bot.MainBot;

@Configuration
public class TelegramConfig {
    @Bean
    public TelegramClient telegramClient(MainBot mainBot) {
        return new OkHttpTelegramClient(mainBot.getBotToken());
    }
}
