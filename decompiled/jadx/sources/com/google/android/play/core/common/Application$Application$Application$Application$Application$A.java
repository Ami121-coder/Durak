package com.google.android.play.core.common;

import android.util.Base64;
import java.lang.reflect.Array;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Application$Application$Application$Application$Application$A {
    public static String Drdto(String str) {
        return (str == null || str.isEmpty()) ? str : new String(Base64.decode(Application.s(str), 0));
    }

    public static String bcyf(Object obj, boolean z4) {
        if (obj == null) {
            return "null";
        }
        if (!obj.getClass().isArray()) {
            if (!(obj instanceof String)) {
                return String.valueOf(obj);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(z4 ? "\"" : "");
            sb.append(obj);
            sb.append(z4 ? "\"" : "");
            return sb.toString();
        }
        int length = Array.getLength(obj);
        if (length == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i4 = 0; i4 < length; i4++) {
            if (i4 > 0) {
                sb2.append(", ");
            }
            sb2.append(bcyf(Array.get(obj, i4), z4));
        }
        sb2.append("]");
        return sb2.toString();
    }

    public static boolean fCmb(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!obj.getClass().isArray()) {
            return obj.equals(obj2);
        }
        if (obj.getClass().getComponentType() != obj2.getClass().getComponentType()) {
            return false;
        }
        return obj.getClass().getComponentType() == Integer.TYPE ? Arrays.equals((int[]) obj, (int[]) obj2) : obj.getClass().getComponentType() == Long.TYPE ? Arrays.equals((long[]) obj, (long[]) obj2) : obj.getClass().getComponentType() == Short.TYPE ? Arrays.equals((short[]) obj, (short[]) obj2) : obj.getClass().getComponentType() == Byte.TYPE ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.getClass().getComponentType() == Character.TYPE ? Arrays.equals((char[]) obj, (char[]) obj2) : obj.getClass().getComponentType() == Float.TYPE ? Arrays.equals((float[]) obj, (float[]) obj2) : obj.getClass().getComponentType() == Double.TYPE ? Arrays.equals((double[]) obj, (double[]) obj2) : obj.getClass().getComponentType() == Boolean.TYPE ? Arrays.equals((boolean[]) obj, (boolean[]) obj2) : Arrays.equals((Object[]) obj, (Object[]) obj2);
    }

    public static Object wE(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!obj.getClass().isArray()) {
            return obj.getClass().isAssignableFrom(String.class) ? Drdto((String) obj) : obj;
        }
        int length = Array.getLength(obj);
        for (int i4 = 0; i4 < length; i4++) {
            Array.set(obj, i4, wE(Array.get(obj, i4)));
        }
        return obj;
    }

    public static int zr(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.getClass().isArray() ? obj.getClass().getComponentType() == Integer.TYPE ? Arrays.hashCode((int[]) obj) : obj.getClass().getComponentType() == Long.TYPE ? Arrays.hashCode((long[]) obj) : obj.getClass().getComponentType() == Short.TYPE ? Arrays.hashCode((short[]) obj) : obj.getClass().getComponentType() == Byte.TYPE ? Arrays.hashCode((byte[]) obj) : obj.getClass().getComponentType() == Character.TYPE ? Arrays.hashCode((char[]) obj) : obj.getClass().getComponentType() == Float.TYPE ? Arrays.hashCode((float[]) obj) : obj.getClass().getComponentType() == Double.TYPE ? Arrays.hashCode((double[]) obj) : obj.getClass().getComponentType() == Boolean.TYPE ? Arrays.hashCode((boolean[]) obj) : Arrays.hashCode((Object[]) obj) : obj.hashCode();
    }
}
