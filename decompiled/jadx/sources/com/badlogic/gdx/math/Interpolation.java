package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class Interpolation {
    public static final Bounce bounce;
    public static final BounceIn bounceIn;
    public static final BounceOut bounceOut;
    public static final Interpolation circle;
    public static final Interpolation circleIn;
    public static final Interpolation circleOut;
    public static final Elastic elastic;
    public static final ElasticIn elasticIn;
    public static final ElasticOut elasticOut;
    public static final Exp exp10;
    public static final ExpIn exp10In;
    public static final ExpOut exp10Out;
    public static final Exp exp5;
    public static final ExpIn exp5In;
    public static final ExpOut exp5Out;
    public static final Interpolation fade;
    public static final PowOut fastSlow;
    public static final Pow pow2;
    public static final PowIn pow2In;
    public static final Interpolation pow2InInverse;
    public static final PowOut pow2Out;
    public static final Interpolation pow2OutInverse;
    public static final Pow pow3;
    public static final PowIn pow3In;
    public static final Interpolation pow3InInverse;
    public static final PowOut pow3Out;
    public static final Interpolation pow3OutInverse;
    public static final Pow pow4;
    public static final PowIn pow4In;
    public static final PowOut pow4Out;
    public static final Pow pow5;
    public static final PowIn pow5In;
    public static final PowOut pow5Out;
    public static final Interpolation sine;
    public static final Interpolation sineIn;
    public static final Interpolation sineOut;
    public static final PowIn slowFast;
    public static final Interpolation smoother;
    public static final Swing swing;
    public static final SwingIn swingIn;
    public static final SwingOut swingOut;
    public static final Interpolation linear = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.1
        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return f4;
        }
    };
    public static final Interpolation smooth = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.2
        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return f4 * f4 * (3.0f - (f4 * 2.0f));
        }
    };
    public static final Interpolation smooth2 = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.3
        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            float f5 = f4 * f4 * (3.0f - (f4 * 2.0f));
            return f5 * f5 * (3.0f - (f5 * 2.0f));
        }
    };

    /* loaded from: classes.dex */
    public static class Bounce extends BounceOut {
        public Bounce(int i4) {
            super(i4);
        }

        public Bounce(float[] fArr, float[] fArr2) {
            super(fArr, fArr2);
        }

        private float out(float f4) {
            float f5 = this.widths[0];
            float f6 = (f5 / 2.0f) + f4;
            return f6 < f5 ? (f6 / (f5 / 2.0f)) - 1.0f : super.apply(f4);
        }

        @Override // com.badlogic.gdx.math.Interpolation.BounceOut, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return f4 <= 0.5f ? (1.0f - out(1.0f - (f4 * 2.0f))) / 2.0f : (out((f4 * 2.0f) - 1.0f) / 2.0f) + 0.5f;
        }
    }

    /* loaded from: classes.dex */
    public static class BounceIn extends BounceOut {
        public BounceIn(int i4) {
            super(i4);
        }

        public BounceIn(float[] fArr, float[] fArr2) {
            super(fArr, fArr2);
        }

        @Override // com.badlogic.gdx.math.Interpolation.BounceOut, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return 1.0f - super.apply(1.0f - f4);
        }
    }

    /* loaded from: classes.dex */
    public static class BounceOut extends Interpolation {
        final float[] heights;
        final float[] widths;

        public BounceOut(int i4) {
            if (i4 < 2 || i4 > 5) {
                throw new IllegalArgumentException(Application.s("ଊ") + i4);
            }
            float[] fArr = new float[i4];
            this.widths = fArr;
            float[] fArr2 = new float[i4];
            this.heights = fArr2;
            fArr2[0] = 1.0f;
            if (i4 == 2) {
                fArr[0] = 0.6f;
                fArr[1] = 0.4f;
                fArr2[1] = 0.33f;
            } else if (i4 == 3) {
                fArr[0] = 0.4f;
                fArr[1] = 0.4f;
                fArr[2] = 0.2f;
                fArr2[1] = 0.33f;
                fArr2[2] = 0.1f;
            } else if (i4 == 4) {
                fArr[0] = 0.34f;
                fArr[1] = 0.34f;
                fArr[2] = 0.2f;
                fArr[3] = 0.15f;
                fArr2[1] = 0.26f;
                fArr2[2] = 0.11f;
                fArr2[3] = 0.03f;
            } else if (i4 == 5) {
                fArr[0] = 0.3f;
                fArr[1] = 0.3f;
                fArr[2] = 0.2f;
                fArr[3] = 0.1f;
                fArr[4] = 0.1f;
                fArr2[1] = 0.45f;
                fArr2[2] = 0.3f;
                fArr2[3] = 0.15f;
                fArr2[4] = 0.06f;
            }
            fArr[0] = fArr[0] * 2.0f;
        }

        public BounceOut(float[] fArr, float[] fArr2) {
            if (fArr.length != fArr2.length) {
                throw new IllegalArgumentException(Application.s("ଋ"));
            }
            this.widths = fArr;
            this.heights = fArr2;
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 == 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.widths;
            int i4 = 0;
            float f5 = f4 + (fArr[0] / 2.0f);
            int length = fArr.length;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (true) {
                if (i4 >= length) {
                    break;
                }
                f7 = this.widths[i4];
                if (f5 <= f7) {
                    f6 = this.heights[i4];
                    break;
                }
                f5 -= f7;
                i4++;
            }
            float f8 = f5 / f7;
            float f9 = (4.0f / f7) * f6 * f8;
            return 1.0f - ((f9 - (f8 * f9)) * f7);
        }
    }

    /* loaded from: classes.dex */
    public static class Elastic extends Interpolation {
        final float bounces;
        final float power;
        final float scale;
        final float value;

        public Elastic(float f4, float f5, int i4, float f6) {
            this.value = f4;
            this.power = f5;
            this.scale = f6;
            this.bounces = i4 * 3.1415927f * (i4 % 2 == 0 ? 1 : -1);
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 <= 0.5f) {
                return ((((float) Math.pow(this.value, this.power * (r8 - 1.0f))) * MathUtils.sin((f4 * 2.0f) * this.bounces)) * this.scale) / 2.0f;
            }
            return 1.0f - (((((float) Math.pow(this.value, this.power * (r8 - 1.0f))) * MathUtils.sin(((1.0f - f4) * 2.0f) * this.bounces)) * this.scale) / 2.0f);
        }
    }

    /* loaded from: classes.dex */
    public static class ElasticIn extends Elastic {
        public ElasticIn(float f4, float f5, int i4, float f6) {
            super(f4, f5, i4, f6);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Elastic, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 >= 0.99d) {
                return 1.0f;
            }
            return ((float) Math.pow(this.value, this.power * (f4 - 1.0f))) * MathUtils.sin(f4 * this.bounces) * this.scale;
        }
    }

    /* loaded from: classes.dex */
    public static class ElasticOut extends Elastic {
        public ElasticOut(float f4, float f5, int i4, float f6) {
            super(f4, f5, i4, f6);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Elastic, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 == 0.0f) {
                return 0.0f;
            }
            return 1.0f - ((((float) Math.pow(this.value, this.power * (r6 - 1.0f))) * MathUtils.sin((1.0f - f4) * this.bounces)) * this.scale);
        }
    }

    /* loaded from: classes.dex */
    public static class Exp extends Interpolation {
        final float min;
        final float power;
        final float scale;
        final float value;

        public Exp(float f4, float f5) {
            this.value = f4;
            this.power = f5;
            float pow = (float) Math.pow(f4, -f5);
            this.min = pow;
            this.scale = 1.0f / (1.0f - pow);
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return (f4 <= 0.5f ? (((float) Math.pow(this.value, this.power * ((f4 * 2.0f) - 1.0f))) - this.min) * this.scale : 2.0f - ((((float) Math.pow(this.value, (-this.power) * ((f4 * 2.0f) - 1.0f))) - this.min) * this.scale)) / 2.0f;
        }
    }

    /* loaded from: classes.dex */
    public static class ExpIn extends Exp {
        public ExpIn(float f4, float f5) {
            super(f4, f5);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Exp, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return (((float) Math.pow(this.value, this.power * (f4 - 1.0f))) - this.min) * this.scale;
        }
    }

    /* loaded from: classes.dex */
    public static class ExpOut extends Exp {
        public ExpOut(float f4, float f5) {
            super(f4, f5);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Exp, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return 1.0f - ((((float) Math.pow(this.value, (-this.power) * f4)) - this.min) * this.scale);
        }
    }

    /* loaded from: classes.dex */
    public static class Pow extends Interpolation {
        final int power;

        public Pow(int i4) {
            this.power = i4;
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 <= 0.5f) {
                return ((float) Math.pow(f4 * 2.0f, this.power)) / 2.0f;
            }
            return (((float) Math.pow((f4 - 1.0f) * 2.0f, this.power)) / (this.power % 2 == 0 ? -2 : 2)) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public static class PowIn extends Pow {
        public PowIn(int i4) {
            super(i4);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Pow, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return (float) Math.pow(f4, this.power);
        }
    }

    /* loaded from: classes.dex */
    public static class PowOut extends Pow {
        public PowOut(int i4) {
            super(i4);
        }

        @Override // com.badlogic.gdx.math.Interpolation.Pow, com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            return (((float) Math.pow(f4 - 1.0f, this.power)) * (this.power % 2 == 0 ? -1 : 1)) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public static class Swing extends Interpolation {
        private final float scale;

        public Swing(float f4) {
            this.scale = f4 * 2.0f;
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            if (f4 <= 0.5f) {
                float f5 = f4 * 2.0f;
                float f6 = this.scale;
                return ((f5 * f5) * (((1.0f + f6) * f5) - f6)) / 2.0f;
            }
            float f7 = (f4 - 1.0f) * 2.0f;
            float f8 = this.scale;
            return (((f7 * f7) * (((f8 + 1.0f) * f7) + f8)) / 2.0f) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public static class SwingIn extends Interpolation {
        private final float scale;

        public SwingIn(float f4) {
            this.scale = f4;
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            float f5 = this.scale;
            return f4 * f4 * (((1.0f + f5) * f4) - f5);
        }
    }

    /* loaded from: classes.dex */
    public static class SwingOut extends Interpolation {
        private final float scale;

        public SwingOut(float f4) {
            this.scale = f4;
        }

        @Override // com.badlogic.gdx.math.Interpolation
        public float apply(float f4) {
            float f5 = f4 - 1.0f;
            float f6 = this.scale;
            return (f5 * f5 * (((f6 + 1.0f) * f5) + f6)) + 1.0f;
        }
    }

    static {
        Interpolation interpolation = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.4
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return f4 * f4 * f4 * ((f4 * ((6.0f * f4) - 15.0f)) + 10.0f);
            }
        };
        smoother = interpolation;
        fade = interpolation;
        pow2 = new Pow(2);
        PowIn powIn = new PowIn(2);
        pow2In = powIn;
        slowFast = powIn;
        PowOut powOut = new PowOut(2);
        pow2Out = powOut;
        fastSlow = powOut;
        pow2InInverse = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.5
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                if (f4 < 1.0E-6f) {
                    return 0.0f;
                }
                return (float) Math.sqrt(f4);
            }
        };
        pow2OutInverse = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.6
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                if (f4 < 1.0E-6f) {
                    return 0.0f;
                }
                if (f4 > 1.0f) {
                    return 1.0f;
                }
                return 1.0f - ((float) Math.sqrt(-(f4 - 1.0f)));
            }
        };
        pow3 = new Pow(3);
        pow3In = new PowIn(3);
        pow3Out = new PowOut(3);
        pow3InInverse = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.7
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return (float) Math.cbrt(f4);
            }
        };
        pow3OutInverse = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.8
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return 1.0f - ((float) Math.cbrt(-(f4 - 1.0f)));
            }
        };
        pow4 = new Pow(4);
        pow4In = new PowIn(4);
        pow4Out = new PowOut(4);
        pow5 = new Pow(5);
        pow5In = new PowIn(5);
        pow5Out = new PowOut(5);
        sine = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.9
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return (1.0f - MathUtils.cos(f4 * 3.1415927f)) / 2.0f;
            }
        };
        sineIn = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.10
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return 1.0f - MathUtils.cos(f4 * 1.5707964f);
            }
        };
        sineOut = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.11
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return MathUtils.sin(f4 * 1.5707964f);
            }
        };
        exp10 = new Exp(2.0f, 10.0f);
        exp10In = new ExpIn(2.0f, 10.0f);
        exp10Out = new ExpOut(2.0f, 10.0f);
        exp5 = new Exp(2.0f, 5.0f);
        exp5In = new ExpIn(2.0f, 5.0f);
        exp5Out = new ExpOut(2.0f, 5.0f);
        circle = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.12
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                if (f4 <= 0.5f) {
                    float f5 = f4 * 2.0f;
                    return (1.0f - ((float) Math.sqrt(1.0f - (f5 * f5)))) / 2.0f;
                }
                float f6 = (f4 - 1.0f) * 2.0f;
                return (((float) Math.sqrt(1.0f - (f6 * f6))) + 1.0f) / 2.0f;
            }
        };
        circleIn = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.13
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                return 1.0f - ((float) Math.sqrt(1.0f - (f4 * f4)));
            }
        };
        circleOut = new Interpolation() { // from class: com.badlogic.gdx.math.Interpolation.14
            @Override // com.badlogic.gdx.math.Interpolation
            public float apply(float f4) {
                float f5 = f4 - 1.0f;
                return (float) Math.sqrt(1.0f - (f5 * f5));
            }
        };
        elastic = new Elastic(2.0f, 10.0f, 7, 1.0f);
        elasticIn = new ElasticIn(2.0f, 10.0f, 6, 1.0f);
        elasticOut = new ElasticOut(2.0f, 10.0f, 7, 1.0f);
        swing = new Swing(1.5f);
        swingIn = new SwingIn(2.0f);
        swingOut = new SwingOut(2.0f);
        bounce = new Bounce(4);
        bounceIn = new BounceIn(4);
        bounceOut = new BounceOut(4);
    }

    public abstract float apply(float f4);

    public float apply(float f4, float f5, float f6) {
        return f4 + ((f5 - f4) * apply(f6));
    }
}
