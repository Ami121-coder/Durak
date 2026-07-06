package com.badlogic.gdx;

import com.badlogic.gdx.input.NativeInputConfiguration;
import com.badlogic.gdx.utils.ObjectIntMap;

/* loaded from: classes.dex */
public interface Input {

    /* loaded from: classes.dex */
    public static class Buttons {
        public static final int BACK = 3;
        public static final int FORWARD = 4;
        public static final int LEFT = 0;
        public static final int MIDDLE = 2;
        public static final int RIGHT = 1;
    }

    /* loaded from: classes.dex */
    public interface InputStringValidator {
        boolean validate(String str);
    }

    /* loaded from: classes.dex */
    public interface KeyboardHeightObserver {
        void onKeyboardHeightChanged(int i4);
    }

    /* loaded from: classes.dex */
    public static class Keys {
        public static final int A = 29;
        public static final int ALT_LEFT = 57;
        public static final int ALT_RIGHT = 58;
        public static final int ANY_KEY = -1;
        public static final int APOSTROPHE = 75;
        public static final int AT = 77;
        public static final int B = 30;
        public static final int BACK = 4;
        public static final int BACKSLASH = 73;
        public static final int BACKSPACE = 67;
        public static final int BUTTON_A = 96;
        public static final int BUTTON_B = 97;
        public static final int BUTTON_C = 98;
        public static final int BUTTON_CIRCLE = 255;
        public static final int BUTTON_L1 = 102;
        public static final int BUTTON_L2 = 104;
        public static final int BUTTON_MODE = 110;
        public static final int BUTTON_R1 = 103;
        public static final int BUTTON_R2 = 105;
        public static final int BUTTON_SELECT = 109;
        public static final int BUTTON_START = 108;
        public static final int BUTTON_THUMBL = 106;
        public static final int BUTTON_THUMBR = 107;
        public static final int BUTTON_X = 99;
        public static final int BUTTON_Y = 100;
        public static final int BUTTON_Z = 101;
        public static final int C = 31;
        public static final int CALL = 5;
        public static final int CAMERA = 27;
        public static final int CAPS_LOCK = 115;
        public static final int CENTER = 23;
        public static final int CLEAR = 28;
        public static final int COLON = 243;
        public static final int COMMA = 55;
        public static final int CONTROL_LEFT = 129;
        public static final int CONTROL_RIGHT = 130;
        public static final int D = 32;
        public static final int DEL = 67;
        public static final int DOWN = 20;
        public static final int DPAD_CENTER = 23;
        public static final int DPAD_DOWN = 20;
        public static final int DPAD_LEFT = 21;
        public static final int DPAD_RIGHT = 22;
        public static final int DPAD_UP = 19;
        public static final int E = 33;
        public static final int END = 123;
        public static final int ENDCALL = 6;
        public static final int ENTER = 66;
        public static final int ENVELOPE = 65;
        public static final int EQUALS = 70;
        public static final int ESCAPE = 111;
        public static final int EXPLORER = 64;
        public static final int F = 34;
        public static final int F1 = 131;
        public static final int F10 = 140;
        public static final int F11 = 141;
        public static final int F12 = 142;
        public static final int F13 = 183;
        public static final int F14 = 184;
        public static final int F15 = 185;
        public static final int F16 = 186;
        public static final int F17 = 187;
        public static final int F18 = 188;
        public static final int F19 = 189;
        public static final int F2 = 132;
        public static final int F20 = 190;
        public static final int F21 = 191;
        public static final int F22 = 192;
        public static final int F23 = 193;
        public static final int F24 = 194;
        public static final int F3 = 133;
        public static final int F4 = 134;
        public static final int F5 = 135;
        public static final int F6 = 136;
        public static final int F7 = 137;
        public static final int F8 = 138;
        public static final int F9 = 139;
        public static final int FOCUS = 80;
        public static final int FORWARD_DEL = 112;
        public static final int G = 35;
        public static final int GRAVE = 68;
        public static final int H = 36;
        public static final int HEADSETHOOK = 79;
        public static final int HOME = 3;
        public static final int I = 37;
        public static final int INSERT = 124;
        public static final int J = 38;
        public static final int K = 39;
        public static final int L = 40;
        public static final int LEFT = 21;
        public static final int LEFT_BRACKET = 71;
        public static final int M = 41;
        public static final int MAX_KEYCODE = 255;
        public static final int MEDIA_FAST_FORWARD = 90;
        public static final int MEDIA_NEXT = 87;
        public static final int MEDIA_PLAY_PAUSE = 85;
        public static final int MEDIA_PREVIOUS = 88;
        public static final int MEDIA_REWIND = 89;
        public static final int MEDIA_STOP = 86;
        public static final int MENU = 82;
        public static final int META_ALT_LEFT_ON = 16;
        public static final int META_ALT_ON = 2;
        public static final int META_ALT_RIGHT_ON = 32;
        public static final int META_SHIFT_LEFT_ON = 64;
        public static final int META_SHIFT_ON = 1;
        public static final int META_SHIFT_RIGHT_ON = 128;
        public static final int META_SYM_ON = 4;
        public static final int MINUS = 69;
        public static final int MUTE = 91;
        public static final int N = 42;
        public static final int NOTIFICATION = 83;
        public static final int NUM = 78;
        public static final int NUMPAD_0 = 144;
        public static final int NUMPAD_1 = 145;
        public static final int NUMPAD_2 = 146;
        public static final int NUMPAD_3 = 147;
        public static final int NUMPAD_4 = 148;
        public static final int NUMPAD_5 = 149;
        public static final int NUMPAD_6 = 150;
        public static final int NUMPAD_7 = 151;
        public static final int NUMPAD_8 = 152;
        public static final int NUMPAD_9 = 153;
        public static final int NUMPAD_ADD = 157;
        public static final int NUMPAD_COMMA = 159;
        public static final int NUMPAD_DIVIDE = 154;
        public static final int NUMPAD_DOT = 158;
        public static final int NUMPAD_ENTER = 160;
        public static final int NUMPAD_EQUALS = 161;
        public static final int NUMPAD_LEFT_PAREN = 162;
        public static final int NUMPAD_MULTIPLY = 155;
        public static final int NUMPAD_RIGHT_PAREN = 163;
        public static final int NUMPAD_SUBTRACT = 156;
        public static final int NUM_0 = 7;
        public static final int NUM_1 = 8;
        public static final int NUM_2 = 9;
        public static final int NUM_3 = 10;
        public static final int NUM_4 = 11;
        public static final int NUM_5 = 12;
        public static final int NUM_6 = 13;
        public static final int NUM_7 = 14;
        public static final int NUM_8 = 15;
        public static final int NUM_9 = 16;
        public static final int NUM_LOCK = 143;
        public static final int O = 43;
        public static final int P = 44;
        public static final int PAGE_DOWN = 93;
        public static final int PAGE_UP = 92;
        public static final int PAUSE = 121;
        public static final int PERIOD = 56;
        public static final int PICTSYMBOLS = 94;
        public static final int PLUS = 81;
        public static final int POUND = 18;
        public static final int POWER = 26;
        public static final int PRINT_SCREEN = 120;
        public static final int Q = 45;
        public static final int R = 46;
        public static final int RIGHT = 22;
        public static final int RIGHT_BRACKET = 72;
        public static final int S = 47;
        public static final int SCROLL_LOCK = 116;
        public static final int SEARCH = 84;
        public static final int SEMICOLON = 74;
        public static final int SHIFT_LEFT = 59;
        public static final int SHIFT_RIGHT = 60;
        public static final int SLASH = 76;
        public static final int SOFT_LEFT = 1;
        public static final int SOFT_RIGHT = 2;
        public static final int SPACE = 62;
        public static final int STAR = 17;
        public static final int SWITCH_CHARSET = 95;
        public static final int SYM = 63;
        public static final int T = 48;
        public static final int TAB = 61;
        public static final int U = 49;
        public static final int UNKNOWN = 0;
        public static final int UP = 19;
        public static final int V = 50;
        public static final int VOLUME_DOWN = 25;
        public static final int VOLUME_UP = 24;
        public static final int W = 51;
        public static final int X = 52;
        public static final int Y = 53;
        public static final int Z = 54;
        private static ObjectIntMap<String> keyNames;

        private static void initializeKeyNames() {
            keyNames = new ObjectIntMap<>();
            for (int i4 = 0; i4 < 256; i4++) {
                String keys = toString(i4);
                if (keys != null) {
                    keyNames.put(keys, i4);
                }
            }
        }

        public static String toString(int i4) {
            if (i4 < 0) {
                throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("Ϸ") + i4);
            }
            if (i4 > 255) {
                throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("϶") + i4);
            }
            if (i4 == 115) {
                return com.google.android.play.core.common.Application.s("ϵ");
            }
            if (i4 == 116) {
                return com.google.android.play.core.common.Application.s("ϴ");
            }
            if (i4 == 120) {
                return com.google.android.play.core.common.Application.s("ϳ");
            }
            if (i4 == 121) {
                return com.google.android.play.core.common.Application.s("ϲ");
            }
            if (i4 == 123) {
                return com.google.android.play.core.common.Application.s("ϱ");
            }
            if (i4 == 124) {
                return com.google.android.play.core.common.Application.s("ϰ");
            }
            if (i4 == 243) {
                return com.google.android.play.core.common.Application.s("ϯ");
            }
            switch (i4) {
                case 0:
                    return com.google.android.play.core.common.Application.s("Ϯ");
                case 1:
                    return com.google.android.play.core.common.Application.s("ϭ");
                case 2:
                    return com.google.android.play.core.common.Application.s("Ϭ");
                case 3:
                    return com.google.android.play.core.common.Application.s("ϫ");
                case 4:
                    return com.google.android.play.core.common.Application.s("Ϫ");
                case 5:
                    return com.google.android.play.core.common.Application.s("ϩ");
                case 6:
                    return com.google.android.play.core.common.Application.s("Ϩ");
                case 7:
                    return com.google.android.play.core.common.Application.s("ϧ");
                case 8:
                    return com.google.android.play.core.common.Application.s("Ϧ");
                case 9:
                    return com.google.android.play.core.common.Application.s("ϥ");
                case 10:
                    return com.google.android.play.core.common.Application.s("Ϥ");
                case 11:
                    return com.google.android.play.core.common.Application.s("ϣ");
                case 12:
                    return com.google.android.play.core.common.Application.s("Ϣ");
                case 13:
                    return com.google.android.play.core.common.Application.s("ϡ");
                case 14:
                    return com.google.android.play.core.common.Application.s("Ϡ");
                case 15:
                    return com.google.android.play.core.common.Application.s("ϟ");
                case 16:
                    return com.google.android.play.core.common.Application.s("Ϟ");
                case 17:
                    return com.google.android.play.core.common.Application.s("ϝ");
                case 18:
                    return com.google.android.play.core.common.Application.s("Ϝ");
                case 19:
                    return com.google.android.play.core.common.Application.s("ϛ");
                case 20:
                    return com.google.android.play.core.common.Application.s("Ϛ");
                case 21:
                    return com.google.android.play.core.common.Application.s("ϙ");
                case 22:
                    return com.google.android.play.core.common.Application.s("Ϙ");
                case 23:
                    return com.google.android.play.core.common.Application.s("ϗ");
                case 24:
                    return com.google.android.play.core.common.Application.s("ϖ");
                case 25:
                    return com.google.android.play.core.common.Application.s("ϕ");
                case 26:
                    return com.google.android.play.core.common.Application.s("ϔ");
                case 27:
                    return com.google.android.play.core.common.Application.s("ϓ");
                case 28:
                    return com.google.android.play.core.common.Application.s("ϒ");
                case 29:
                    return com.google.android.play.core.common.Application.s("ϑ");
                case 30:
                    return com.google.android.play.core.common.Application.s("ϐ");
                case 31:
                    return com.google.android.play.core.common.Application.s("Ϗ");
                case 32:
                    return com.google.android.play.core.common.Application.s("ώ");
                case 33:
                    return com.google.android.play.core.common.Application.s("ύ");
                case 34:
                    return com.google.android.play.core.common.Application.s("ό");
                case 35:
                    return com.google.android.play.core.common.Application.s("ϋ");
                case 36:
                    return com.google.android.play.core.common.Application.s("ϊ");
                case 37:
                    return com.google.android.play.core.common.Application.s("ω");
                case 38:
                    return com.google.android.play.core.common.Application.s("ψ");
                case 39:
                    return com.google.android.play.core.common.Application.s("χ");
                case 40:
                    return com.google.android.play.core.common.Application.s("φ");
                case 41:
                    return com.google.android.play.core.common.Application.s("υ");
                case 42:
                    return com.google.android.play.core.common.Application.s("τ");
                case 43:
                    return com.google.android.play.core.common.Application.s("σ");
                case 44:
                    return com.google.android.play.core.common.Application.s("ς");
                case 45:
                    return com.google.android.play.core.common.Application.s("ρ");
                case 46:
                    return com.google.android.play.core.common.Application.s("π");
                case 47:
                    return com.google.android.play.core.common.Application.s("ο");
                case 48:
                    return com.google.android.play.core.common.Application.s("ξ");
                case 49:
                    return com.google.android.play.core.common.Application.s("ν");
                case 50:
                    return com.google.android.play.core.common.Application.s("μ");
                case 51:
                    return com.google.android.play.core.common.Application.s("λ");
                case 52:
                    return com.google.android.play.core.common.Application.s("κ");
                case 53:
                    return com.google.android.play.core.common.Application.s("ι");
                case 54:
                    return com.google.android.play.core.common.Application.s("θ");
                case 55:
                    return com.google.android.play.core.common.Application.s("η");
                case 56:
                    return com.google.android.play.core.common.Application.s("ζ");
                case 57:
                    return com.google.android.play.core.common.Application.s("ε");
                case 58:
                    return com.google.android.play.core.common.Application.s("δ");
                case 59:
                    return com.google.android.play.core.common.Application.s("γ");
                case 60:
                    return com.google.android.play.core.common.Application.s("β");
                case 61:
                    return com.google.android.play.core.common.Application.s("α");
                case 62:
                    return com.google.android.play.core.common.Application.s("ΰ");
                case 63:
                    return com.google.android.play.core.common.Application.s("ί");
                case 64:
                    return com.google.android.play.core.common.Application.s("ή");
                case 65:
                    return com.google.android.play.core.common.Application.s("έ");
                case 66:
                    return com.google.android.play.core.common.Application.s("ά");
                case 67:
                    return com.google.android.play.core.common.Application.s("Ϋ");
                case 68:
                    return com.google.android.play.core.common.Application.s("Ϊ");
                case 69:
                    return com.google.android.play.core.common.Application.s("Ω");
                case 70:
                    return com.google.android.play.core.common.Application.s("Ψ");
                case 71:
                    return com.google.android.play.core.common.Application.s("Χ");
                case 72:
                    return com.google.android.play.core.common.Application.s("Φ");
                case 73:
                    return com.google.android.play.core.common.Application.s("Υ");
                case 74:
                    return com.google.android.play.core.common.Application.s("Τ");
                case 75:
                    return com.google.android.play.core.common.Application.s("Σ");
                case 76:
                    return com.google.android.play.core.common.Application.s("\u03a2");
                case 77:
                    return com.google.android.play.core.common.Application.s("Ρ");
                case 78:
                    return com.google.android.play.core.common.Application.s("Π");
                case 79:
                    return com.google.android.play.core.common.Application.s("Ο");
                case 80:
                    return com.google.android.play.core.common.Application.s("Ξ");
                case 81:
                    return com.google.android.play.core.common.Application.s("Ν");
                case 82:
                    return com.google.android.play.core.common.Application.s("Μ");
                case 83:
                    return com.google.android.play.core.common.Application.s("Λ");
                case 84:
                    return com.google.android.play.core.common.Application.s("Κ");
                case 85:
                    return com.google.android.play.core.common.Application.s("Ι");
                case 86:
                    return com.google.android.play.core.common.Application.s("Θ");
                case 87:
                    return com.google.android.play.core.common.Application.s("Η");
                case 88:
                    return com.google.android.play.core.common.Application.s("Ζ");
                case 89:
                    return com.google.android.play.core.common.Application.s("Ε");
                case 90:
                    return com.google.android.play.core.common.Application.s("Δ");
                case 91:
                    return com.google.android.play.core.common.Application.s("Γ");
                case 92:
                    return com.google.android.play.core.common.Application.s("Β");
                case 93:
                    return com.google.android.play.core.common.Application.s("Α");
                case 94:
                    return com.google.android.play.core.common.Application.s("ΐ");
                case 95:
                    return com.google.android.play.core.common.Application.s("Ώ");
                case 96:
                    return com.google.android.play.core.common.Application.s("Ύ");
                case 97:
                    return com.google.android.play.core.common.Application.s("\u038d");
                case 98:
                    return com.google.android.play.core.common.Application.s("Ό");
                case 99:
                    return com.google.android.play.core.common.Application.s("\u038b");
                case 100:
                    return com.google.android.play.core.common.Application.s("Ί");
                case 101:
                    return com.google.android.play.core.common.Application.s("Ή");
                case 102:
                    return com.google.android.play.core.common.Application.s("Έ");
                case 103:
                    return com.google.android.play.core.common.Application.s("·");
                case 104:
                    return com.google.android.play.core.common.Application.s("Ά");
                case 105:
                    return com.google.android.play.core.common.Application.s("΅");
                case 106:
                    return com.google.android.play.core.common.Application.s("΄");
                case 107:
                    return com.google.android.play.core.common.Application.s("\u0383");
                case 108:
                    return com.google.android.play.core.common.Application.s("\u0382");
                case 109:
                    return com.google.android.play.core.common.Application.s("\u0381");
                case 110:
                    return com.google.android.play.core.common.Application.s("\u0380");
                case 111:
                    return com.google.android.play.core.common.Application.s("Ϳ");
                case 112:
                    return com.google.android.play.core.common.Application.s(";");
                default:
                    switch (i4) {
                        case CONTROL_LEFT /* 129 */:
                            return com.google.android.play.core.common.Application.s("ͽ");
                        case CONTROL_RIGHT /* 130 */:
                            return com.google.android.play.core.common.Application.s("ͼ");
                        case F1 /* 131 */:
                            return com.google.android.play.core.common.Application.s("ͻ");
                        case F2 /* 132 */:
                            return com.google.android.play.core.common.Application.s("ͺ");
                        case F3 /* 133 */:
                            return com.google.android.play.core.common.Application.s("\u0379");
                        case F4 /* 134 */:
                            return com.google.android.play.core.common.Application.s("\u0378");
                        case F5 /* 135 */:
                            return com.google.android.play.core.common.Application.s("ͷ");
                        case F6 /* 136 */:
                            return com.google.android.play.core.common.Application.s("Ͷ");
                        case F7 /* 137 */:
                            return com.google.android.play.core.common.Application.s("͵");
                        case F8 /* 138 */:
                            return com.google.android.play.core.common.Application.s("ʹ");
                        case F9 /* 139 */:
                            return com.google.android.play.core.common.Application.s("ͳ");
                        case F10 /* 140 */:
                            return com.google.android.play.core.common.Application.s("Ͳ");
                        case F11 /* 141 */:
                            return com.google.android.play.core.common.Application.s("ͱ");
                        case F12 /* 142 */:
                            return com.google.android.play.core.common.Application.s("Ͱ");
                        case NUM_LOCK /* 143 */:
                            return com.google.android.play.core.common.Application.s("ͯ");
                        case NUMPAD_0 /* 144 */:
                            return com.google.android.play.core.common.Application.s("ͮ");
                        case NUMPAD_1 /* 145 */:
                            return com.google.android.play.core.common.Application.s("ͭ");
                        case NUMPAD_2 /* 146 */:
                            return com.google.android.play.core.common.Application.s("ͬ");
                        case NUMPAD_3 /* 147 */:
                            return com.google.android.play.core.common.Application.s("ͫ");
                        case NUMPAD_4 /* 148 */:
                            return com.google.android.play.core.common.Application.s("ͪ");
                        case NUMPAD_5 /* 149 */:
                            return com.google.android.play.core.common.Application.s("ͩ");
                        case NUMPAD_6 /* 150 */:
                            return com.google.android.play.core.common.Application.s("ͨ");
                        case NUMPAD_7 /* 151 */:
                            return com.google.android.play.core.common.Application.s("ͧ");
                        case NUMPAD_8 /* 152 */:
                            return com.google.android.play.core.common.Application.s("ͦ");
                        case NUMPAD_9 /* 153 */:
                            return com.google.android.play.core.common.Application.s("ͥ");
                        case NUMPAD_DIVIDE /* 154 */:
                            return com.google.android.play.core.common.Application.s("ͤ");
                        case NUMPAD_MULTIPLY /* 155 */:
                            return com.google.android.play.core.common.Application.s("ͣ");
                        case NUMPAD_SUBTRACT /* 156 */:
                            return com.google.android.play.core.common.Application.s("͢");
                        case NUMPAD_ADD /* 157 */:
                            return com.google.android.play.core.common.Application.s("͡");
                        case NUMPAD_DOT /* 158 */:
                            return com.google.android.play.core.common.Application.s("͠");
                        case NUMPAD_COMMA /* 159 */:
                            return com.google.android.play.core.common.Application.s("͟");
                        case NUMPAD_ENTER /* 160 */:
                            return com.google.android.play.core.common.Application.s("͞");
                        case NUMPAD_EQUALS /* 161 */:
                            return com.google.android.play.core.common.Application.s("͝");
                        case NUMPAD_LEFT_PAREN /* 162 */:
                            return com.google.android.play.core.common.Application.s("͜");
                        case NUMPAD_RIGHT_PAREN /* 163 */:
                            return com.google.android.play.core.common.Application.s("͛");
                        default:
                            switch (i4) {
                                case F13 /* 183 */:
                                    return com.google.android.play.core.common.Application.s("͚");
                                case F14 /* 184 */:
                                    return com.google.android.play.core.common.Application.s("͙");
                                case F15 /* 185 */:
                                    return com.google.android.play.core.common.Application.s("͘");
                                case F16 /* 186 */:
                                    return com.google.android.play.core.common.Application.s("͗");
                                case F17 /* 187 */:
                                    return com.google.android.play.core.common.Application.s("͖");
                                case F18 /* 188 */:
                                    return com.google.android.play.core.common.Application.s("͕");
                                case F19 /* 189 */:
                                    return com.google.android.play.core.common.Application.s("͔");
                                case F20 /* 190 */:
                                    return com.google.android.play.core.common.Application.s("͓");
                                case F21 /* 191 */:
                                    return com.google.android.play.core.common.Application.s("͒");
                                case F22 /* 192 */:
                                    return com.google.android.play.core.common.Application.s("͑");
                                case F23 /* 193 */:
                                    return com.google.android.play.core.common.Application.s("͐");
                                case F24 /* 194 */:
                                    return com.google.android.play.core.common.Application.s("͏");
                                default:
                                    return null;
                            }
                    }
            }
        }

        public static int valueOf(String str) {
            if (keyNames == null) {
                initializeKeyNames();
            }
            return keyNames.get(str, -1);
        }
    }

    /* loaded from: classes.dex */
    public enum OnscreenKeyboardType {
        Default,
        NumberPad,
        PhonePad,
        Email,
        Password,
        URI
    }

    /* loaded from: classes.dex */
    public enum Orientation {
        Landscape,
        Portrait
    }

    /* loaded from: classes.dex */
    public enum Peripheral {
        HardwareKeyboard,
        OnscreenKeyboard,
        MultitouchScreen,
        Accelerometer,
        Compass,
        Vibrator,
        HapticFeedback,
        Gyroscope,
        RotationVector,
        Pressure
    }

    /* loaded from: classes.dex */
    public interface TextInputListener {
        void canceled();

        void input(String str);
    }

    /* loaded from: classes.dex */
    public enum VibrationType {
        LIGHT,
        MEDIUM,
        HEAVY
    }

    void closeTextInputField(boolean z4);

    float getAccelerometerX();

    float getAccelerometerY();

    float getAccelerometerZ();

    float getAzimuth();

    long getCurrentEventTime();

    int getDeltaX();

    int getDeltaX(int i4);

    int getDeltaY();

    int getDeltaY(int i4);

    float getGyroscopeX();

    float getGyroscopeY();

    float getGyroscopeZ();

    InputProcessor getInputProcessor();

    int getMaxPointers();

    Orientation getNativeOrientation();

    float getPitch();

    float getPressure();

    float getPressure(int i4);

    float getRoll();

    int getRotation();

    void getRotationMatrix(float[] fArr);

    void getTextInput(TextInputListener textInputListener, String str, String str2, String str3);

    void getTextInput(TextInputListener textInputListener, String str, String str2, String str3, OnscreenKeyboardType onscreenKeyboardType);

    int getX();

    int getX(int i4);

    int getY();

    int getY(int i4);

    boolean isButtonJustPressed(int i4);

    boolean isButtonPressed(int i4);

    boolean isCatchKey(int i4);

    boolean isCursorCatched();

    boolean isKeyJustPressed(int i4);

    boolean isKeyPressed(int i4);

    boolean isPeripheralAvailable(Peripheral peripheral);

    boolean isTouched();

    boolean isTouched(int i4);

    boolean justTouched();

    void openTextInputField(NativeInputConfiguration nativeInputConfiguration);

    void setCatchKey(int i4, boolean z4);

    void setCursorCatched(boolean z4);

    void setCursorPosition(int i4, int i5);

    void setInputProcessor(InputProcessor inputProcessor);

    void setKeyboardHeightObserver(KeyboardHeightObserver keyboardHeightObserver);

    void setOnscreenKeyboardVisible(boolean z4);

    void setOnscreenKeyboardVisible(boolean z4, OnscreenKeyboardType onscreenKeyboardType);

    void vibrate(int i4);

    void vibrate(int i4, int i5, boolean z4);

    void vibrate(int i4, boolean z4);

    void vibrate(VibrationType vibrationType);
}
