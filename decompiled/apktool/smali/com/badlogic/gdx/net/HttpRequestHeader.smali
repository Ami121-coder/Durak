.class public interface abstract Lcom/badlogic/gdx/net/HttpRequestHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Accept:Ljava/lang/String;

.field public static final AcceptCharset:Ljava/lang/String;

.field public static final AcceptDatetime:Ljava/lang/String;

.field public static final AcceptEncoding:Ljava/lang/String;

.field public static final AcceptLanguage:Ljava/lang/String;

.field public static final Authorization:Ljava/lang/String;

.field public static final CacheControl:Ljava/lang/String;

.field public static final Connection:Ljava/lang/String;

.field public static final ContentLength:Ljava/lang/String;

.field public static final ContentMD5:Ljava/lang/String;

.field public static final ContentType:Ljava/lang/String;

.field public static final Cookie:Ljava/lang/String;

.field public static final Date:Ljava/lang/String;

.field public static final Expect:Ljava/lang/String;

.field public static final From:Ljava/lang/String;

.field public static final Host:Ljava/lang/String;

.field public static final IfMatch:Ljava/lang/String;

.field public static final IfModifiedSince:Ljava/lang/String;

.field public static final IfNoneMatch:Ljava/lang/String;

.field public static final IfRange:Ljava/lang/String;

.field public static final IfUnmodifiedSince:Ljava/lang/String;

.field public static final MaxForwards:Ljava/lang/String;

.field public static final Origin:Ljava/lang/String;

.field public static final Pragma:Ljava/lang/String;

.field public static final ProxyAuthorization:Ljava/lang/String;

.field public static final Range:Ljava/lang/String;

.field public static final Referer:Ljava/lang/String;

.field public static final TE:Ljava/lang/String;

.field public static final Upgrade:Ljava/lang/String;

.field public static final UserAgent:Ljava/lang/String;

.field public static final Via:Ljava/lang/String;

.field public static final Warning:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\u0b47"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Origin:Ljava/lang/String;

    const-string v0, "\u0b48"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Warning:Ljava/lang/String;

    const-string v0, "\u0b49"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->ContentType:Ljava/lang/String;

    const-string v0, "\u0b4a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->IfModifiedSince:Ljava/lang/String;

    const-string v0, "\u0b4b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Upgrade:Ljava/lang/String;

    const-string v0, "\u0b4c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Authorization:Ljava/lang/String;

    const-string v0, "\u0b4d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->AcceptDatetime:Ljava/lang/String;

    const-string v0, "\u0b4e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->ContentMD5:Ljava/lang/String;

    const-string v0, "\u0b4f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->IfNoneMatch:Ljava/lang/String;

    const-string v0, "\u0b50"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->UserAgent:Ljava/lang/String;

    const-string v0, "\u0b51"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->AcceptLanguage:Ljava/lang/String;

    const-string v0, "\u0b52"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Cookie:Ljava/lang/String;

    const-string v0, "\u0b53"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Accept:Ljava/lang/String;

    const-string v0, "\u0b54"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->AcceptCharset:Ljava/lang/String;

    const-string v0, "\u0b55"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->IfRange:Ljava/lang/String;

    const-string v0, "\u0b56"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Connection:Ljava/lang/String;

    const-string v0, "\u0b57"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->IfMatch:Ljava/lang/String;

    const-string v0, "\u0b58"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->MaxForwards:Ljava/lang/String;

    const-string v0, "\u0b59"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Referer:Ljava/lang/String;

    const-string v0, "\u0b5a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Host:Ljava/lang/String;

    const-string v0, "\u0b5b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->From:Ljava/lang/String;

    const-string v0, "\u0b5c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Pragma:Ljava/lang/String;

    const-string v0, "\u0b5d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->IfUnmodifiedSince:Ljava/lang/String;

    const-string v0, "\u0b5e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Range:Ljava/lang/String;

    const-string v0, "\u0b5f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Date:Ljava/lang/String;

    const-string v0, "\u0b60"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Via:Ljava/lang/String;

    const-string v0, "\u0b61"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->TE:Ljava/lang/String;

    const-string v0, "\u0b62"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->Expect:Ljava/lang/String;

    const-string v0, "\u0b63"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->ProxyAuthorization:Ljava/lang/String;

    const-string v0, "\u0b64"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->CacheControl:Ljava/lang/String;

    const-string v0, "\u0b65"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->ContentLength:Ljava/lang/String;

    const-string v0, "\u0b66"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpRequestHeader;->AcceptEncoding:Ljava/lang/String;

    return-void
.end method
