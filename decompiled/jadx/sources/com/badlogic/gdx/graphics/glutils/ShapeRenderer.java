package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Disposable;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ShapeRenderer implements Disposable {
    private boolean autoShapeType;
    private final Color color;
    private final Matrix4 combinedMatrix;
    private float defaultRectLineWidth;
    private boolean matrixDirty;
    private final Matrix4 projectionMatrix;
    private final ImmediateModeRenderer renderer;
    private ShapeType shapeType;
    private final Vector2 tmp;
    private final Matrix4 transformMatrix;

    /* loaded from: classes.dex */
    public enum ShapeType {
        Point(0),
        Line(1),
        Filled(4);

        private final int glType;

        ShapeType(int i4) {
            this.glType = i4;
        }

        public int getGlType() {
            return this.glType;
        }
    }

    public ShapeRenderer() {
        this(5000);
    }

    public ShapeRenderer(int i4) {
        this(i4, null);
    }

    public ShapeRenderer(int i4, ShaderProgram shaderProgram) {
        this.matrixDirty = false;
        Matrix4 matrix4 = new Matrix4();
        this.projectionMatrix = matrix4;
        this.transformMatrix = new Matrix4();
        this.combinedMatrix = new Matrix4();
        this.tmp = new Vector2();
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.defaultRectLineWidth = 0.75f;
        if (shaderProgram == null) {
            this.renderer = new ImmediateModeRenderer20(i4, false, true, 0);
        } else {
            this.renderer = new ImmediateModeRenderer20(i4, false, true, 0, shaderProgram);
        }
        matrix4.setToOrtho2D(0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.matrixDirty = true;
    }

    public void arc(float f4, float f5, float f6, float f7, float f8) {
        arc(f4, f5, f6, f7, f8, Math.max(1, (int) (((float) Math.cbrt(f6)) * 6.0f * (f8 / 360.0f))));
    }

    public void arc(float f4, float f5, float f6, float f7, float f8, int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("\u09a9"));
        }
        float floatBits = this.color.toFloatBits();
        float f9 = ((f8 / 360.0f) * 6.2831855f) / i4;
        float cos = MathUtils.cos(f9);
        float sin = MathUtils.sin(f9);
        float f10 = f7 * 0.017453292f;
        float cos2 = MathUtils.cos(f10) * f6;
        float sin2 = f6 * MathUtils.sin(f10);
        ShapeType shapeType = this.shapeType;
        ShapeType shapeType2 = ShapeType.Line;
        int i5 = 0;
        if (shapeType == shapeType2) {
            check(shapeType2, ShapeType.Filled, (i4 * 2) + 2);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4 + cos2, f5 + sin2, 0.0f);
            while (i5 < i4) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + cos2, f5 + sin2, 0.0f);
                float f11 = (cos * cos2) - (sin * sin2);
                sin2 = (sin2 * cos) + (cos2 * sin);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f11, f5 + sin2, 0.0f);
                i5++;
                cos2 = f11;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(cos2 + f4, sin2 + f5, 0.0f);
        } else {
            check(shapeType2, ShapeType.Filled, (i4 * 3) + 3);
            while (i5 < i4) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f4, f5, 0.0f);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + cos2, f5 + sin2, 0.0f);
                float f12 = (cos * cos2) - (sin * sin2);
                sin2 = (sin2 * cos) + (cos2 * sin);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f12, f5 + sin2, 0.0f);
                i5++;
                cos2 = f12;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(cos2 + f4, sin2 + f5, 0.0f);
        }
        this.renderer.color(floatBits);
        this.renderer.vertex(f4 + 0.0f, f5 + 0.0f, 0.0f);
    }

    public void begin() {
        if (!this.autoShapeType) {
            throw new IllegalStateException(Application.s("প"));
        }
        begin(ShapeType.Line);
    }

    public void begin(ShapeType shapeType) {
        if (this.shapeType != null) {
            throw new IllegalStateException(Application.s("ফ"));
        }
        this.shapeType = shapeType;
        if (this.matrixDirty) {
            this.combinedMatrix.set(this.projectionMatrix);
            Matrix4.mul(this.combinedMatrix.val, this.transformMatrix.val);
            this.matrixDirty = false;
        }
        this.renderer.begin(this.combinedMatrix, this.shapeType.getGlType());
    }

    public void box(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = -f9;
        float floatBits = this.color.toFloatBits();
        ShapeType shapeType = this.shapeType;
        ShapeType shapeType2 = ShapeType.Line;
        if (shapeType == shapeType2) {
            check(shapeType2, ShapeType.Filled, 24);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f6);
            this.renderer.color(floatBits);
            float f11 = f7 + f4;
            this.renderer.vertex(f11, f5, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f5, f6);
            this.renderer.color(floatBits);
            float f12 = f10 + f6;
            this.renderer.vertex(f11, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f6);
            this.renderer.color(floatBits);
            float f13 = f8 + f5;
            this.renderer.vertex(f4, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f13, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f13, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f5, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f13, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f12);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f13, f12);
            return;
        }
        check(shapeType2, ShapeType.Filled, 36);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f6);
        this.renderer.color(floatBits);
        float f14 = f7 + f4;
        this.renderer.vertex(f14, f5, f6);
        this.renderer.color(floatBits);
        float f15 = f8 + f5;
        this.renderer.vertex(f14, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f6);
        this.renderer.color(floatBits);
        float f16 = f10 + f6;
        this.renderer.vertex(f14, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f15, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f16);
        this.renderer.color(floatBits);
        this.renderer.vertex(f14, f5, f6);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, f6);
    }

    protected final void check(ShapeType shapeType, ShapeType shapeType2, int i4) {
        ShapeType shapeType3 = this.shapeType;
        if (shapeType3 == null) {
            throw new IllegalStateException(Application.s("য"));
        }
        if (shapeType3 == shapeType || shapeType3 == shapeType2) {
            if (this.matrixDirty) {
                end();
                begin(shapeType3);
                return;
            } else {
                if (this.renderer.getMaxVertices() - this.renderer.getNumVertices() < i4) {
                    ShapeType shapeType4 = this.shapeType;
                    end();
                    begin(shapeType4);
                    return;
                }
                return;
            }
        }
        if (this.autoShapeType) {
            end();
            begin(shapeType);
            return;
        }
        String s4 = Application.s("ব");
        String s5 = Application.s("ভ");
        if (shapeType2 == null) {
            throw new IllegalStateException(s5 + shapeType + s4);
        }
        throw new IllegalStateException(s5 + shapeType + Application.s("ম") + shapeType2 + s4);
    }

    public void circle(float f4, float f5, float f6) {
        circle(f4, f5, f6, Math.max(1, (int) (((float) Math.cbrt(f6)) * 6.0f)));
    }

    public void circle(float f4, float f5, float f6, int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("\u09a9"));
        }
        float floatBits = this.color.toFloatBits();
        float f7 = 6.2831855f / i4;
        float cos = MathUtils.cos(f7);
        float sin = MathUtils.sin(f7);
        ShapeType shapeType = this.shapeType;
        ShapeType shapeType2 = ShapeType.Line;
        int i5 = 0;
        if (shapeType == shapeType2) {
            check(shapeType2, ShapeType.Filled, (i4 * 2) + 2);
            float f8 = f6;
            float f9 = 0.0f;
            while (i5 < i4) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f8, f5 + f9, 0.0f);
                float f10 = (cos * f8) - (sin * f9);
                f9 = (f9 * cos) + (f8 * sin);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f10, f5 + f9, 0.0f);
                i5++;
                f8 = f10;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f8 + f4, f9 + f5, 0.0f);
        } else {
            check(shapeType2, ShapeType.Filled, (i4 * 3) + 3);
            int i6 = i4 - 1;
            float f11 = f6;
            float f12 = 0.0f;
            while (i5 < i6) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f4, f5, 0.0f);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f11, f5 + f12, 0.0f);
                float f13 = (cos * f11) - (sin * f12);
                f12 = (f12 * cos) + (f11 * sin);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f13, f5 + f12, 0.0f);
                i5++;
                f11 = f13;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11 + f4, f12 + f5, 0.0f);
        }
        this.renderer.color(floatBits);
        this.renderer.vertex(f4 + f6, f5 + 0.0f, 0.0f);
    }

    public void cone(float f4, float f5, float f6, float f7, float f8) {
        cone(f4, f5, f6, f7, f8, Math.max(1, (int) (((float) Math.sqrt(f7)) * 4.0f)));
    }

    public void cone(float f4, float f5, float f6, float f7, float f8, int i4) {
        float f9;
        float f10;
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("\u09a9"));
        }
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, (i4 * 4) + 2);
        float floatBits = this.color.toFloatBits();
        float f11 = 6.2831855f / i4;
        float cos = MathUtils.cos(f11);
        float sin = MathUtils.sin(f11);
        int i5 = 0;
        if (this.shapeType == shapeType) {
            f9 = f7;
            f10 = 0.0f;
            while (i5 < i4) {
                this.renderer.color(floatBits);
                float f12 = f4 + f9;
                float f13 = f5 + f10;
                this.renderer.vertex(f12, f13, f6);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4, f5, f6 + f8);
                this.renderer.color(floatBits);
                this.renderer.vertex(f12, f13, f6);
                float f14 = (cos * f9) - (sin * f10);
                f10 = (f10 * cos) + (f9 * sin);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4 + f14, f5 + f10, f6);
                i5++;
                f9 = f14;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f4 + f9, f5 + f10, f6);
        } else {
            int i6 = i4 - 1;
            f9 = f7;
            f10 = 0.0f;
            while (i5 < i6) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f4, f5, f6);
                this.renderer.color(floatBits);
                float f15 = f4 + f9;
                float f16 = f5 + f10;
                this.renderer.vertex(f15, f16, f6);
                float f17 = (cos * f9) - (sin * f10);
                f10 = (f10 * cos) + (f9 * sin);
                this.renderer.color(floatBits);
                float f18 = f4 + f17;
                float f19 = f5 + f10;
                this.renderer.vertex(f18, f19, f6);
                this.renderer.color(floatBits);
                this.renderer.vertex(f15, f16, f6);
                this.renderer.color(floatBits);
                this.renderer.vertex(f18, f19, f6);
                this.renderer.color(floatBits);
                this.renderer.vertex(f4, f5, f6 + f8);
                i5++;
                f9 = f17;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4 + f9, f5 + f10, f6);
        }
        this.renderer.color(floatBits);
        float f20 = f4 + f7;
        float f21 = 0.0f + f5;
        this.renderer.vertex(f20, f21, f6);
        if (this.shapeType != ShapeType.Line) {
            this.renderer.color(floatBits);
            this.renderer.vertex(f9 + f4, f10 + f5, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f20, f21, f6);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, f6 + f8);
        }
    }

    public void curve(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i4) {
        check(ShapeType.Line, null, (i4 * 2) + 2);
        float floatBits = this.color.toFloatBits();
        float f12 = 1.0f / i4;
        float f13 = f12 * f12;
        float f14 = f13 * f12;
        float f15 = f12 * 3.0f;
        float f16 = f13 * 3.0f;
        float f17 = f13 * 6.0f;
        float f18 = 6.0f * f14;
        float f19 = (f4 - (f6 * 2.0f)) + f8;
        float f20 = (f5 - (2.0f * f7)) + f9;
        float f21 = (((f6 - f8) * 3.0f) - f4) + f10;
        float f22 = (((f7 - f9) * 3.0f) - f5) + f11;
        float f23 = ((f6 - f4) * f15) + (f19 * f16) + (f21 * f14);
        float f24 = ((f7 - f5) * f15) + (f16 * f20) + (f14 * f22);
        float f25 = f21 * f18;
        float f26 = (f19 * f17) + f25;
        float f27 = f22 * f18;
        float f28 = (f20 * f17) + f27;
        float f29 = f5;
        int i5 = i4;
        float f30 = f4;
        while (true) {
            int i6 = i5 - 1;
            if (i5 <= 0) {
                this.renderer.color(floatBits);
                this.renderer.vertex(f30, f29, 0.0f);
                this.renderer.color(floatBits);
                this.renderer.vertex(f10, f11, 0.0f);
                return;
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f30, f29, 0.0f);
            f30 += f23;
            f29 += f24;
            f23 += f26;
            f24 += f28;
            f26 += f25;
            f28 += f27;
            this.renderer.color(floatBits);
            this.renderer.vertex(f30, f29, 0.0f);
            i5 = i6;
        }
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.renderer.dispose();
    }

    public void ellipse(float f4, float f5, float f6, float f7) {
        ellipse(f4, f5, f6, f7, Math.max(1, (int) (((float) Math.cbrt(Math.max(f6 * 0.5f, 0.5f * f7))) * 12.0f)));
    }

    public void ellipse(float f4, float f5, float f6, float f7, float f8) {
        ellipse(f4, f5, f6, f7, f8, Math.max(1, (int) (((float) Math.cbrt(Math.max(f6 * 0.5f, 0.5f * f7))) * 12.0f)));
    }

    public void ellipse(float f4, float f5, float f6, float f7, float f8, int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("\u09a9"));
        }
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, i4 * 3);
        float floatBits = this.color.toFloatBits();
        float f9 = 6.2831855f / i4;
        float f10 = (3.1415927f * f8) / 180.0f;
        float sin = MathUtils.sin(f10);
        float cos = MathUtils.cos(f10);
        float f11 = f4 + (f6 / 2.0f);
        float f12 = f5 + (f7 / 2.0f);
        float f13 = 0.5f;
        float f14 = f6 * 0.5f;
        int i5 = 0;
        if (this.shapeType == shapeType) {
            float f15 = f14;
            float f16 = 0.0f;
            while (i5 < i4) {
                this.renderer.color(floatBits);
                this.renderer.vertex(((cos * f15) + f11) - (sin * f16), (f15 * sin) + f12 + (f16 * cos), 0.0f);
                i5++;
                float f17 = i5 * f9;
                float cos2 = MathUtils.cos(f17) * f14;
                float sin2 = MathUtils.sin(f17) * f7 * f13;
                this.renderer.color(floatBits);
                this.renderer.vertex(((cos * cos2) + f11) - (sin * sin2), f12 + (sin * cos2) + (cos * sin2), 0.0f);
                f13 = 0.5f;
                f16 = sin2;
                f15 = cos2;
            }
            return;
        }
        float f18 = f14;
        float f19 = 0.0f;
        while (i5 < i4) {
            this.renderer.color(floatBits);
            this.renderer.vertex(((cos * f18) + f11) - (sin * f19), (f18 * sin) + f12 + (f19 * cos), 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f11, f12, 0.0f);
            i5++;
            float f20 = i5 * f9;
            float cos3 = MathUtils.cos(f20) * f14;
            float sin3 = MathUtils.sin(f20) * f7 * 0.5f;
            this.renderer.color(floatBits);
            this.renderer.vertex(((cos * cos3) + f11) - (sin * sin3), f12 + (sin * cos3) + (cos * sin3), 0.0f);
            f19 = sin3;
            f18 = cos3;
        }
    }

    public void ellipse(float f4, float f5, float f6, float f7, int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("\u09a9"));
        }
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, i4 * 3);
        float floatBits = this.color.toFloatBits();
        float f8 = 6.2831855f / i4;
        float f9 = f4 + (f6 / 2.0f);
        float f10 = f5 + (f7 / 2.0f);
        int i5 = 0;
        if (this.shapeType == shapeType) {
            while (i5 < i4) {
                this.renderer.color(floatBits);
                float f11 = f6 * 0.5f;
                float f12 = i5 * f8;
                float f13 = f7 * 0.5f;
                this.renderer.vertex((MathUtils.cos(f12) * f11) + f9, (MathUtils.sin(f12) * f13) + f10, 0.0f);
                this.renderer.color(floatBits);
                i5++;
                float f14 = i5 * f8;
                this.renderer.vertex((f11 * MathUtils.cos(f14)) + f9, (f13 * MathUtils.sin(f14)) + f10, 0.0f);
            }
            return;
        }
        while (i5 < i4) {
            this.renderer.color(floatBits);
            float f15 = f6 * 0.5f;
            float f16 = i5 * f8;
            float f17 = f7 * 0.5f;
            this.renderer.vertex((MathUtils.cos(f16) * f15) + f9, (MathUtils.sin(f16) * f17) + f10, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f9, f10, 0.0f);
            this.renderer.color(floatBits);
            i5++;
            float f18 = i5 * f8;
            this.renderer.vertex((f15 * MathUtils.cos(f18)) + f9, (f17 * MathUtils.sin(f18)) + f10, 0.0f);
        }
    }

    public void end() {
        this.renderer.end();
        this.shapeType = null;
    }

    public void flush() {
        ShapeType shapeType = this.shapeType;
        if (shapeType == null) {
            return;
        }
        end();
        begin(shapeType);
    }

    public Color getColor() {
        return this.color;
    }

    public ShapeType getCurrentType() {
        return this.shapeType;
    }

    public Matrix4 getProjectionMatrix() {
        return this.projectionMatrix;
    }

    public ImmediateModeRenderer getRenderer() {
        return this.renderer;
    }

    public Matrix4 getTransformMatrix() {
        return this.transformMatrix;
    }

    public void identity() {
        this.transformMatrix.idt();
        this.matrixDirty = true;
    }

    public boolean isDrawing() {
        return this.shapeType != null;
    }

    public final void line(float f4, float f5, float f6, float f7) {
        Color color = this.color;
        line(f4, f5, 0.0f, f6, f7, 0.0f, color, color);
    }

    public final void line(float f4, float f5, float f6, float f7, float f8, float f9) {
        Color color = this.color;
        line(f4, f5, f6, f7, f8, f9, color, color);
    }

    public void line(float f4, float f5, float f6, float f7, float f8, float f9, Color color, Color color2) {
        if (this.shapeType == ShapeType.Filled) {
            rectLine(f4, f5, f7, f8, this.defaultRectLineWidth, color, color2);
            return;
        }
        check(ShapeType.Line, null, 2);
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f4, f5, f6);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f7, f8, f9);
    }

    public final void line(float f4, float f5, float f6, float f7, Color color, Color color2) {
        line(f4, f5, 0.0f, f6, f7, 0.0f, color, color2);
    }

    public final void line(Vector2 vector2, Vector2 vector22) {
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        float f6 = vector22.f8838x;
        float f7 = vector22.f8839y;
        Color color = this.color;
        line(f4, f5, 0.0f, f6, f7, 0.0f, color, color);
    }

    public final void line(Vector3 vector3, Vector3 vector32) {
        float f4 = vector3.f8840x;
        float f5 = vector3.f8841y;
        float f6 = vector3.f8842z;
        float f7 = vector32.f8840x;
        float f8 = vector32.f8841y;
        float f9 = vector32.f8842z;
        Color color = this.color;
        line(f4, f5, f6, f7, f8, f9, color, color);
    }

    public void point(float f4, float f5, float f6) {
        ShapeType shapeType = this.shapeType;
        if (shapeType == ShapeType.Line) {
            float f7 = this.defaultRectLineWidth * 0.5f;
            line(f4 - f7, f5 - f7, f6, f4 + f7, f5 + f7, f6);
        } else if (shapeType == ShapeType.Filled) {
            float f8 = this.defaultRectLineWidth;
            float f9 = 0.5f * f8;
            box(f4 - f9, f5 - f9, f6 - f9, f8, f8, f8);
        } else {
            check(ShapeType.Point, null, 1);
            this.renderer.color(this.color);
            this.renderer.vertex(f4, f5, f6);
        }
    }

    public void polygon(float[] fArr) {
        polygon(fArr, 0, fArr.length);
    }

    public void polygon(float[] fArr, int i4, int i5) {
        float f4;
        float f5;
        if (i5 < 6) {
            throw new IllegalArgumentException(Application.s("\u09b1"));
        }
        if (i5 % 2 != 0) {
            throw new IllegalArgumentException(Application.s("র"));
        }
        check(ShapeType.Line, null, i5);
        float floatBits = this.color.toFloatBits();
        float f6 = fArr[0];
        float f7 = fArr[1];
        int i6 = i4 + i5;
        while (i4 < i6) {
            float f8 = fArr[i4];
            float f9 = fArr[i4 + 1];
            int i7 = i4 + 2;
            if (i7 >= i5) {
                f4 = f6;
                f5 = f7;
            } else {
                f4 = fArr[i7];
                f5 = fArr[i4 + 3];
            }
            this.renderer.color(floatBits);
            this.renderer.vertex(f8, f9, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            i4 = i7;
        }
    }

    public void polyline(float[] fArr) {
        polyline(fArr, 0, fArr.length);
    }

    public void polyline(float[] fArr, int i4, int i5) {
        if (i5 < 4) {
            throw new IllegalArgumentException(Application.s("\u09b3"));
        }
        if (i5 % 2 != 0) {
            throw new IllegalArgumentException(Application.s("ল"));
        }
        check(ShapeType.Line, null, i5);
        float floatBits = this.color.toFloatBits();
        int i6 = (i5 + i4) - 2;
        while (i4 < i6) {
            float f4 = fArr[i4];
            float f5 = fArr[i4 + 1];
            int i7 = i4 + 2;
            float f6 = fArr[i7];
            float f7 = fArr[i4 + 3];
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f6, f7, 0.0f);
            i4 = i7;
        }
    }

    public void rect(float f4, float f5, float f6, float f7) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 8);
        float floatBits = this.color.toFloatBits();
        if (this.shapeType != shapeType) {
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            float f8 = f6 + f4;
            this.renderer.vertex(f8, f5, 0.0f);
            this.renderer.color(floatBits);
            float f9 = f7 + f5;
            this.renderer.vertex(f8, f9, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f8, f9, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f9, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            return;
        }
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, 0.0f);
        this.renderer.color(floatBits);
        float f10 = f6 + f4;
        this.renderer.vertex(f10, f5, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f10, f5, 0.0f);
        this.renderer.color(floatBits);
        float f11 = f7 + f5;
        this.renderer.vertex(f10, f11, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f10, f11, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f11, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f11, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, 0.0f);
    }

    public void rect(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        Color color = this.color;
        rect(f4, f5, f6, f7, f8, f9, f10, f11, f12, color, color, color, color);
    }

    public void rect(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, Color color, Color color2, Color color3, Color color4) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 8);
        float cosDeg = MathUtils.cosDeg(f12);
        float sinDeg = MathUtils.sinDeg(f12);
        float f13 = -f6;
        float f14 = -f7;
        float f15 = f8 - f6;
        float f16 = f9 - f7;
        if (f10 != 1.0f || f11 != 1.0f) {
            f13 *= f10;
            f14 *= f11;
            f15 *= f10;
            f16 *= f11;
        }
        float f17 = f4 + f6;
        float f18 = f5 + f7;
        float f19 = sinDeg * f14;
        float f20 = ((cosDeg * f13) - f19) + f17;
        float f21 = f14 * cosDeg;
        float f22 = (f13 * sinDeg) + f21 + f18;
        float f23 = cosDeg * f15;
        float f24 = (f23 - f19) + f17;
        float f25 = f15 * sinDeg;
        float f26 = f21 + f25 + f18;
        float f27 = (f23 - (sinDeg * f16)) + f17;
        float f28 = f25 + (cosDeg * f16) + f18;
        float f29 = (f27 - f24) + f20;
        float f30 = f28 - (f26 - f22);
        if (this.shapeType != shapeType) {
            this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
            this.renderer.vertex(f20, f22, 0.0f);
            this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
            this.renderer.vertex(f24, f26, 0.0f);
            this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            this.renderer.vertex(f27, f28, 0.0f);
            this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            this.renderer.vertex(f27, f28, 0.0f);
            this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
            this.renderer.vertex(f29, f30, 0.0f);
            this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
            this.renderer.vertex(f20, f22, 0.0f);
            return;
        }
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f20, f22, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f24, f26, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f24, f26, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        this.renderer.vertex(f27, f28, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        this.renderer.vertex(f27, f28, 0.0f);
        this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
        this.renderer.vertex(f29, f30, 0.0f);
        this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
        this.renderer.vertex(f29, f30, 0.0f);
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f20, f22, 0.0f);
    }

    public void rect(float f4, float f5, float f6, float f7, Color color, Color color2, Color color3, Color color4) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 8);
        if (this.shapeType != shapeType) {
            this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
            float f8 = f6 + f4;
            this.renderer.vertex(f8, f5, 0.0f);
            this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            float f9 = f7 + f5;
            this.renderer.vertex(f8, f9, 0.0f);
            this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            this.renderer.vertex(f8, f9, 0.0f);
            this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
            this.renderer.vertex(f4, f9, 0.0f);
            this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
            this.renderer.vertex(f4, f5, 0.0f);
            return;
        }
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f4, f5, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        float f10 = f6 + f4;
        this.renderer.vertex(f10, f5, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f10, f5, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        float f11 = f7 + f5;
        this.renderer.vertex(f10, f11, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        this.renderer.vertex(f10, f11, 0.0f);
        this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
        this.renderer.vertex(f4, f11, 0.0f);
        this.renderer.color(color4.f8773r, color4.f8772g, color4.f8771b, color4.a);
        this.renderer.vertex(f4, f11, 0.0f);
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f4, f5, 0.0f);
    }

    public void rectLine(float f4, float f5, float f6, float f7, float f8) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 8);
        float floatBits = this.color.toFloatBits();
        Vector2 nor = this.tmp.set(f7 - f5, f4 - f6).nor();
        float f9 = f8 * 0.5f;
        float f10 = nor.f8838x * f9;
        float f11 = nor.f8839y * f9;
        if (this.shapeType != shapeType) {
            this.renderer.color(floatBits);
            this.renderer.vertex(f4 + f10, f5 + f11, 0.0f);
            this.renderer.color(floatBits);
            float f12 = f4 - f10;
            float f13 = f5 - f11;
            this.renderer.vertex(f12, f13, 0.0f);
            this.renderer.color(floatBits);
            float f14 = f6 + f10;
            float f15 = f7 + f11;
            this.renderer.vertex(f14, f15, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f6 - f10, f7 - f11, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f14, f15, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f12, f13, 0.0f);
            return;
        }
        this.renderer.color(floatBits);
        float f16 = f4 + f10;
        float f17 = f5 + f11;
        this.renderer.vertex(f16, f17, 0.0f);
        this.renderer.color(floatBits);
        float f18 = f4 - f10;
        float f19 = f5 - f11;
        this.renderer.vertex(f18, f19, 0.0f);
        this.renderer.color(floatBits);
        float f20 = f6 + f10;
        float f21 = f7 + f11;
        this.renderer.vertex(f20, f21, 0.0f);
        this.renderer.color(floatBits);
        float f22 = f6 - f10;
        float f23 = f7 - f11;
        this.renderer.vertex(f22, f23, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f20, f21, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f16, f17, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f22, f23, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f18, f19, 0.0f);
    }

    public void rectLine(float f4, float f5, float f6, float f7, float f8, Color color, Color color2) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 8);
        float floatBits = color.toFloatBits();
        float floatBits2 = color2.toFloatBits();
        Vector2 nor = this.tmp.set(f7 - f5, f4 - f6).nor();
        float f9 = f8 * 0.5f;
        float f10 = nor.f8838x * f9;
        float f11 = nor.f8839y * f9;
        if (this.shapeType != shapeType) {
            this.renderer.color(floatBits);
            this.renderer.vertex(f4 + f10, f5 + f11, 0.0f);
            this.renderer.color(floatBits);
            float f12 = f4 - f10;
            float f13 = f5 - f11;
            this.renderer.vertex(f12, f13, 0.0f);
            this.renderer.color(floatBits2);
            float f14 = f6 + f10;
            float f15 = f7 + f11;
            this.renderer.vertex(f14, f15, 0.0f);
            this.renderer.color(floatBits2);
            this.renderer.vertex(f6 - f10, f7 - f11, 0.0f);
            this.renderer.color(floatBits2);
            this.renderer.vertex(f14, f15, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f12, f13, 0.0f);
            return;
        }
        this.renderer.color(floatBits);
        float f16 = f4 + f10;
        float f17 = f5 + f11;
        this.renderer.vertex(f16, f17, 0.0f);
        this.renderer.color(floatBits);
        float f18 = f4 - f10;
        float f19 = f5 - f11;
        this.renderer.vertex(f18, f19, 0.0f);
        this.renderer.color(floatBits2);
        float f20 = f6 + f10;
        float f21 = f7 + f11;
        this.renderer.vertex(f20, f21, 0.0f);
        this.renderer.color(floatBits2);
        float f22 = f6 - f10;
        float f23 = f7 - f11;
        this.renderer.vertex(f22, f23, 0.0f);
        this.renderer.color(floatBits2);
        this.renderer.vertex(f20, f21, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f16, f17, 0.0f);
        this.renderer.color(floatBits2);
        this.renderer.vertex(f22, f23, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f18, f19, 0.0f);
    }

    public void rectLine(Vector2 vector2, Vector2 vector22, float f4) {
        rectLine(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y, f4);
    }

    public void rotate(float f4, float f5, float f6, float f7) {
        this.transformMatrix.rotate(f4, f5, f6, f7);
        this.matrixDirty = true;
    }

    public void scale(float f4, float f5, float f6) {
        this.transformMatrix.scale(f4, f5, f6);
        this.matrixDirty = true;
    }

    public void set(ShapeType shapeType) {
        ShapeType shapeType2 = this.shapeType;
        if (shapeType2 == shapeType) {
            return;
        }
        if (shapeType2 == null) {
            throw new IllegalStateException(Application.s("য"));
        }
        if (!this.autoShapeType) {
            throw new IllegalStateException(Application.s("\u09b4"));
        }
        end();
        begin(shapeType);
    }

    public void setAutoShapeType(boolean z4) {
        this.autoShapeType = z4;
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public void setProjectionMatrix(Matrix4 matrix4) {
        this.projectionMatrix.set(matrix4);
        this.matrixDirty = true;
    }

    public void setTransformMatrix(Matrix4 matrix4) {
        this.transformMatrix.set(matrix4);
        this.matrixDirty = true;
    }

    public void translate(float f4, float f5, float f6) {
        this.transformMatrix.translate(f4, f5, f6);
        this.matrixDirty = true;
    }

    public void triangle(float f4, float f5, float f6, float f7, float f8, float f9) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 6);
        float floatBits = this.color.toFloatBits();
        if (this.shapeType != shapeType) {
            this.renderer.color(floatBits);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f6, f7, 0.0f);
            this.renderer.color(floatBits);
            this.renderer.vertex(f8, f9, 0.0f);
            return;
        }
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f6, f7, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f6, f7, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f8, f9, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f8, f9, 0.0f);
        this.renderer.color(floatBits);
        this.renderer.vertex(f4, f5, 0.0f);
    }

    public void triangle(float f4, float f5, float f6, float f7, float f8, float f9, Color color, Color color2, Color color3) {
        ShapeType shapeType = ShapeType.Line;
        check(shapeType, ShapeType.Filled, 6);
        if (this.shapeType != shapeType) {
            this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
            this.renderer.vertex(f4, f5, 0.0f);
            this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
            this.renderer.vertex(f6, f7, 0.0f);
            this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            this.renderer.vertex(f8, f9, 0.0f);
            return;
        }
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f4, f5, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f6, f7, 0.0f);
        this.renderer.color(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
        this.renderer.vertex(f6, f7, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        this.renderer.vertex(f8, f9, 0.0f);
        this.renderer.color(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
        this.renderer.vertex(f8, f9, 0.0f);
        this.renderer.color(color.f8773r, color.f8772g, color.f8771b, color.a);
        this.renderer.vertex(f4, f5, 0.0f);
    }

    public void updateMatrices() {
        this.matrixDirty = true;
    }

    public void x(float f4, float f5, float f6) {
        float f7 = f4 - f6;
        float f8 = f5 - f6;
        float f9 = f4 + f6;
        float f10 = f5 + f6;
        line(f7, f8, f9, f10);
        line(f7, f10, f9, f8);
    }

    public void x(Vector2 vector2, float f4) {
        x(vector2.f8838x, vector2.f8839y, f4);
    }
}
