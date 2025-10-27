package enums;

import baseСlasses.BasePage.TextEnum;
import lombok.Getter;

@Getter
public enum YouTubeTestTexts implements TextEnum {

    HOME_PAGE_YOUTUBE_TITLE("YouTube"),
    
    CHANNEL_PAGE_MODAL_SIGN_IN_BUTTON("Увійти", "Войти", "Sign in");
    
    private final String[] texts;

    YouTubeTestTexts() {
        this.texts = new String[0];
    }

    YouTubeTestTexts(String... texts) {
        this.texts = texts;
    }

    @Override
    public String getText() {
        return texts[0];
    }

    public String[] getAllTexts() {
        return texts;
    }
}
