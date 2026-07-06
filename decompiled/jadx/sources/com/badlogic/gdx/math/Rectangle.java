package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Rectangle implements Serializable, Shape2D {
    private static final long serialVersionUID = 5733252015138115702L;
    public static final Rectangle tmp = new Rectangle();
    public static final Rectangle tmp2 = new Rectangle();
    public float height;
    public float width;

    /* renamed from: x, reason: collision with root package name */
    public float f8836x;

    /* renamed from: y, reason: collision with root package name */
    public float f8837y;

    public Rectangle() {
    }

    public Rectangle(float f4, float f5, float f6, float f7) {
        this.f8836x = f4;
        this.f8837y = f5;
        this.width = f6;
        this.height = f7;
    }

    public Rectangle(Rectangle rectangle) {
        this.f8836x = rectangle.f8836x;
        this.f8837y = rectangle.f8837y;
        this.width = rectangle.width;
        this.height = rectangle.height;
    }

    public float area() {
        return this.width * this.height;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(float f4, float f5) {
        float f6 = this.f8836x;
        if (f6 <= f4 && f6 + this.width >= f4) {
            float f7 = this.f8837y;
            if (f7 <= f5 && f7 + this.height >= f5) {
                return true;
            }
        }
        return false;
    }

    public boolean contains(Circle circle) {
        float f4 = circle.f8811x;
        float f5 = circle.radius;
        float f6 = f4 - f5;
        float f7 = this.f8836x;
        if (f6 >= f7 && f4 + f5 <= f7 + this.width) {
            float f8 = circle.f8812y;
            float f9 = f8 - f5;
            float f10 = this.f8837y;
            if (f9 >= f10 && f8 + f5 <= f10 + this.height) {
                return true;
            }
        }
        return false;
    }

    public boolean contains(Rectangle rectangle) {
        float f4 = rectangle.f8836x;
        float f5 = rectangle.width + f4;
        float f6 = rectangle.f8837y;
        float f7 = rectangle.height + f6;
        float f8 = this.f8836x;
        if (f4 > f8) {
            float f9 = this.width;
            if (f4 < f8 + f9 && f5 > f8 && f5 < f8 + f9) {
                float f10 = this.f8837y;
                if (f6 > f10) {
                    float f11 = this.height;
                    if (f6 < f10 + f11 && f7 > f10 && f7 < f10 + f11) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(Vector2 vector2) {
        return contains(vector2.f8838x, vector2.f8839y);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle rectangle = (Rectangle) obj;
        return NumberUtils.floatToRawIntBits(this.height) == NumberUtils.floatToRawIntBits(rectangle.height) && NumberUtils.floatToRawIntBits(this.width) == NumberUtils.floatToRawIntBits(rectangle.width) && NumberUtils.floatToRawIntBits(this.f8836x) == NumberUtils.floatToRawIntBits(rectangle.f8836x) && NumberUtils.floatToRawIntBits(this.f8837y) == NumberUtils.floatToRawIntBits(rectangle.f8837y);
    }

    public Rectangle fitInside(Rectangle rectangle) {
        float aspectRatio = getAspectRatio();
        if (aspectRatio < rectangle.getAspectRatio()) {
            float f4 = rectangle.height;
            setSize(aspectRatio * f4, f4);
        } else {
            float f5 = rectangle.width;
            setSize(f5, f5 / aspectRatio);
        }
        setPosition((rectangle.f8836x + (rectangle.width / 2.0f)) - (this.width / 2.0f), (rectangle.f8837y + (rectangle.height / 2.0f)) - (this.height / 2.0f));
        return this;
    }

    public Rectangle fitOutside(Rectangle rectangle) {
        float aspectRatio = getAspectRatio();
        if (aspectRatio > rectangle.getAspectRatio()) {
            float f4 = rectangle.height;
            setSize(aspectRatio * f4, f4);
        } else {
            float f5 = rectangle.width;
            setSize(f5, f5 / aspectRatio);
        }
        setPosition((rectangle.f8836x + (rectangle.width / 2.0f)) - (this.width / 2.0f), (rectangle.f8837y + (rectangle.height / 2.0f)) - (this.height / 2.0f));
        return this;
    }

    public Rectangle fromString(String str) {
        int indexOf = str.indexOf(44, 1);
        int i4 = indexOf + 1;
        int indexOf2 = str.indexOf(44, i4);
        int i5 = indexOf2 + 1;
        int indexOf3 = str.indexOf(44, i5);
        if (indexOf != -1 && indexOf2 != -1 && indexOf3 != -1 && str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']') {
            try {
                return set(Float.parseFloat(str.substring(1, indexOf)), Float.parseFloat(str.substring(i4, indexOf2)), Float.parseFloat(str.substring(i5, indexOf3)), Float.parseFloat(str.substring(indexOf3 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException(Application.s("ۜ") + str);
    }

    public float getAspectRatio() {
        float f4 = this.height;
        if (f4 == 0.0f) {
            return Float.NaN;
        }
        return this.width / f4;
    }

    public Vector2 getCenter(Vector2 vector2) {
        vector2.f8838x = this.f8836x + (this.width / 2.0f);
        vector2.f8839y = this.f8837y + (this.height / 2.0f);
        return vector2;
    }

    public float getHeight() {
        return this.height;
    }

    public Vector2 getPosition(Vector2 vector2) {
        return vector2.set(this.f8836x, this.f8837y);
    }

    public Vector2 getSize(Vector2 vector2) {
        return vector2.set(this.width, this.height);
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f8836x;
    }

    public float getY() {
        return this.f8837y;
    }

    public int hashCode() {
        return ((((((NumberUtils.floatToRawIntBits(this.height) + 31) * 31) + NumberUtils.floatToRawIntBits(this.width)) * 31) + NumberUtils.floatToRawIntBits(this.f8836x)) * 31) + NumberUtils.floatToRawIntBits(this.f8837y);
    }

    public Rectangle merge(float f4, float f5) {
        float min = Math.min(this.f8836x, f4);
        float max = Math.max(this.f8836x + this.width, f4);
        this.f8836x = min;
        this.width = max - min;
        float min2 = Math.min(this.f8837y, f5);
        float max2 = Math.max(this.f8837y + this.height, f5);
        this.f8837y = min2;
        this.height = max2 - min2;
        return this;
    }

    public Rectangle merge(Rectangle rectangle) {
        float min = Math.min(this.f8836x, rectangle.f8836x);
        float max = Math.max(this.f8836x + this.width, rectangle.f8836x + rectangle.width);
        this.f8836x = min;
        this.width = max - min;
        float min2 = Math.min(this.f8837y, rectangle.f8837y);
        float max2 = Math.max(this.f8837y + this.height, rectangle.f8837y + rectangle.height);
        this.f8837y = min2;
        this.height = max2 - min2;
        return this;
    }

    public Rectangle merge(Vector2 vector2) {
        return merge(vector2.f8838x, vector2.f8839y);
    }

    public Rectangle merge(Vector2[] vector2Arr) {
        float f4 = this.f8836x;
        float f5 = this.width + f4;
        float f6 = this.f8837y;
        float f7 = this.height + f6;
        for (Vector2 vector2 : vector2Arr) {
            f4 = Math.min(f4, vector2.f8838x);
            f5 = Math.max(f5, vector2.f8838x);
            f6 = Math.min(f6, vector2.f8839y);
            f7 = Math.max(f7, vector2.f8839y);
        }
        this.f8836x = f4;
        this.width = f5 - f4;
        this.f8837y = f6;
        this.height = f7 - f6;
        return this;
    }

    public boolean overlaps(Rectangle rectangle) {
        float f4 = this.f8836x;
        float f5 = rectangle.f8836x;
        if (f4 < rectangle.width + f5 && f4 + this.width > f5) {
            float f6 = this.f8837y;
            float f7 = rectangle.f8837y;
            if (f6 < rectangle.height + f7 && f6 + this.height > f7) {
                return true;
            }
        }
        return false;
    }

    public float perimeter() {
        return (this.width + this.height) * 2.0f;
    }

    public Rectangle set(float f4, float f5, float f6, float f7) {
        this.f8836x = f4;
        this.f8837y = f5;
        this.width = f6;
        this.height = f7;
        return this;
    }

    public Rectangle set(Rectangle rectangle) {
        this.f8836x = rectangle.f8836x;
        this.f8837y = rectangle.f8837y;
        this.width = rectangle.width;
        this.height = rectangle.height;
        return this;
    }

    public Rectangle setCenter(float f4, float f5) {
        setPosition(f4 - (this.width / 2.0f), f5 - (this.height / 2.0f));
        return this;
    }

    public Rectangle setCenter(Vector2 vector2) {
        setPosition(vector2.f8838x - (this.width / 2.0f), vector2.f8839y - (this.height / 2.0f));
        return this;
    }

    public Rectangle setHeight(float f4) {
        this.height = f4;
        return this;
    }

    public Rectangle setPosition(float f4, float f5) {
        this.f8836x = f4;
        this.f8837y = f5;
        return this;
    }

    public Rectangle setPosition(Vector2 vector2) {
        this.f8836x = vector2.f8838x;
        this.f8837y = vector2.f8839y;
        return this;
    }

    public Rectangle setSize(float f4) {
        this.width = f4;
        this.height = f4;
        return this;
    }

    public Rectangle setSize(float f4, float f5) {
        this.width = f4;
        this.height = f5;
        return this;
    }

    public Rectangle setWidth(float f4) {
        this.width = f4;
        return this;
    }

    public Rectangle setX(float f4) {
        this.f8836x = f4;
        return this;
    }

    public Rectangle setY(float f4) {
        this.f8837y = f4;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("\u06dd"));
        sb.append(this.f8836x);
        String s4 = Application.s("۞");
        sb.append(s4);
        sb.append(this.f8837y);
        sb.append(s4);
        sb.append(this.width);
        sb.append(s4);
        sb.append(this.height);
        sb.append(Application.s("۟"));
        return sb.toString();
    }
}
