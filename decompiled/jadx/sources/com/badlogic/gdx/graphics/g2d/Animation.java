package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.reflect.ArrayReflection;

/* loaded from: classes.dex */
public class Animation<T> {
    private float animationDuration;
    private float frameDuration;
    T[] keyFrames;
    private int lastFrameNumber;
    private float lastStateTime;
    private PlayMode playMode;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.graphics.g2d.Animation$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode;

        static {
            int[] iArr = new int[PlayMode.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode = iArr;
            try {
                iArr[PlayMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[PlayMode.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[PlayMode.LOOP_PINGPONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[PlayMode.LOOP_RANDOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[PlayMode.REVERSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[PlayMode.LOOP_REVERSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum PlayMode {
        NORMAL,
        REVERSED,
        LOOP,
        LOOP_REVERSED,
        LOOP_PINGPONG,
        LOOP_RANDOM
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Animation(float f4, Array<? extends T> array) {
        this.playMode = PlayMode.NORMAL;
        this.frameDuration = f4;
        Object[] objArr = (Object[]) ArrayReflection.newInstance(array.items.getClass().getComponentType(), array.size);
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = array.get(i5);
        }
        setKeyFrames(objArr);
    }

    public Animation(float f4, Array<? extends T> array, PlayMode playMode) {
        this(f4, array);
        setPlayMode(playMode);
    }

    public Animation(float f4, T... tArr) {
        this.playMode = PlayMode.NORMAL;
        this.frameDuration = f4;
        setKeyFrames(tArr);
    }

    public float getAnimationDuration() {
        return this.animationDuration;
    }

    public float getFrameDuration() {
        return this.frameDuration;
    }

    public T getKeyFrame(float f4) {
        return this.keyFrames[getKeyFrameIndex(f4)];
    }

    public T getKeyFrame(float f4, boolean z4) {
        PlayMode playMode;
        PlayMode playMode2;
        PlayMode playMode3 = this.playMode;
        if (z4 && (playMode3 == (playMode2 = PlayMode.NORMAL) || playMode3 == PlayMode.REVERSED)) {
            if (playMode3 == playMode2) {
                this.playMode = PlayMode.LOOP;
            } else {
                this.playMode = PlayMode.LOOP_REVERSED;
            }
        } else if (!z4 && playMode3 != PlayMode.NORMAL && playMode3 != (playMode = PlayMode.REVERSED)) {
            if (playMode3 == PlayMode.LOOP_REVERSED) {
                this.playMode = playMode;
            } else {
                this.playMode = PlayMode.LOOP;
            }
        }
        T keyFrame = getKeyFrame(f4);
        this.playMode = playMode3;
        return keyFrame;
    }

    public int getKeyFrameIndex(float f4) {
        if (this.keyFrames.length == 1) {
            return 0;
        }
        int i4 = (int) (f4 / this.frameDuration);
        switch (AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$Animation$PlayMode[this.playMode.ordinal()]) {
            case 1:
                i4 = Math.min(this.keyFrames.length - 1, i4);
                break;
            case 2:
                i4 %= this.keyFrames.length;
                break;
            case 3:
                T[] tArr = this.keyFrames;
                i4 %= (tArr.length * 2) - 2;
                if (i4 >= tArr.length) {
                    i4 = (tArr.length - 2) - (i4 - tArr.length);
                    break;
                }
                break;
            case 4:
                if (((int) (this.lastStateTime / this.frameDuration)) == i4) {
                    i4 = this.lastFrameNumber;
                    break;
                } else {
                    i4 = MathUtils.random(this.keyFrames.length - 1);
                    break;
                }
            case 5:
                i4 = Math.max((this.keyFrames.length - i4) - 1, 0);
                break;
            case 6:
                T[] tArr2 = this.keyFrames;
                i4 = (tArr2.length - (i4 % tArr2.length)) - 1;
                break;
        }
        this.lastFrameNumber = i4;
        this.lastStateTime = f4;
        return i4;
    }

    public T[] getKeyFrames() {
        return this.keyFrames;
    }

    public PlayMode getPlayMode() {
        return this.playMode;
    }

    public boolean isAnimationFinished(float f4) {
        return this.keyFrames.length - 1 < ((int) (f4 / this.frameDuration));
    }

    public void setFrameDuration(float f4) {
        this.frameDuration = f4;
        this.animationDuration = this.keyFrames.length * f4;
    }

    protected void setKeyFrames(T... tArr) {
        this.keyFrames = tArr;
        this.animationDuration = tArr.length * this.frameDuration;
    }

    public void setPlayMode(PlayMode playMode) {
        this.playMode = playMode;
    }
}
