package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.google.android.play.core.common.Application;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ParticleEmitter {
    private static final int UPDATE_ANGLE = 2;
    private static final int UPDATE_GRAVITY = 32;
    private static final int UPDATE_ROTATION = 4;
    private static final int UPDATE_SCALE = 1;
    private static final int UPDATE_SPRITE = 128;
    private static final int UPDATE_TINT = 64;
    private static final int UPDATE_VELOCITY = 8;
    private static final int UPDATE_WIND = 16;
    private float accumulator;
    private boolean[] active;
    private int activeCount;
    private boolean additive;
    private boolean aligned;
    private boolean allowCompletion;
    private ScaledNumericValue angleValue;
    private boolean attached;
    private boolean behind;
    private BoundingBox bounds;
    boolean cleansUpBlendFunction;
    private boolean continuous;
    private float delay;
    private float delayTimer;
    private RangedNumericValue delayValue;
    public float duration;
    public float durationTimer;
    private RangedNumericValue durationValue;
    private int emission;
    private int emissionDelta;
    private int emissionDiff;
    private ScaledNumericValue emissionValue;
    private boolean firstUpdate;
    private boolean flipX;
    private boolean flipY;
    private ScaledNumericValue gravityValue;
    private Array<String> imagePaths;
    private int life;
    private int lifeDiff;
    private int lifeOffset;
    private int lifeOffsetDiff;
    private IndependentScaledNumericValue lifeOffsetValue;
    private IndependentScaledNumericValue lifeValue;
    private int maxParticleCount;
    private int minParticleCount;
    private RangedNumericValue[] motionValues;
    private String name;
    private Particle[] particles;
    private boolean premultipliedAlpha;
    private ScaledNumericValue rotationValue;
    private float spawnHeight;
    private float spawnHeightDiff;
    private ScaledNumericValue spawnHeightValue;
    private SpawnShapeValue spawnShapeValue;
    private float spawnWidth;
    private float spawnWidthDiff;
    private ScaledNumericValue spawnWidthValue;
    private SpriteMode spriteMode;
    private Array<Sprite> sprites;
    private GradientColorValue tintValue;
    private ScaledNumericValue transparencyValue;
    private int updateFlags;
    private ScaledNumericValue velocityValue;
    private ScaledNumericValue windValue;

    /* renamed from: x, reason: collision with root package name */
    private float f8781x;
    private RangedNumericValue xOffsetValue;
    private ScaledNumericValue xScaleValue;
    private RangedNumericValue[] xSizeValues;

    /* renamed from: y, reason: collision with root package name */
    private float f8782y;
    private RangedNumericValue yOffsetValue;
    private ScaledNumericValue yScaleValue;
    private RangedNumericValue[] ySizeValues;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.graphics.g2d.ParticleEmitter$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnEllipseSide;
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnShape;
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode;

        static {
            int[] iArr = new int[SpawnShape.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnShape = iArr;
            try {
                iArr[SpawnShape.square.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnShape[SpawnShape.ellipse.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnShape[SpawnShape.line.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SpawnEllipseSide.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnEllipseSide = iArr2;
            try {
                iArr2[SpawnEllipseSide.top.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnEllipseSide[SpawnEllipseSide.bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[SpriteMode.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode = iArr3;
            try {
                iArr3[SpriteMode.single.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode[SpriteMode.animated.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode[SpriteMode.random.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class GradientColorValue extends ParticleValue {
        private static float[] temp = new float[4];
        private float[] colors = {1.0f, 1.0f, 1.0f};
        float[] timeline = {0.0f};

        public GradientColorValue() {
            this.alwaysActive = true;
        }

        public float[] getColor(float f4) {
            float[] fArr = this.timeline;
            int length = fArr.length;
            int i4 = 0;
            int i5 = 1;
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                }
                if (fArr[i5] > f4) {
                    break;
                }
                i4 = i5;
                i5++;
            }
            float f5 = fArr[i4];
            int i6 = i4 * 3;
            float[] fArr2 = this.colors;
            float f6 = fArr2[i6];
            float f7 = fArr2[i6 + 1];
            float f8 = fArr2[i6 + 2];
            if (i5 == -1) {
                float[] fArr3 = temp;
                fArr3[0] = f6;
                fArr3[1] = f7;
                fArr3[2] = f8;
                return fArr3;
            }
            float f9 = (f4 - f5) / (fArr[i5] - f5);
            int i7 = i5 * 3;
            float[] fArr4 = temp;
            fArr4[0] = f6 + ((fArr2[i7] - f6) * f9);
            fArr4[1] = f7 + ((fArr2[i7 + 1] - f7) * f9);
            fArr4[2] = f8 + ((fArr2[i7 + 2] - f8) * f9);
            return fArr4;
        }

        public float[] getColors() {
            return this.colors;
        }

        public float[] getTimeline() {
            return this.timeline;
        }

        public void load(GradientColorValue gradientColorValue) {
            super.load((ParticleValue) gradientColorValue);
            float[] fArr = new float[gradientColorValue.colors.length];
            this.colors = fArr;
            System.arraycopy(gradientColorValue.colors, 0, fArr, 0, fArr.length);
            float[] fArr2 = new float[gradientColorValue.timeline.length];
            this.timeline = fArr2;
            System.arraycopy(gradientColorValue.timeline, 0, fArr2, 0, fArr2.length);
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (!this.active) {
                return;
            }
            this.colors = new float[ParticleEmitter.readInt(bufferedReader, Application.s("ٵ"))];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                float[] fArr = this.colors;
                if (i5 >= fArr.length) {
                    break;
                }
                fArr[i5] = ParticleEmitter.readFloat(bufferedReader, Application.s("ٶ") + i5);
                i5++;
            }
            this.timeline = new float[ParticleEmitter.readInt(bufferedReader, Application.s("ٷ"))];
            while (true) {
                float[] fArr2 = this.timeline;
                if (i4 >= fArr2.length) {
                    return;
                }
                fArr2[i4] = ParticleEmitter.readFloat(bufferedReader, Application.s("ٸ") + i4);
                i4++;
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            String s4;
            super.save(writer);
            if (this.active) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("ٹ"));
                sb.append(this.colors.length);
                String s5 = Application.s("ٺ");
                sb.append(s5);
                writer.write(sb.toString());
                int i4 = 0;
                while (true) {
                    int length = this.colors.length;
                    s4 = Application.s("ٻ");
                    if (i4 >= length) {
                        break;
                    }
                    writer.write(Application.s("ٶ") + i4 + s4 + this.colors[i4] + s5);
                    i4++;
                }
                writer.write(Application.s("ټ") + this.timeline.length + s5);
                for (int i5 = 0; i5 < this.timeline.length; i5++) {
                    writer.write(Application.s("ٸ") + i5 + s4 + this.timeline[i5] + s5);
                }
            }
        }

        public void setColors(float[] fArr) {
            this.colors = fArr;
        }

        public void setTimeline(float[] fArr) {
            this.timeline = fArr;
        }
    }

    /* loaded from: classes.dex */
    public static class IndependentScaledNumericValue extends ScaledNumericValue {
        boolean independent;

        public boolean isIndependent() {
            return this.independent;
        }

        public void load(IndependentScaledNumericValue independentScaledNumericValue) {
            super.load((ScaledNumericValue) independentScaledNumericValue);
            this.independent = independentScaledNumericValue.independent;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ScaledNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (bufferedReader.markSupported()) {
                bufferedReader.mark(100);
            }
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                throw new IOException(Application.s("ړ"));
            }
            if (readLine.contains(Application.s("ڐ"))) {
                this.independent = Boolean.parseBoolean(ParticleEmitter.readString(readLine));
                return;
            }
            if (bufferedReader.markSupported()) {
                bufferedReader.reset();
                return;
            }
            com.badlogic.gdx.Application application = Gdx.app;
            String s4 = Application.s("ڑ");
            String s5 = Application.s("ڒ");
            application.error(s4, s5);
            throw new IOException(s5);
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ScaledNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            super.save(writer);
            writer.write(Application.s("ڔ") + this.independent + Application.s("ڕ"));
        }

        public void set(IndependentScaledNumericValue independentScaledNumericValue) {
            super.set((ScaledNumericValue) independentScaledNumericValue);
            this.independent = independentScaledNumericValue.independent;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ScaledNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue
        public void set(RangedNumericValue rangedNumericValue) {
            if (rangedNumericValue instanceof IndependentScaledNumericValue) {
                set((IndependentScaledNumericValue) rangedNumericValue);
            } else {
                super.set(rangedNumericValue);
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ScaledNumericValue
        public void set(ScaledNumericValue scaledNumericValue) {
            if (scaledNumericValue instanceof IndependentScaledNumericValue) {
                set((IndependentScaledNumericValue) scaledNumericValue);
            } else {
                super.set(scaledNumericValue);
            }
        }

        public void setIndependent(boolean z4) {
            this.independent = z4;
        }
    }

    /* loaded from: classes.dex */
    public static class NumericValue extends ParticleValue {
        private float value;

        public float getValue() {
            return this.value;
        }

        public void load(NumericValue numericValue) {
            super.load((ParticleValue) numericValue);
            this.value = numericValue.value;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (this.active) {
                this.value = ParticleEmitter.readFloat(bufferedReader, Application.s("ږ"));
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            super.save(writer);
            if (this.active) {
                writer.write(Application.s("ڗ") + this.value + Application.s("ژ"));
            }
        }

        public void setValue(float f4) {
            this.value = f4;
        }
    }

    /* loaded from: classes.dex */
    public static class Particle extends Sprite {
        protected float angle;
        protected float angleCos;
        protected float angleDiff;
        protected float angleSin;
        protected int currentLife;
        protected int frame;
        protected float gravity;
        protected float gravityDiff;
        protected int life;
        protected float rotation;
        protected float rotationDiff;
        protected float[] tint;
        protected float transparency;
        protected float transparencyDiff;
        protected float velocity;
        protected float velocityDiff;
        protected float wind;
        protected float windDiff;
        protected float xScale;
        protected float xScaleDiff;
        protected float yScale;
        protected float yScaleDiff;

        public Particle(Sprite sprite) {
            super(sprite);
        }
    }

    /* loaded from: classes.dex */
    public static class ParticleValue {
        boolean active;
        boolean alwaysActive;

        public boolean isActive() {
            return this.alwaysActive || this.active;
        }

        public boolean isAlwaysActive() {
            return this.alwaysActive;
        }

        public void load(ParticleValue particleValue) {
            this.active = particleValue.active;
            this.alwaysActive = particleValue.alwaysActive;
        }

        public void load(BufferedReader bufferedReader) {
            if (this.alwaysActive) {
                this.active = true;
            } else {
                this.active = ParticleEmitter.readBoolean(bufferedReader, Application.s("ٲ"));
            }
        }

        public void save(Writer writer) {
            if (this.alwaysActive) {
                this.active = true;
                return;
            }
            writer.write(Application.s("ٳ") + this.active + Application.s("ٴ"));
        }

        public void setActive(boolean z4) {
            this.active = z4;
        }

        public void setAlwaysActive(boolean z4) {
            this.alwaysActive = z4;
        }
    }

    /* loaded from: classes.dex */
    public static class RangedNumericValue extends ParticleValue {
        private float lowMax;
        private float lowMin;

        public float getLowMax() {
            return this.lowMax;
        }

        public float getLowMin() {
            return this.lowMin;
        }

        public void load(RangedNumericValue rangedNumericValue) {
            super.load((ParticleValue) rangedNumericValue);
            this.lowMax = rangedNumericValue.lowMax;
            this.lowMin = rangedNumericValue.lowMin;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (this.active) {
                this.lowMin = ParticleEmitter.readFloat(bufferedReader, Application.s("ٽ"));
                this.lowMax = ParticleEmitter.readFloat(bufferedReader, Application.s("پ"));
            }
        }

        public float newLowValue() {
            float f4 = this.lowMin;
            return f4 + ((this.lowMax - f4) * MathUtils.random());
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            super.save(writer);
            if (this.active) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("ٿ"));
                sb.append(this.lowMin);
                String s4 = Application.s("ڀ");
                sb.append(s4);
                writer.write(sb.toString());
                writer.write(Application.s("ځ") + this.lowMax + s4);
            }
        }

        public void scale(float f4) {
            this.lowMin *= f4;
            this.lowMax *= f4;
        }

        public void set(RangedNumericValue rangedNumericValue) {
            this.lowMin = rangedNumericValue.lowMin;
            this.lowMax = rangedNumericValue.lowMax;
        }

        public void setLow(float f4) {
            this.lowMin = f4;
            this.lowMax = f4;
        }

        public void setLow(float f4, float f5) {
            this.lowMin = f4;
            this.lowMax = f5;
        }

        public void setLowMax(float f4) {
            this.lowMax = f4;
        }

        public void setLowMin(float f4) {
            this.lowMin = f4;
        }
    }

    /* loaded from: classes.dex */
    public static class ScaledNumericValue extends RangedNumericValue {
        private float highMax;
        private float highMin;
        boolean relative;
        private float[] scaling = {1.0f};
        float[] timeline = {0.0f};

        public float getHighMax() {
            return this.highMax;
        }

        public float getHighMin() {
            return this.highMin;
        }

        public float getScale(float f4) {
            float[] fArr = this.timeline;
            int length = fArr.length;
            int i4 = 1;
            while (true) {
                if (i4 >= length) {
                    i4 = -1;
                    break;
                }
                if (fArr[i4] > f4) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                return this.scaling[length - 1];
            }
            float[] fArr2 = this.scaling;
            int i5 = i4 - 1;
            float f5 = fArr2[i5];
            float f6 = fArr[i5];
            return f5 + ((fArr2[i4] - f5) * ((f4 - f6) / (fArr[i4] - f6)));
        }

        public float[] getScaling() {
            return this.scaling;
        }

        public float[] getTimeline() {
            return this.timeline;
        }

        public boolean isRelative() {
            return this.relative;
        }

        public void load(ScaledNumericValue scaledNumericValue) {
            super.load((RangedNumericValue) scaledNumericValue);
            this.highMax = scaledNumericValue.highMax;
            this.highMin = scaledNumericValue.highMin;
            float[] fArr = new float[scaledNumericValue.scaling.length];
            this.scaling = fArr;
            System.arraycopy(scaledNumericValue.scaling, 0, fArr, 0, fArr.length);
            float[] fArr2 = new float[scaledNumericValue.timeline.length];
            this.timeline = fArr2;
            System.arraycopy(scaledNumericValue.timeline, 0, fArr2, 0, fArr2.length);
            this.relative = scaledNumericValue.relative;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (!this.active) {
                return;
            }
            this.highMin = ParticleEmitter.readFloat(bufferedReader, Application.s("ڂ"));
            this.highMax = ParticleEmitter.readFloat(bufferedReader, Application.s("ڃ"));
            this.relative = ParticleEmitter.readBoolean(bufferedReader, Application.s("ڄ"));
            this.scaling = new float[ParticleEmitter.readInt(bufferedReader, Application.s("څ"))];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                float[] fArr = this.scaling;
                if (i5 >= fArr.length) {
                    break;
                }
                fArr[i5] = ParticleEmitter.readFloat(bufferedReader, Application.s("چ") + i5);
                i5++;
            }
            this.timeline = new float[ParticleEmitter.readInt(bufferedReader, Application.s("ڇ"))];
            while (true) {
                float[] fArr2 = this.timeline;
                if (i4 >= fArr2.length) {
                    return;
                }
                fArr2[i4] = ParticleEmitter.readFloat(bufferedReader, Application.s("ڈ") + i4);
                i4++;
            }
        }

        public float newHighValue() {
            float f4 = this.highMin;
            return f4 + ((this.highMax - f4) * MathUtils.random());
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue, com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            String s4;
            super.save(writer);
            if (this.active) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("ډ"));
                sb.append(this.highMin);
                String s5 = Application.s("ڊ");
                sb.append(s5);
                writer.write(sb.toString());
                writer.write(Application.s("ڋ") + this.highMax + s5);
                writer.write(Application.s("ڌ") + this.relative + s5);
                writer.write(Application.s("ڍ") + this.scaling.length + s5);
                int i4 = 0;
                while (true) {
                    int length = this.scaling.length;
                    s4 = Application.s("ڎ");
                    if (i4 >= length) {
                        break;
                    }
                    writer.write(Application.s("چ") + i4 + s4 + this.scaling[i4] + s5);
                    i4++;
                }
                writer.write(Application.s("ڏ") + this.timeline.length + s5);
                for (int i5 = 0; i5 < this.timeline.length; i5++) {
                    writer.write(Application.s("ڈ") + i5 + s4 + this.timeline[i5] + s5);
                }
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue
        public void scale(float f4) {
            super.scale(f4);
            this.highMin *= f4;
            this.highMax *= f4;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.RangedNumericValue
        public void set(RangedNumericValue rangedNumericValue) {
            if (rangedNumericValue instanceof ScaledNumericValue) {
                set((ScaledNumericValue) rangedNumericValue);
            } else {
                super.set(rangedNumericValue);
            }
        }

        public void set(ScaledNumericValue scaledNumericValue) {
            super.set((RangedNumericValue) scaledNumericValue);
            this.highMin = scaledNumericValue.highMin;
            this.highMax = scaledNumericValue.highMax;
            float[] fArr = this.scaling;
            int length = fArr.length;
            float[] fArr2 = scaledNumericValue.scaling;
            if (length != fArr2.length) {
                this.scaling = Arrays.copyOf(fArr2, fArr2.length);
            } else {
                System.arraycopy(fArr2, 0, fArr, 0, fArr.length);
            }
            float[] fArr3 = this.timeline;
            int length2 = fArr3.length;
            float[] fArr4 = scaledNumericValue.timeline;
            if (length2 != fArr4.length) {
                this.timeline = Arrays.copyOf(fArr4, fArr4.length);
            } else {
                System.arraycopy(fArr4, 0, fArr3, 0, fArr3.length);
            }
            this.relative = scaledNumericValue.relative;
        }

        public void setHigh(float f4) {
            this.highMin = f4;
            this.highMax = f4;
        }

        public void setHigh(float f4, float f5) {
            this.highMin = f4;
            this.highMax = f5;
        }

        public void setHighMax(float f4) {
            this.highMax = f4;
        }

        public void setHighMin(float f4) {
            this.highMin = f4;
        }

        public void setRelative(boolean z4) {
            this.relative = z4;
        }

        public void setScaling(float[] fArr) {
            this.scaling = fArr;
        }

        public void setTimeline(float[] fArr) {
            this.timeline = fArr;
        }
    }

    /* loaded from: classes.dex */
    public enum SpawnEllipseSide {
        both,
        top,
        bottom
    }

    /* loaded from: classes.dex */
    public enum SpawnShape {
        point,
        line,
        square,
        ellipse
    }

    /* loaded from: classes.dex */
    public static class SpawnShapeValue extends ParticleValue {
        boolean edges;
        SpawnShape shape = SpawnShape.point;
        SpawnEllipseSide side = SpawnEllipseSide.both;

        public SpawnShape getShape() {
            return this.shape;
        }

        public SpawnEllipseSide getSide() {
            return this.side;
        }

        public boolean isEdges() {
            return this.edges;
        }

        public void load(SpawnShapeValue spawnShapeValue) {
            super.load((ParticleValue) spawnShapeValue);
            this.shape = spawnShapeValue.shape;
            this.edges = spawnShapeValue.edges;
            this.side = spawnShapeValue.side;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void load(BufferedReader bufferedReader) {
            super.load(bufferedReader);
            if (this.active) {
                SpawnShape valueOf = SpawnShape.valueOf(ParticleEmitter.readString(bufferedReader, Application.s("ڣ")));
                this.shape = valueOf;
                if (valueOf == SpawnShape.ellipse) {
                    this.edges = ParticleEmitter.readBoolean(bufferedReader, Application.s("ڤ"));
                    this.side = SpawnEllipseSide.valueOf(ParticleEmitter.readString(bufferedReader, Application.s("ڥ")));
                }
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.ParticleValue
        public void save(Writer writer) {
            super.save(writer);
            if (this.active) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("ڦ"));
                sb.append(this.shape);
                String s4 = Application.s("ڧ");
                sb.append(s4);
                writer.write(sb.toString());
                if (this.shape == SpawnShape.ellipse) {
                    writer.write(Application.s("ڨ") + this.edges + s4);
                    writer.write(Application.s("ک") + this.side + s4);
                }
            }
        }

        public void setEdges(boolean z4) {
            this.edges = z4;
        }

        public void setShape(SpawnShape spawnShape) {
            this.shape = spawnShape;
        }

        public void setSide(SpawnEllipseSide spawnEllipseSide) {
            this.side = spawnEllipseSide;
        }
    }

    /* loaded from: classes.dex */
    public enum SpriteMode {
        single,
        random,
        animated
    }

    public ParticleEmitter() {
        this.delayValue = new RangedNumericValue();
        this.lifeOffsetValue = new IndependentScaledNumericValue();
        this.durationValue = new RangedNumericValue();
        this.lifeValue = new IndependentScaledNumericValue();
        this.emissionValue = new ScaledNumericValue();
        this.xScaleValue = new ScaledNumericValue();
        this.yScaleValue = new ScaledNumericValue();
        this.rotationValue = new ScaledNumericValue();
        this.velocityValue = new ScaledNumericValue();
        this.angleValue = new ScaledNumericValue();
        this.windValue = new ScaledNumericValue();
        this.gravityValue = new ScaledNumericValue();
        this.transparencyValue = new ScaledNumericValue();
        this.tintValue = new GradientColorValue();
        this.xOffsetValue = new ScaledNumericValue();
        this.yOffsetValue = new ScaledNumericValue();
        this.spawnWidthValue = new ScaledNumericValue();
        this.spawnHeightValue = new ScaledNumericValue();
        this.spawnShapeValue = new SpawnShapeValue();
        this.spriteMode = SpriteMode.single;
        this.maxParticleCount = 4;
        this.duration = 1.0f;
        this.additive = true;
        this.premultipliedAlpha = false;
        this.cleansUpBlendFunction = true;
        initialize();
    }

    public ParticleEmitter(ParticleEmitter particleEmitter) {
        this.delayValue = new RangedNumericValue();
        this.lifeOffsetValue = new IndependentScaledNumericValue();
        this.durationValue = new RangedNumericValue();
        this.lifeValue = new IndependentScaledNumericValue();
        this.emissionValue = new ScaledNumericValue();
        this.xScaleValue = new ScaledNumericValue();
        this.yScaleValue = new ScaledNumericValue();
        this.rotationValue = new ScaledNumericValue();
        this.velocityValue = new ScaledNumericValue();
        this.angleValue = new ScaledNumericValue();
        this.windValue = new ScaledNumericValue();
        this.gravityValue = new ScaledNumericValue();
        this.transparencyValue = new ScaledNumericValue();
        this.tintValue = new GradientColorValue();
        this.xOffsetValue = new ScaledNumericValue();
        this.yOffsetValue = new ScaledNumericValue();
        this.spawnWidthValue = new ScaledNumericValue();
        this.spawnHeightValue = new ScaledNumericValue();
        this.spawnShapeValue = new SpawnShapeValue();
        this.spriteMode = SpriteMode.single;
        this.maxParticleCount = 4;
        this.duration = 1.0f;
        this.additive = true;
        this.premultipliedAlpha = false;
        this.cleansUpBlendFunction = true;
        this.sprites = new Array<>(particleEmitter.sprites);
        this.name = particleEmitter.name;
        this.imagePaths = new Array<>(particleEmitter.imagePaths);
        setMaxParticleCount(particleEmitter.maxParticleCount);
        this.minParticleCount = particleEmitter.minParticleCount;
        this.delayValue.load(particleEmitter.delayValue);
        this.durationValue.load(particleEmitter.durationValue);
        this.emissionValue.load(particleEmitter.emissionValue);
        this.lifeValue.load(particleEmitter.lifeValue);
        this.lifeOffsetValue.load(particleEmitter.lifeOffsetValue);
        this.xScaleValue.load(particleEmitter.xScaleValue);
        this.yScaleValue.load(particleEmitter.yScaleValue);
        this.rotationValue.load(particleEmitter.rotationValue);
        this.velocityValue.load(particleEmitter.velocityValue);
        this.angleValue.load(particleEmitter.angleValue);
        this.windValue.load(particleEmitter.windValue);
        this.gravityValue.load(particleEmitter.gravityValue);
        this.transparencyValue.load(particleEmitter.transparencyValue);
        this.tintValue.load(particleEmitter.tintValue);
        this.xOffsetValue.load(particleEmitter.xOffsetValue);
        this.yOffsetValue.load(particleEmitter.yOffsetValue);
        this.spawnWidthValue.load(particleEmitter.spawnWidthValue);
        this.spawnHeightValue.load(particleEmitter.spawnHeightValue);
        this.spawnShapeValue.load(particleEmitter.spawnShapeValue);
        this.attached = particleEmitter.attached;
        this.continuous = particleEmitter.continuous;
        this.aligned = particleEmitter.aligned;
        this.behind = particleEmitter.behind;
        this.additive = particleEmitter.additive;
        this.premultipliedAlpha = particleEmitter.premultipliedAlpha;
        this.cleansUpBlendFunction = particleEmitter.cleansUpBlendFunction;
        this.spriteMode = particleEmitter.spriteMode;
        setPosition(particleEmitter.getX(), particleEmitter.getY());
    }

    public ParticleEmitter(BufferedReader bufferedReader) {
        this.delayValue = new RangedNumericValue();
        this.lifeOffsetValue = new IndependentScaledNumericValue();
        this.durationValue = new RangedNumericValue();
        this.lifeValue = new IndependentScaledNumericValue();
        this.emissionValue = new ScaledNumericValue();
        this.xScaleValue = new ScaledNumericValue();
        this.yScaleValue = new ScaledNumericValue();
        this.rotationValue = new ScaledNumericValue();
        this.velocityValue = new ScaledNumericValue();
        this.angleValue = new ScaledNumericValue();
        this.windValue = new ScaledNumericValue();
        this.gravityValue = new ScaledNumericValue();
        this.transparencyValue = new ScaledNumericValue();
        this.tintValue = new GradientColorValue();
        this.xOffsetValue = new ScaledNumericValue();
        this.yOffsetValue = new ScaledNumericValue();
        this.spawnWidthValue = new ScaledNumericValue();
        this.spawnHeightValue = new ScaledNumericValue();
        this.spawnShapeValue = new SpawnShapeValue();
        this.spriteMode = SpriteMode.single;
        this.maxParticleCount = 4;
        this.duration = 1.0f;
        this.additive = true;
        this.premultipliedAlpha = false;
        this.cleansUpBlendFunction = true;
        initialize();
        load(bufferedReader);
    }

    private void activateParticle(int i4) {
        float f4;
        float random;
        float random2;
        int i5 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode[this.spriteMode.ordinal()];
        Sprite first = (i5 == 1 || i5 == 2) ? this.sprites.first() : i5 != 3 ? null : this.sprites.random();
        Particle[] particleArr = this.particles;
        Particle particle = particleArr[i4];
        if (particle == null) {
            particle = newParticle(first);
            particleArr[i4] = particle;
            particle.flip(this.flipX, this.flipY);
        } else {
            particle.set(first);
        }
        float f5 = this.durationTimer / this.duration;
        int i6 = this.updateFlags;
        if (this.lifeValue.independent) {
            generateLifeValues();
        }
        if (this.lifeOffsetValue.independent) {
            generateLifeOffsetValues();
        }
        int scale = this.life + ((int) (this.lifeDiff * this.lifeValue.getScale(f5)));
        particle.life = scale;
        particle.currentLife = scale;
        ScaledNumericValue scaledNumericValue = this.velocityValue;
        if (scaledNumericValue.active) {
            particle.velocity = scaledNumericValue.newLowValue();
            float newHighValue = this.velocityValue.newHighValue();
            particle.velocityDiff = newHighValue;
            if (!this.velocityValue.relative) {
                particle.velocityDiff = newHighValue - particle.velocity;
            }
        }
        particle.angle = this.angleValue.newLowValue();
        float newHighValue2 = this.angleValue.newHighValue();
        particle.angleDiff = newHighValue2;
        ScaledNumericValue scaledNumericValue2 = this.angleValue;
        if (!scaledNumericValue2.relative) {
            particle.angleDiff = newHighValue2 - particle.angle;
        }
        int i7 = i6 & 2;
        if (i7 == 0) {
            f4 = particle.angle + (particle.angleDiff * scaledNumericValue2.getScale(0.0f));
            particle.angle = f4;
            particle.angleCos = MathUtils.cosDeg(f4);
            particle.angleSin = MathUtils.sinDeg(f4);
        } else {
            f4 = 0.0f;
        }
        float width = first.getWidth();
        float height = first.getHeight();
        particle.xScale = this.xScaleValue.newLowValue() / width;
        float newHighValue3 = this.xScaleValue.newHighValue() / width;
        particle.xScaleDiff = newHighValue3;
        ScaledNumericValue scaledNumericValue3 = this.xScaleValue;
        if (!scaledNumericValue3.relative) {
            particle.xScaleDiff = newHighValue3 - particle.xScale;
        }
        ScaledNumericValue scaledNumericValue4 = this.yScaleValue;
        if (scaledNumericValue4.active) {
            particle.yScale = scaledNumericValue4.newLowValue() / height;
            float newHighValue4 = this.yScaleValue.newHighValue() / height;
            particle.yScaleDiff = newHighValue4;
            if (!this.yScaleValue.relative) {
                particle.yScaleDiff = newHighValue4 - particle.yScale;
            }
            particle.setScale(particle.xScale + (particle.xScaleDiff * this.xScaleValue.getScale(0.0f)), particle.yScale + (particle.yScaleDiff * this.yScaleValue.getScale(0.0f)));
        } else {
            particle.setScale(particle.xScale + (particle.xScaleDiff * scaledNumericValue3.getScale(0.0f)));
        }
        ScaledNumericValue scaledNumericValue5 = this.rotationValue;
        if (scaledNumericValue5.active) {
            particle.rotation = scaledNumericValue5.newLowValue();
            float newHighValue5 = this.rotationValue.newHighValue();
            particle.rotationDiff = newHighValue5;
            ScaledNumericValue scaledNumericValue6 = this.rotationValue;
            if (!scaledNumericValue6.relative) {
                particle.rotationDiff = newHighValue5 - particle.rotation;
            }
            float scale2 = particle.rotation + (particle.rotationDiff * scaledNumericValue6.getScale(0.0f));
            if (this.aligned) {
                scale2 += f4;
            }
            particle.setRotation(scale2);
        }
        ScaledNumericValue scaledNumericValue7 = this.windValue;
        if (scaledNumericValue7.active) {
            particle.wind = scaledNumericValue7.newLowValue();
            float newHighValue6 = this.windValue.newHighValue();
            particle.windDiff = newHighValue6;
            if (!this.windValue.relative) {
                particle.windDiff = newHighValue6 - particle.wind;
            }
        }
        ScaledNumericValue scaledNumericValue8 = this.gravityValue;
        if (scaledNumericValue8.active) {
            particle.gravity = scaledNumericValue8.newLowValue();
            float newHighValue7 = this.gravityValue.newHighValue();
            particle.gravityDiff = newHighValue7;
            if (!this.gravityValue.relative) {
                particle.gravityDiff = newHighValue7 - particle.gravity;
            }
        }
        float[] fArr = particle.tint;
        if (fArr == null) {
            fArr = new float[3];
            particle.tint = fArr;
        }
        float[] color = this.tintValue.getColor(0.0f);
        fArr[0] = color[0];
        fArr[1] = color[1];
        fArr[2] = color[2];
        particle.transparency = this.transparencyValue.newLowValue();
        particle.transparencyDiff = this.transparencyValue.newHighValue() - particle.transparency;
        float f6 = this.f8781x;
        RangedNumericValue rangedNumericValue = this.xOffsetValue;
        if (rangedNumericValue.active) {
            f6 += rangedNumericValue.newLowValue();
        }
        float f7 = this.f8782y;
        RangedNumericValue rangedNumericValue2 = this.yOffsetValue;
        if (rangedNumericValue2.active) {
            f7 += rangedNumericValue2.newLowValue();
        }
        int i8 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnShape[this.spawnShapeValue.shape.ordinal()];
        if (i8 == 1) {
            float scale3 = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f5));
            float scale4 = this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f5));
            f6 += MathUtils.random(scale3) - (scale3 * 0.5f);
            f7 += MathUtils.random(scale4) - (scale4 * 0.5f);
        } else if (i8 == 2) {
            float scale5 = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f5));
            float f8 = scale5 * 0.5f;
            float scale6 = (this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f5))) * 0.5f;
            if (f8 != 0.0f && scale6 != 0.0f) {
                float f9 = f8 / scale6;
                SpawnShapeValue spawnShapeValue = this.spawnShapeValue;
                if (spawnShapeValue.edges) {
                    int i9 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpawnEllipseSide[spawnShapeValue.side.ordinal()];
                    float random3 = i9 != 1 ? i9 != 2 ? MathUtils.random(360.0f) : MathUtils.random(179.0f) : -MathUtils.random(179.0f);
                    float cosDeg = MathUtils.cosDeg(random3);
                    float sinDeg = MathUtils.sinDeg(random3);
                    f6 += cosDeg * f8;
                    f7 += (f8 * sinDeg) / f9;
                    if (i7 == 0) {
                        particle.angle = random3;
                        particle.angleCos = cosDeg;
                        particle.angleSin = sinDeg;
                    }
                } else {
                    float f10 = f8 * f8;
                    do {
                        random = MathUtils.random(scale5) - f8;
                        random2 = MathUtils.random(scale5) - f8;
                    } while ((random * random) + (random2 * random2) > f10);
                    f6 += random;
                    f7 += random2 / f9;
                }
            }
        } else if (i8 == 3) {
            float scale7 = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f5));
            float scale8 = this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f5));
            if (scale7 != 0.0f) {
                float random4 = MathUtils.random() * scale7;
                f6 += random4;
                f7 += random4 * (scale8 / scale7);
            } else {
                f7 += scale8 * MathUtils.random();
            }
        }
        particle.setBounds(f6 - (width * 0.5f), f7 - (0.5f * height), width, height);
        int scale9 = (int) (this.lifeOffset + (this.lifeOffsetDiff * this.lifeOffsetValue.getScale(f5)));
        if (scale9 > 0) {
            int i10 = particle.currentLife;
            if (scale9 >= i10) {
                scale9 = i10 - 1;
            }
            updateParticle(particle, scale9 / 1000.0f, scale9);
        }
    }

    private void generateLifeOffsetValues() {
        IndependentScaledNumericValue independentScaledNumericValue = this.lifeOffsetValue;
        this.lifeOffset = independentScaledNumericValue.active ? (int) independentScaledNumericValue.newLowValue() : 0;
        int newHighValue = (int) this.lifeOffsetValue.newHighValue();
        this.lifeOffsetDiff = newHighValue;
        if (this.lifeOffsetValue.relative) {
            return;
        }
        this.lifeOffsetDiff = newHighValue - this.lifeOffset;
    }

    private void generateLifeValues() {
        this.life = (int) this.lifeValue.newLowValue();
        int newHighValue = (int) this.lifeValue.newHighValue();
        this.lifeDiff = newHighValue;
        if (this.lifeValue.relative) {
            return;
        }
        this.lifeDiff = newHighValue - this.life;
    }

    private void initialize() {
        this.sprites = new Array<>();
        this.imagePaths = new Array<>();
        this.durationValue.setAlwaysActive(true);
        this.emissionValue.setAlwaysActive(true);
        this.lifeValue.setAlwaysActive(true);
        this.xScaleValue.setAlwaysActive(true);
        this.transparencyValue.setAlwaysActive(true);
        this.spawnShapeValue.setAlwaysActive(true);
        this.spawnWidthValue.setAlwaysActive(true);
        this.spawnHeightValue.setAlwaysActive(true);
    }

    static boolean readBoolean(BufferedReader bufferedReader, String str) {
        return Boolean.parseBoolean(readString(bufferedReader, str));
    }

    static boolean readBoolean(String str) {
        return Boolean.parseBoolean(readString(str));
    }

    static float readFloat(BufferedReader bufferedReader, String str) {
        return Float.parseFloat(readString(bufferedReader, str));
    }

    static int readInt(BufferedReader bufferedReader, String str) {
        return Integer.parseInt(readString(bufferedReader, str));
    }

    static String readString(BufferedReader bufferedReader, String str) {
        String readLine = bufferedReader.readLine();
        if (readLine != null) {
            return readString(readLine);
        }
        throw new IOException(Application.s("ڭ") + str);
    }

    static String readString(String str) {
        return str.substring(str.indexOf(Application.s("ڮ")) + 1).trim();
    }

    private void restart() {
        RangedNumericValue rangedNumericValue = this.delayValue;
        this.delay = rangedNumericValue.active ? rangedNumericValue.newLowValue() : 0.0f;
        this.delayTimer = 0.0f;
        this.durationTimer -= this.duration;
        this.duration = this.durationValue.newLowValue();
        this.emission = (int) this.emissionValue.newLowValue();
        int newHighValue = (int) this.emissionValue.newHighValue();
        this.emissionDiff = newHighValue;
        if (!this.emissionValue.relative) {
            this.emissionDiff = newHighValue - this.emission;
        }
        if (!this.lifeValue.independent) {
            generateLifeValues();
        }
        if (!this.lifeOffsetValue.independent) {
            generateLifeOffsetValues();
        }
        this.spawnWidth = this.spawnWidthValue.newLowValue();
        float newHighValue2 = this.spawnWidthValue.newHighValue();
        this.spawnWidthDiff = newHighValue2;
        if (!this.spawnWidthValue.relative) {
            this.spawnWidthDiff = newHighValue2 - this.spawnWidth;
        }
        this.spawnHeight = this.spawnHeightValue.newLowValue();
        float newHighValue3 = this.spawnHeightValue.newHighValue();
        this.spawnHeightDiff = newHighValue3;
        if (!this.spawnHeightValue.relative) {
            this.spawnHeightDiff = newHighValue3 - this.spawnHeight;
        }
        this.updateFlags = 0;
        ScaledNumericValue scaledNumericValue = this.angleValue;
        if (scaledNumericValue.active && scaledNumericValue.timeline.length > 1) {
            this.updateFlags = 2;
        }
        if (this.velocityValue.active) {
            this.updateFlags |= 8;
        }
        if (this.xScaleValue.timeline.length > 1) {
            this.updateFlags |= 1;
        }
        ScaledNumericValue scaledNumericValue2 = this.yScaleValue;
        if (scaledNumericValue2.active && scaledNumericValue2.timeline.length > 1) {
            this.updateFlags |= 1;
        }
        ScaledNumericValue scaledNumericValue3 = this.rotationValue;
        if (scaledNumericValue3.active && scaledNumericValue3.timeline.length > 1) {
            this.updateFlags |= 4;
        }
        if (this.windValue.active) {
            this.updateFlags |= 16;
        }
        if (this.gravityValue.active) {
            this.updateFlags |= 32;
        }
        if (this.tintValue.timeline.length > 1) {
            this.updateFlags |= 64;
        }
        if (this.spriteMode == SpriteMode.animated) {
            this.updateFlags |= 128;
        }
    }

    private boolean updateParticle(Particle particle, float f4, int i4) {
        float f5;
        float f6;
        int i5 = particle.currentLife - i4;
        if (i5 <= 0) {
            return false;
        }
        particle.currentLife = i5;
        float f7 = 1.0f - (i5 / particle.life);
        int i6 = this.updateFlags;
        if ((i6 & 1) != 0) {
            if (this.yScaleValue.active) {
                particle.setScale(particle.xScale + (particle.xScaleDiff * this.xScaleValue.getScale(f7)), particle.yScale + (particle.yScaleDiff * this.yScaleValue.getScale(f7)));
            } else {
                particle.setScale(particle.xScale + (particle.xScaleDiff * this.xScaleValue.getScale(f7)));
            }
        }
        if ((i6 & 8) != 0) {
            float scale = (particle.velocity + (particle.velocityDiff * this.velocityValue.getScale(f7))) * f4;
            if ((i6 & 2) != 0) {
                float scale2 = particle.angle + (particle.angleDiff * this.angleValue.getScale(f7));
                f5 = MathUtils.cosDeg(scale2) * scale;
                f6 = scale * MathUtils.sinDeg(scale2);
                if ((i6 & 4) != 0) {
                    float scale3 = particle.rotation + (particle.rotationDiff * this.rotationValue.getScale(f7));
                    if (this.aligned) {
                        scale3 += scale2;
                    }
                    particle.setRotation(scale3);
                }
            } else {
                f5 = scale * particle.angleCos;
                f6 = scale * particle.angleSin;
                if (this.aligned || (i6 & 4) != 0) {
                    float scale4 = particle.rotation + (particle.rotationDiff * this.rotationValue.getScale(f7));
                    if (this.aligned) {
                        scale4 += particle.angle;
                    }
                    particle.setRotation(scale4);
                }
            }
            if ((i6 & 16) != 0) {
                f5 += (particle.wind + (particle.windDiff * this.windValue.getScale(f7))) * f4;
            }
            if ((i6 & 32) != 0) {
                f6 += (particle.gravity + (particle.gravityDiff * this.gravityValue.getScale(f7))) * f4;
            }
            particle.translate(f5, f6);
        } else if ((i6 & 4) != 0) {
            particle.setRotation(particle.rotation + (particle.rotationDiff * this.rotationValue.getScale(f7)));
        }
        float[] color = (i6 & 64) != 0 ? this.tintValue.getColor(f7) : particle.tint;
        if (this.premultipliedAlpha) {
            float f8 = this.additive ? 0.0f : 1.0f;
            float scale5 = particle.transparency + (particle.transparencyDiff * this.transparencyValue.getScale(f7));
            particle.setColor(color[0] * scale5, color[1] * scale5, color[2] * scale5, scale5 * f8);
        } else {
            particle.setColor(color[0], color[1], color[2], particle.transparency + (particle.transparencyDiff * this.transparencyValue.getScale(f7)));
        }
        if ((i6 & 128) != 0) {
            int i7 = this.sprites.size;
            int min = Math.min((int) (f7 * i7), i7 - 1);
            if (particle.frame != min) {
                Sprite sprite = this.sprites.get(min);
                float width = particle.getWidth();
                float height = particle.getHeight();
                particle.setRegion(sprite);
                particle.setSize(sprite.getWidth(), sprite.getHeight());
                particle.setOrigin(sprite.getOriginX(), sprite.getOriginY());
                particle.translate((width - sprite.getWidth()) * 0.5f, (height - sprite.getHeight()) * 0.5f);
                particle.frame = min;
            }
        }
        return true;
    }

    public void addParticle() {
        int i4 = this.activeCount;
        if (i4 == this.maxParticleCount) {
            return;
        }
        boolean[] zArr = this.active;
        int length = zArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (!zArr[i5]) {
                activateParticle(i5);
                zArr[i5] = true;
                this.activeCount = i4 + 1;
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0019, code lost:
    
        activateParticle(r3);
        r0[r3] = true;
        r2 = r2 + 1;
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addParticles(int r7) {
        /*
            r6 = this;
            int r0 = r6.maxParticleCount
            int r1 = r6.activeCount
            int r0 = r0 - r1
            int r7 = java.lang.Math.min(r7, r0)
            if (r7 != 0) goto Lc
            return
        Lc:
            boolean[] r0 = r6.active
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L11:
            if (r2 >= r7) goto L28
        L13:
            if (r3 >= r1) goto L28
            boolean r4 = r0[r3]
            if (r4 != 0) goto L25
            r6.activateParticle(r3)
            int r4 = r3 + 1
            r5 = 1
            r0[r3] = r5
            int r2 = r2 + 1
            r3 = r4
            goto L11
        L25:
            int r3 = r3 + 1
            goto L13
        L28:
            int r0 = r6.activeCount
            int r0 = r0 + r7
            r6.activeCount = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.ParticleEmitter.addParticles(int):void");
    }

    public void allowCompletion() {
        this.allowCompletion = true;
        this.durationTimer = this.duration;
    }

    public boolean cleansUpBlendFunction() {
        return this.cleansUpBlendFunction;
    }

    public void draw(Batch batch) {
        if (this.premultipliedAlpha) {
            batch.setBlendFunction(1, GL20.GL_ONE_MINUS_SRC_ALPHA);
        } else if (this.additive) {
            batch.setBlendFunction(GL20.GL_SRC_ALPHA, 1);
        } else {
            batch.setBlendFunction(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        Particle[] particleArr = this.particles;
        boolean[] zArr = this.active;
        int length = zArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                particleArr[i4].draw(batch);
            }
        }
        if (this.cleansUpBlendFunction) {
            if (this.additive || this.premultipliedAlpha) {
                batch.setBlendFunction(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
            }
        }
    }

    public void draw(Batch batch, float f4) {
        float f5 = this.accumulator + (f4 * 1000.0f);
        this.accumulator = f5;
        if (f5 < 1.0f) {
            draw(batch);
            return;
        }
        int i4 = (int) f5;
        float f6 = i4;
        this.accumulator = f5 - f6;
        if (this.premultipliedAlpha) {
            batch.setBlendFunction(1, GL20.GL_ONE_MINUS_SRC_ALPHA);
        } else if (this.additive) {
            batch.setBlendFunction(GL20.GL_SRC_ALPHA, 1);
        } else {
            batch.setBlendFunction(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        Particle[] particleArr = this.particles;
        boolean[] zArr = this.active;
        int i5 = this.activeCount;
        int length = zArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (zArr[i6]) {
                Particle particle = particleArr[i6];
                if (updateParticle(particle, f4, i4)) {
                    particle.draw(batch);
                } else {
                    zArr[i6] = false;
                    i5--;
                }
            }
        }
        this.activeCount = i5;
        if (this.cleansUpBlendFunction && (this.additive || this.premultipliedAlpha)) {
            batch.setBlendFunction(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        float f7 = this.delayTimer;
        if (f7 < this.delay) {
            this.delayTimer = f7 + f6;
            return;
        }
        if (this.firstUpdate) {
            this.firstUpdate = false;
            addParticle();
        }
        float f8 = this.durationTimer;
        if (f8 < this.duration) {
            this.durationTimer = f8 + f6;
        } else if (!this.continuous || this.allowCompletion) {
            return;
        } else {
            restart();
        }
        this.emissionDelta += i4;
        float scale = this.emission + (this.emissionDiff * this.emissionValue.getScale(this.durationTimer / this.duration));
        if (scale > 0.0f) {
            float f9 = 1000.0f / scale;
            int i7 = this.emissionDelta;
            if (i7 >= f9) {
                int min = Math.min((int) (i7 / f9), this.maxParticleCount - i5);
                this.emissionDelta = (int) (((int) (this.emissionDelta - (min * f9))) % f9);
                addParticles(min);
            }
        }
        int i8 = this.minParticleCount;
        if (i5 < i8) {
            addParticles(i8 - i5);
        }
    }

    public void flipY() {
        ScaledNumericValue scaledNumericValue = this.angleValue;
        scaledNumericValue.setHigh(-scaledNumericValue.getHighMin(), -this.angleValue.getHighMax());
        ScaledNumericValue scaledNumericValue2 = this.angleValue;
        scaledNumericValue2.setLow(-scaledNumericValue2.getLowMin(), -this.angleValue.getLowMax());
        ScaledNumericValue scaledNumericValue3 = this.gravityValue;
        scaledNumericValue3.setHigh(-scaledNumericValue3.getHighMin(), -this.gravityValue.getHighMax());
        ScaledNumericValue scaledNumericValue4 = this.gravityValue;
        scaledNumericValue4.setLow(-scaledNumericValue4.getLowMin(), -this.gravityValue.getLowMax());
        ScaledNumericValue scaledNumericValue5 = this.windValue;
        scaledNumericValue5.setHigh(-scaledNumericValue5.getHighMin(), -this.windValue.getHighMax());
        ScaledNumericValue scaledNumericValue6 = this.windValue;
        scaledNumericValue6.setLow(-scaledNumericValue6.getLowMin(), -this.windValue.getLowMax());
        ScaledNumericValue scaledNumericValue7 = this.rotationValue;
        scaledNumericValue7.setHigh(-scaledNumericValue7.getHighMin(), -this.rotationValue.getHighMax());
        ScaledNumericValue scaledNumericValue8 = this.rotationValue;
        scaledNumericValue8.setLow(-scaledNumericValue8.getLowMin(), -this.rotationValue.getLowMax());
        RangedNumericValue rangedNumericValue = this.yOffsetValue;
        rangedNumericValue.setLow(-rangedNumericValue.getLowMin(), -this.yOffsetValue.getLowMax());
    }

    public int getActiveCount() {
        return this.activeCount;
    }

    public boolean getAllowCompletion() {
        return this.allowCompletion;
    }

    public ScaledNumericValue getAngle() {
        return this.angleValue;
    }

    public BoundingBox getBoundingBox() {
        if (this.bounds == null) {
            this.bounds = new BoundingBox();
        }
        Particle[] particleArr = this.particles;
        boolean[] zArr = this.active;
        BoundingBox boundingBox = this.bounds;
        boundingBox.inf();
        int length = zArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                Rectangle boundingRectangle = particleArr[i4].getBoundingRectangle();
                boundingBox.ext(boundingRectangle.f8836x, boundingRectangle.f8837y, 0.0f);
                boundingBox.ext(boundingRectangle.f8836x + boundingRectangle.width, boundingRectangle.f8837y + boundingRectangle.height, 0.0f);
            }
        }
        return boundingBox;
    }

    public RangedNumericValue getDelay() {
        return this.delayValue;
    }

    public RangedNumericValue getDuration() {
        return this.durationValue;
    }

    public ScaledNumericValue getEmission() {
        return this.emissionValue;
    }

    public ScaledNumericValue getGravity() {
        return this.gravityValue;
    }

    public Array<String> getImagePaths() {
        return this.imagePaths;
    }

    public ScaledNumericValue getLife() {
        return this.lifeValue;
    }

    public ScaledNumericValue getLifeOffset() {
        return this.lifeOffsetValue;
    }

    public int getMaxParticleCount() {
        return this.maxParticleCount;
    }

    public int getMinParticleCount() {
        return this.minParticleCount;
    }

    protected RangedNumericValue[] getMotionValues() {
        if (this.motionValues == null) {
            this.motionValues = r0;
            RangedNumericValue[] rangedNumericValueArr = {this.velocityValue, this.windValue, this.gravityValue};
        }
        return this.motionValues;
    }

    public String getName() {
        return this.name;
    }

    protected Particle[] getParticles() {
        return this.particles;
    }

    public float getPercentComplete() {
        if (this.delayTimer < this.delay) {
            return 0.0f;
        }
        return Math.min(1.0f, this.durationTimer / this.duration);
    }

    public ScaledNumericValue getRotation() {
        return this.rotationValue;
    }

    public ScaledNumericValue getSpawnHeight() {
        return this.spawnHeightValue;
    }

    public SpawnShapeValue getSpawnShape() {
        return this.spawnShapeValue;
    }

    public ScaledNumericValue getSpawnWidth() {
        return this.spawnWidthValue;
    }

    public SpriteMode getSpriteMode() {
        return this.spriteMode;
    }

    public Array<Sprite> getSprites() {
        return this.sprites;
    }

    public GradientColorValue getTint() {
        return this.tintValue;
    }

    public ScaledNumericValue getTransparency() {
        return this.transparencyValue;
    }

    public ScaledNumericValue getVelocity() {
        return this.velocityValue;
    }

    public ScaledNumericValue getWind() {
        return this.windValue;
    }

    public float getX() {
        return this.f8781x;
    }

    public RangedNumericValue getXOffsetValue() {
        return this.xOffsetValue;
    }

    public ScaledNumericValue getXScale() {
        return this.xScaleValue;
    }

    protected RangedNumericValue[] getXSizeValues() {
        if (this.xSizeValues == null) {
            this.xSizeValues = r0;
            RangedNumericValue[] rangedNumericValueArr = {this.xScaleValue, this.spawnWidthValue, this.xOffsetValue};
        }
        return this.xSizeValues;
    }

    public float getY() {
        return this.f8782y;
    }

    public RangedNumericValue getYOffsetValue() {
        return this.yOffsetValue;
    }

    public ScaledNumericValue getYScale() {
        return this.yScaleValue;
    }

    protected RangedNumericValue[] getYSizeValues() {
        if (this.ySizeValues == null) {
            this.ySizeValues = r0;
            RangedNumericValue[] rangedNumericValueArr = {this.yScaleValue, this.spawnHeightValue, this.yOffsetValue};
        }
        return this.ySizeValues;
    }

    public boolean isAdditive() {
        return this.additive;
    }

    public boolean isAligned() {
        return this.aligned;
    }

    public boolean isAttached() {
        return this.attached;
    }

    public boolean isBehind() {
        return this.behind;
    }

    public boolean isComplete() {
        return (!this.continuous || this.allowCompletion) && this.delayTimer >= this.delay && this.durationTimer >= this.duration && this.activeCount == 0;
    }

    public boolean isContinuous() {
        return this.continuous;
    }

    public boolean isPremultipliedAlpha() {
        return this.premultipliedAlpha;
    }

    public void load(BufferedReader bufferedReader) {
        try {
            this.name = readString(bufferedReader, Application.s("گ"));
            bufferedReader.readLine();
            this.delayValue.load(bufferedReader);
            bufferedReader.readLine();
            this.durationValue.load(bufferedReader);
            bufferedReader.readLine();
            setMinParticleCount(readInt(bufferedReader, Application.s("ڰ")));
            setMaxParticleCount(readInt(bufferedReader, Application.s("ڱ")));
            bufferedReader.readLine();
            this.emissionValue.load(bufferedReader);
            bufferedReader.readLine();
            this.lifeValue.load(bufferedReader);
            bufferedReader.readLine();
            this.lifeOffsetValue.load(bufferedReader);
            bufferedReader.readLine();
            this.xOffsetValue.load(bufferedReader);
            bufferedReader.readLine();
            this.yOffsetValue.load(bufferedReader);
            bufferedReader.readLine();
            this.spawnShapeValue.load(bufferedReader);
            bufferedReader.readLine();
            this.spawnWidthValue.load(bufferedReader);
            bufferedReader.readLine();
            this.spawnHeightValue.load(bufferedReader);
            if (bufferedReader.readLine().trim().equals(Application.s("ڲ"))) {
                this.xScaleValue.load(bufferedReader);
                this.yScaleValue.setActive(false);
            } else {
                this.xScaleValue.load(bufferedReader);
                bufferedReader.readLine();
                this.yScaleValue.load(bufferedReader);
            }
            bufferedReader.readLine();
            this.velocityValue.load(bufferedReader);
            bufferedReader.readLine();
            this.angleValue.load(bufferedReader);
            bufferedReader.readLine();
            this.rotationValue.load(bufferedReader);
            bufferedReader.readLine();
            this.windValue.load(bufferedReader);
            bufferedReader.readLine();
            this.gravityValue.load(bufferedReader);
            bufferedReader.readLine();
            this.tintValue.load(bufferedReader);
            bufferedReader.readLine();
            this.transparencyValue.load(bufferedReader);
            bufferedReader.readLine();
            this.attached = readBoolean(bufferedReader, Application.s("ڳ"));
            this.continuous = readBoolean(bufferedReader, Application.s("ڴ"));
            this.aligned = readBoolean(bufferedReader, Application.s("ڵ"));
            this.additive = readBoolean(bufferedReader, Application.s("ڶ"));
            this.behind = readBoolean(bufferedReader, Application.s("ڷ"));
            String readLine = bufferedReader.readLine();
            if (readLine.startsWith(Application.s("ڸ"))) {
                this.premultipliedAlpha = readBoolean(readLine);
                readLine = bufferedReader.readLine();
            }
            if (readLine.startsWith(Application.s("ڹ"))) {
                this.spriteMode = SpriteMode.valueOf(readString(readLine));
                bufferedReader.readLine();
            }
            Array<String> array = new Array<>();
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null || readLine2.isEmpty()) {
                    break;
                } else {
                    array.add(readLine2);
                }
            }
            setImagePaths(array);
        } catch (RuntimeException e4) {
            if (this.name == null) {
                throw e4;
            }
            throw new RuntimeException(Application.s("ں") + this.name, e4);
        }
    }

    public void matchMotion(ParticleEmitter particleEmitter) {
        RangedNumericValue[] motionValues = getMotionValues();
        RangedNumericValue[] motionValues2 = particleEmitter.getMotionValues();
        for (int i4 = 0; i4 < motionValues.length; i4++) {
            motionValues[i4].set(motionValues2[i4]);
        }
    }

    public void matchSize(ParticleEmitter particleEmitter) {
        matchXSize(particleEmitter);
        matchYSize(particleEmitter);
    }

    public void matchXSize(ParticleEmitter particleEmitter) {
        RangedNumericValue[] xSizeValues = getXSizeValues();
        RangedNumericValue[] xSizeValues2 = particleEmitter.getXSizeValues();
        for (int i4 = 0; i4 < xSizeValues.length; i4++) {
            xSizeValues[i4].set(xSizeValues2[i4]);
        }
    }

    public void matchYSize(ParticleEmitter particleEmitter) {
        RangedNumericValue[] ySizeValues = getYSizeValues();
        RangedNumericValue[] ySizeValues2 = particleEmitter.getYSizeValues();
        for (int i4 = 0; i4 < ySizeValues.length; i4++) {
            ySizeValues[i4].set(ySizeValues2[i4]);
        }
    }

    protected Particle newParticle(Sprite sprite) {
        return new Particle(sprite);
    }

    public void preAllocateParticles() {
        if (this.sprites.isEmpty()) {
            throw new IllegalStateException(Application.s("ڻ"));
        }
        int i4 = 0;
        while (true) {
            Particle[] particleArr = this.particles;
            if (i4 >= particleArr.length) {
                return;
            }
            if (particleArr[i4] == null) {
                Particle newParticle = newParticle(this.sprites.first());
                particleArr[i4] = newParticle;
                newParticle.flip(this.flipX, this.flipY);
            }
            i4++;
        }
    }

    public void reset() {
        reset(true);
    }

    public void reset(boolean z4) {
        this.emissionDelta = 0;
        this.durationTimer = this.duration;
        boolean[] zArr = this.active;
        int length = zArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            zArr[i4] = false;
        }
        this.activeCount = 0;
        if (z4) {
            start();
        }
    }

    public void save(Writer writer) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        String s4 = Application.s("ڼ");
        sb.append(s4);
        writer.write(sb.toString());
        writer.write(Application.s("ڽ"));
        this.delayValue.save(writer);
        writer.write(Application.s("ھ"));
        this.durationValue.save(writer);
        writer.write(Application.s("ڿ"));
        writer.write(Application.s("ۀ") + this.minParticleCount + s4);
        writer.write(Application.s("ہ") + this.maxParticleCount + s4);
        writer.write(Application.s("ۂ"));
        this.emissionValue.save(writer);
        writer.write(Application.s("ۃ"));
        this.lifeValue.save(writer);
        writer.write(Application.s("ۄ"));
        this.lifeOffsetValue.save(writer);
        writer.write(Application.s("ۅ"));
        this.xOffsetValue.save(writer);
        writer.write(Application.s("ۆ"));
        this.yOffsetValue.save(writer);
        writer.write(Application.s("ۇ"));
        this.spawnShapeValue.save(writer);
        writer.write(Application.s("ۈ"));
        this.spawnWidthValue.save(writer);
        writer.write(Application.s("ۉ"));
        this.spawnHeightValue.save(writer);
        writer.write(Application.s("ۊ"));
        this.xScaleValue.save(writer);
        writer.write(Application.s("ۋ"));
        this.yScaleValue.save(writer);
        writer.write(Application.s("ی"));
        this.velocityValue.save(writer);
        writer.write(Application.s("ۍ"));
        this.angleValue.save(writer);
        writer.write(Application.s("ێ"));
        this.rotationValue.save(writer);
        writer.write(Application.s("ۏ"));
        this.windValue.save(writer);
        writer.write(Application.s("ې"));
        this.gravityValue.save(writer);
        writer.write(Application.s("ۑ"));
        this.tintValue.save(writer);
        writer.write(Application.s("ے"));
        this.transparencyValue.save(writer);
        writer.write(Application.s("ۓ"));
        writer.write(Application.s("۔") + this.attached + s4);
        writer.write(Application.s("ە") + this.continuous + s4);
        writer.write(Application.s("ۖ") + this.aligned + s4);
        writer.write(Application.s("ۗ") + this.additive + s4);
        writer.write(Application.s("ۘ") + this.behind + s4);
        writer.write(Application.s("ۙ") + this.premultipliedAlpha + s4);
        writer.write(Application.s("ۚ") + this.spriteMode.toString() + s4);
        writer.write(Application.s("ۛ"));
        Array.ArrayIterator<String> it = this.imagePaths.iterator();
        while (it.hasNext()) {
            writer.write(it.next() + s4);
        }
        writer.write(s4);
    }

    public void scaleMotion(float f4) {
        if (f4 == 1.0f) {
            return;
        }
        for (RangedNumericValue rangedNumericValue : getMotionValues()) {
            rangedNumericValue.scale(f4);
        }
    }

    public void scaleSize(float f4) {
        if (f4 == 1.0f) {
            return;
        }
        scaleSize(f4, f4);
    }

    public void scaleSize(float f4, float f5) {
        if (f4 == 1.0f && f5 == 1.0f) {
            return;
        }
        for (RangedNumericValue rangedNumericValue : getXSizeValues()) {
            rangedNumericValue.scale(f4);
        }
        for (RangedNumericValue rangedNumericValue2 : getYSizeValues()) {
            rangedNumericValue2.scale(f5);
        }
    }

    public void setAdditive(boolean z4) {
        this.additive = z4;
    }

    public void setAligned(boolean z4) {
        this.aligned = z4;
    }

    public void setAttached(boolean z4) {
        this.attached = z4;
    }

    public void setBehind(boolean z4) {
        this.behind = z4;
    }

    public void setCleansUpBlendFunction(boolean z4) {
        this.cleansUpBlendFunction = z4;
    }

    public void setContinuous(boolean z4) {
        this.continuous = z4;
    }

    public void setFlip(boolean z4, boolean z5) {
        this.flipX = z4;
        this.flipY = z5;
        Particle[] particleArr = this.particles;
        if (particleArr == null) {
            return;
        }
        int length = particleArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            Particle particle = this.particles[i4];
            if (particle != null) {
                particle.flip(z4, z5);
            }
        }
    }

    public void setImagePaths(Array<String> array) {
        this.imagePaths = array;
    }

    public void setMaxParticleCount(int i4) {
        this.maxParticleCount = i4;
        this.active = new boolean[i4];
        this.activeCount = 0;
        this.particles = new Particle[i4];
    }

    public void setMinParticleCount(int i4) {
        this.minParticleCount = i4;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPosition(float f4, float f5) {
        if (this.attached) {
            float f6 = f4 - this.f8781x;
            float f7 = f5 - this.f8782y;
            boolean[] zArr = this.active;
            int length = zArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (zArr[i4]) {
                    this.particles[i4].translate(f6, f7);
                }
            }
        }
        this.f8781x = f4;
        this.f8782y = f5;
    }

    public void setPremultipliedAlpha(boolean z4) {
        this.premultipliedAlpha = z4;
    }

    public void setSpriteMode(SpriteMode spriteMode) {
        this.spriteMode = spriteMode;
    }

    public void setSprites(Array<Sprite> array) {
        Sprite first;
        this.sprites = array;
        if (array.size == 0) {
            return;
        }
        int length = this.particles.length;
        for (int i4 = 0; i4 < length; i4++) {
            Particle particle = this.particles[i4];
            if (particle == null) {
                return;
            }
            int i5 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$ParticleEmitter$SpriteMode[this.spriteMode.ordinal()];
            if (i5 == 1) {
                first = array.first();
            } else if (i5 != 2) {
                first = i5 != 3 ? null : array.random();
            } else {
                int i6 = array.size;
                int min = Math.min((int) ((1.0f - (particle.currentLife / particle.life)) * i6), i6 - 1);
                particle.frame = min;
                first = array.get(min);
            }
            particle.setRegion(first);
            particle.setOrigin(first.getOriginX(), first.getOriginY());
        }
    }

    public void start() {
        this.firstUpdate = true;
        this.allowCompletion = false;
        restart();
    }

    public void update(float f4) {
        float f5 = this.accumulator + (f4 * 1000.0f);
        this.accumulator = f5;
        if (f5 < 1.0f) {
            return;
        }
        int i4 = (int) f5;
        float f6 = i4;
        this.accumulator = f5 - f6;
        float f7 = this.delayTimer;
        if (f7 < this.delay) {
            this.delayTimer = f7 + f6;
        } else {
            if (this.firstUpdate) {
                this.firstUpdate = false;
                addParticle();
            }
            float f8 = this.durationTimer;
            if (f8 < this.duration) {
                this.durationTimer = f8 + f6;
            } else if (this.continuous && !this.allowCompletion) {
                restart();
            }
            this.emissionDelta += i4;
            float scale = this.emission + (this.emissionDiff * this.emissionValue.getScale(this.durationTimer / this.duration));
            if (scale > 0.0f) {
                float f9 = 1000.0f / scale;
                int i5 = this.emissionDelta;
                if (i5 >= f9) {
                    int min = Math.min((int) (i5 / f9), this.maxParticleCount - this.activeCount);
                    this.emissionDelta = (int) (((int) (this.emissionDelta - (min * f9))) % f9);
                    addParticles(min);
                }
            }
            int i6 = this.activeCount;
            int i7 = this.minParticleCount;
            if (i6 < i7) {
                addParticles(i7 - i6);
            }
        }
        boolean[] zArr = this.active;
        int i8 = this.activeCount;
        Particle[] particleArr = this.particles;
        int length = zArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (zArr[i9] && !updateParticle(particleArr[i9], f4, i4)) {
                zArr[i9] = false;
                i8--;
            }
        }
        this.activeCount = i8;
    }
}
