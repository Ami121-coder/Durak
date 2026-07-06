package com.badlogic.gdx.backends.android.keyboardheight;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.graphics.b;
import androidx.core.view.h0;
import androidx.core.view.k1;
import androidx.core.view.x0;

/* loaded from: classes.dex */
public class AndroidXKeyboardHeightProvider implements KeyboardHeightProvider {
    private static int keyboardLandscapeHeight;
    private static int keyboardPortraitHeight;
    private final Activity activity;
    private KeyboardHeightObserver observer;
    private View view;

    public AndroidXKeyboardHeightProvider(Activity activity) {
        this.activity = activity;
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider
    public void close() {
        x0.w0(this.view, null);
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider
    public int getKeyboardLandscapeHeight() {
        return keyboardLandscapeHeight;
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider
    public int getKeyboardPortraitHeight() {
        return keyboardPortraitHeight;
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider
    public void setKeyboardHeightObserver(KeyboardHeightObserver keyboardHeightObserver) {
        this.observer = keyboardHeightObserver;
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider
    public void start() {
        View findViewById = this.activity.findViewById(R.id.content);
        this.view = findViewById;
        x0.w0(findViewById, new h0() { // from class: com.badlogic.gdx.backends.android.keyboardheight.AndroidXKeyboardHeightProvider.1
            @Override // androidx.core.view.h0
            public k1 onApplyWindowInsets(View view, k1 k1Var) {
                if (AndroidXKeyboardHeightProvider.this.observer == null) {
                    return k1Var;
                }
                int i4 = AndroidXKeyboardHeightProvider.this.activity.getResources().getConfiguration().orientation;
                if (k1Var.o(k1.m.b())) {
                    b f4 = k1Var.f(k1.m.b());
                    if (i4 == 1) {
                        int unused = AndroidXKeyboardHeightProvider.keyboardPortraitHeight = f4.f4577d;
                    } else {
                        int unused2 = AndroidXKeyboardHeightProvider.keyboardLandscapeHeight = f4.f4577d;
                    }
                    AndroidXKeyboardHeightProvider.this.observer.onKeyboardHeightChanged(f4.f4577d, k1Var.f(-1).a, k1Var.f(-1).f4576c, i4);
                } else {
                    AndroidXKeyboardHeightProvider.this.observer.onKeyboardHeightChanged(0, 0, 0, i4);
                }
                return k1Var;
            }
        });
    }
}
