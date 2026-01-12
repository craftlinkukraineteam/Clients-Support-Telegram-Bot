package telegram.bot.clientssupportbot.bot.command;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import telegram.bot.clientssupportbot.bot.events.MessageEvent;

import java.util.ArrayList;
import java.util.List;

@Component
public class LanguageCommand implements Command {
    private final ApplicationEventPublisher applicationEventPublisher;

    public LanguageCommand(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher  = applicationEventPublisher;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || update.getMessage().hasText()) {
            return false;
        }

        return update.getMessage().getText().equals("/about");
    }

    @Override
    public void handle(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();
            SendMessage message = SendMessage
                    .builder()
                    .chatId(chatId)
                    .text("Будь ласка, оберіть мову, якою Вам зручно спілкуватися")
                    .replyMarkup(languageInline())
                    .build();
            applicationEventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    private InlineKeyboardMarkup languageInline() {
        List<InlineKeyboardRow> rows = new ArrayList<>();
        rows.add(new InlineKeyboardRow(InlineKeyboardButton
                .builder()
                .text("Українська")
                .callbackData("lang_ua")
                .build()
        ));
        rows.add(new InlineKeyboardRow(InlineKeyboardButton
                .builder()
                .text("English")
                .callbackData("lang_en")
                .build()
        ));
        rows.add(new InlineKeyboardRow(InlineKeyboardButton
                .builder()
                .text("Polska")
                .callbackData("lang_pl")
                .build()
        ));
        rows.add(new InlineKeyboardRow(InlineKeyboardButton
                .builder()
                .text("Arabic")
                .callbackData("lang_arb")
                .build()
        ));
        return InlineKeyboardMarkup
                .builder()
                .keyboard(rows)
                .build();
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}
