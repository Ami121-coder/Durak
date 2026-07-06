package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes.dex */
public abstract class Scaling {
    protected static final Vector2 temp = new Vector2();
    public static final Scaling fit = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.1
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            float f8 = f7 / f6 > f5 / f4 ? f6 / f4 : f7 / f5;
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4 * f8;
            vector2.f8839y = f5 * f8;
            return vector2;
        }
    };
    public static final Scaling contain = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.2
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            float f8 = f7 / f6 > f5 / f4 ? f6 / f4 : f7 / f5;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4 * f8;
            vector2.f8839y = f5 * f8;
            return vector2;
        }
    };
    public static final Scaling fill = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.3
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            float f8 = f7 / f6 < f5 / f4 ? f6 / f4 : f7 / f5;
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4 * f8;
            vector2.f8839y = f5 * f8;
            return vector2;
        }
    };
    public static final Scaling fillX = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.4
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            float f8 = f6 / f4;
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4 * f8;
            vector2.f8839y = f5 * f8;
            return vector2;
        }
    };
    public static final Scaling fillY = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.5
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            float f8 = f7 / f5;
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4 * f8;
            vector2.f8839y = f5 * f8;
            return vector2;
        }
    };
    public static final Scaling stretch = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.6
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f6;
            vector2.f8839y = f7;
            return vector2;
        }
    };
    public static final Scaling stretchX = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.7
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f6;
            vector2.f8839y = f5;
            return vector2;
        }
    };
    public static final Scaling stretchY = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.8
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4;
            vector2.f8839y = f7;
            return vector2;
        }
    };
    public static final Scaling none = new Scaling() { // from class: com.badlogic.gdx.utils.Scaling.9
        @Override // com.badlogic.gdx.utils.Scaling
        public Vector2 apply(float f4, float f5, float f6, float f7) {
            Vector2 vector2 = Scaling.temp;
            vector2.f8838x = f4;
            vector2.f8839y = f5;
            return vector2;
        }
    };

    public abstract Vector2 apply(float f4, float f5, float f6, float f7);
}
