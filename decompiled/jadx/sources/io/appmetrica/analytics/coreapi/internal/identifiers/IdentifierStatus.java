package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OK' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class IdentifierStatus {
    public static final Companion Companion;
    public static final IdentifierStatus FEATURE_DISABLED;
    public static final IdentifierStatus FORBIDDEN_BY_CLIENT_CONFIG;
    public static final IdentifierStatus IDENTIFIER_PROVIDER_UNAVAILABLE;
    public static final IdentifierStatus INVALID_ADV_ID;
    public static final IdentifierStatus NO_STARTUP;
    public static final IdentifierStatus OK;
    public static final IdentifierStatus UNKNOWN;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ IdentifierStatus[] f9718b;
    private final String a;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final IdentifierStatus from(String str) {
            IdentifierStatus identifierStatus;
            IdentifierStatus[] values = IdentifierStatus.values();
            int length = values.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    identifierStatus = null;
                    break;
                }
                identifierStatus = values[i4];
                if (p.e(identifierStatus.getValue(), str)) {
                    break;
                }
                i4++;
            }
            return identifierStatus == null ? IdentifierStatus.UNKNOWN : identifierStatus;
        }
    }

    static {
        String s4 = Application.s("\uf574");
        IdentifierStatus identifierStatus = new IdentifierStatus(s4, 0, s4);
        OK = identifierStatus;
        String s5 = Application.s("\uf575");
        IdentifierStatus identifierStatus2 = new IdentifierStatus(s5, 1, s5);
        IDENTIFIER_PROVIDER_UNAVAILABLE = identifierStatus2;
        String s6 = Application.s("\uf576");
        IdentifierStatus identifierStatus3 = new IdentifierStatus(s6, 2, s6);
        INVALID_ADV_ID = identifierStatus3;
        String s7 = Application.s("\uf577");
        IdentifierStatus identifierStatus4 = new IdentifierStatus(s7, 3, s7);
        NO_STARTUP = identifierStatus4;
        String s8 = Application.s("\uf578");
        IdentifierStatus identifierStatus5 = new IdentifierStatus(s8, 4, s8);
        FORBIDDEN_BY_CLIENT_CONFIG = identifierStatus5;
        String s9 = Application.s("\uf579");
        IdentifierStatus identifierStatus6 = new IdentifierStatus(s9, 5, s9);
        FEATURE_DISABLED = identifierStatus6;
        String s10 = Application.s("\uf57a");
        IdentifierStatus identifierStatus7 = new IdentifierStatus(s10, 6, s10);
        UNKNOWN = identifierStatus7;
        f9718b = new IdentifierStatus[]{identifierStatus, identifierStatus2, identifierStatus3, identifierStatus4, identifierStatus5, identifierStatus6, identifierStatus7};
        Companion = new Companion(null);
    }

    private IdentifierStatus(String str, int i4, String str2) {
        this.a = str2;
    }

    public static final IdentifierStatus from(String str) {
        return Companion.from(str);
    }

    public static IdentifierStatus valueOf(String str) {
        return (IdentifierStatus) Enum.valueOf(IdentifierStatus.class, str);
    }

    public static IdentifierStatus[] values() {
        return (IdentifierStatus[]) f9718b.clone();
    }

    public final String getValue() {
        return this.a;
    }
}
