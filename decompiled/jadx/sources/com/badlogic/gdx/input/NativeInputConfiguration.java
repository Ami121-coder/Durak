package com.badlogic.gdx.input;

import com.badlogic.gdx.Input;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class NativeInputConfiguration {
    private Integer maxLength;
    private TextInputWrapper textInputWrapper;
    private Input.InputStringValidator validator;
    private Input.OnscreenKeyboardType type = Input.OnscreenKeyboardType.Default;
    private boolean preventCorrection = false;
    private boolean isMultiLine = false;
    private String placeholder = "";
    private boolean showPasswordButton = false;
    private String[] autoComplete = null;

    public String[] getAutoComplete() {
        return this.autoComplete;
    }

    public Integer getMaxLength() {
        return this.maxLength;
    }

    public String getPlaceholder() {
        return this.placeholder;
    }

    public TextInputWrapper getTextInputWrapper() {
        return this.textInputWrapper;
    }

    public Input.OnscreenKeyboardType getType() {
        return this.type;
    }

    public Input.InputStringValidator getValidator() {
        return this.validator;
    }

    public boolean isMultiLine() {
        return this.isMultiLine;
    }

    public boolean isPreventCorrection() {
        return this.preventCorrection;
    }

    public boolean isShowPasswordButton() {
        return this.showPasswordButton;
    }

    public NativeInputConfiguration setAutoComplete(String[] strArr) {
        this.autoComplete = strArr;
        return this;
    }

    public NativeInputConfiguration setMaxLength(Integer num) {
        this.maxLength = num;
        return this;
    }

    public NativeInputConfiguration setMultiLine(boolean z4) {
        this.isMultiLine = z4;
        return this;
    }

    public NativeInputConfiguration setPlaceholder(String str) {
        this.placeholder = str;
        return this;
    }

    public NativeInputConfiguration setPreventCorrection(boolean z4) {
        this.preventCorrection = z4;
        return this;
    }

    public NativeInputConfiguration setShowPasswordButton(boolean z4) {
        this.showPasswordButton = z4;
        return this;
    }

    public NativeInputConfiguration setTextInputWrapper(TextInputWrapper textInputWrapper) {
        this.textInputWrapper = textInputWrapper;
        return this;
    }

    public NativeInputConfiguration setType(Input.OnscreenKeyboardType onscreenKeyboardType) {
        this.type = onscreenKeyboardType;
        return this;
    }

    public NativeInputConfiguration setValidator(Input.InputStringValidator inputStringValidator) {
        this.validator = inputStringValidator;
        return this;
    }

    public void validate() {
        Input.OnscreenKeyboardType onscreenKeyboardType = this.type;
        String s4 = onscreenKeyboardType == null ? Application.s("\u09c6") : null;
        if (this.textInputWrapper == null) {
            s4 = Application.s("ে");
        }
        if (this.showPasswordButton && onscreenKeyboardType != Input.OnscreenKeyboardType.Password) {
            s4 = Application.s("ৈ");
        }
        if (this.placeholder == null) {
            s4 = Application.s("\u09c9");
        }
        String[] strArr = this.autoComplete;
        if (strArr != null && onscreenKeyboardType != Input.OnscreenKeyboardType.Default) {
            s4 = Application.s("\u09ca");
        }
        if (strArr != null && this.isMultiLine) {
            s4 = Application.s("ো");
        }
        if (s4 == null) {
            return;
        }
        throw new IllegalArgumentException(Application.s("ৌ") + s4);
    }
}
