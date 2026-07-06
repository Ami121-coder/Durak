package com.badlogic.gdx.backends.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AndroidHaptics {
    private AudioAttributes audioAttributes;
    private boolean hapticsSupport;
    private final Vibrator vibrator;
    private boolean vibratorSupport;

    /* renamed from: com.badlogic.gdx.backends.android.AndroidHaptics$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$Input$VibrationType;

        static {
            int[] iArr = new int[Input.VibrationType.values().length];
            $SwitchMap$com$badlogic$gdx$Input$VibrationType = iArr;
            try {
                iArr[Input.VibrationType.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$VibrationType[Input.VibrationType.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$VibrationType[Input.VibrationType.HEAVY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AndroidHaptics(Context context) {
        boolean hasAmplitudeControl;
        this.vibratorSupport = false;
        this.hapticsSupport = false;
        Vibrator vibrator = (Vibrator) context.getSystemService(Application.s("ң"));
        this.vibrator = vibrator;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        this.vibratorSupport = true;
        if (Build.VERSION.SDK_INT >= 29) {
            hasAmplitudeControl = vibrator.hasAmplitudeControl();
            if (hasAmplitudeControl) {
                this.hapticsSupport = true;
            }
            this.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(14).build();
        }
    }

    public boolean hasHapticsSupport() {
        return this.hapticsSupport;
    }

    public boolean hasVibratorAvailable() {
        return this.vibratorSupport;
    }

    @SuppressLint({"MissingPermission"})
    public void vibrate(int i4) {
        VibrationEffect createOneShot;
        if (this.vibratorSupport) {
            if (Build.VERSION.SDK_INT < 26) {
                this.vibrator.vibrate(i4);
                return;
            }
            Vibrator vibrator = this.vibrator;
            createOneShot = VibrationEffect.createOneShot(i4, -1);
            vibrator.vibrate(createOneShot);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void vibrate(int i4, int i5, boolean z4) {
        VibrationEffect createOneShot;
        if (!this.hapticsSupport) {
            if (z4) {
                vibrate(i4);
            }
        } else {
            int clamp = MathUtils.clamp(i5, 0, 255);
            if (Build.VERSION.SDK_INT >= 26) {
                Vibrator vibrator = this.vibrator;
                createOneShot = VibrationEffect.createOneShot(i4, clamp);
                vibrator.vibrate(createOneShot);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public void vibrate(Input.VibrationType vibrationType) {
        VibrationEffect createPredefined;
        if (!this.hapticsSupport || Build.VERSION.SDK_INT < 29) {
            return;
        }
        int i4 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$Input$VibrationType[vibrationType.ordinal()];
        int i5 = 2;
        if (i4 != 1) {
            if (i4 == 2) {
                i5 = 0;
            } else {
                if (i4 != 3) {
                    throw new IllegalArgumentException(Application.s("Ҥ") + vibrationType);
                }
                i5 = 5;
            }
        }
        Vibrator vibrator = this.vibrator;
        createPredefined = VibrationEffect.createPredefined(i5);
        vibrator.vibrate(createPredefined, this.audioAttributes);
    }
}
