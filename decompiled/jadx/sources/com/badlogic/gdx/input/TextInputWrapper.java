package com.badlogic.gdx.input;

/* loaded from: classes.dex */
public interface TextInputWrapper {
    int getSelectionEnd();

    int getSelectionStart();

    String getText();

    void setPosition(int i4);

    void setText(String str);

    boolean shouldClose();
}
