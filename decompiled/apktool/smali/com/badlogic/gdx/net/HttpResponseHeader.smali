.class public interface abstract Lcom/badlogic/gdx/net/HttpResponseHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final AcceptRanges:Ljava/lang/String;

.field public static final AccessControlAllowOrigin:Ljava/lang/String;

.field public static final Age:Ljava/lang/String;

.field public static final Allow:Ljava/lang/String;

.field public static final CacheControl:Ljava/lang/String;

.field public static final Connection:Ljava/lang/String;

.field public static final ContentDisposition:Ljava/lang/String;

.field public static final ContentEncoding:Ljava/lang/String;

.field public static final ContentLanguage:Ljava/lang/String;

.field public static final ContentLength:Ljava/lang/String;

.field public static final ContentLocation:Ljava/lang/String;

.field public static final ContentMD5:Ljava/lang/String;

.field public static final ContentRange:Ljava/lang/String;

.field public static final ContentType:Ljava/lang/String;

.field public static final Date:Ljava/lang/String;

.field public static final ETag:Ljava/lang/String;

.field public static final Expires:Ljava/lang/String;

.field public static final LastModified:Ljava/lang/String;

.field public static final Link:Ljava/lang/String;

.field public static final Location:Ljava/lang/String;

.field public static final P3P:Ljava/lang/String;

.field public static final Pragma:Ljava/lang/String;

.field public static final ProxyAuthenticate:Ljava/lang/String;

.field public static final Refresh:Ljava/lang/String;

.field public static final RetryAfter:Ljava/lang/String;

.field public static final Server:Ljava/lang/String;

.field public static final SetCookie:Ljava/lang/String;

.field public static final Status:Ljava/lang/String;

.field public static final StrictTransportSecurity:Ljava/lang/String;

.field public static final Trailer:Ljava/lang/String;

.field public static final TransferEncoding:Ljava/lang/String;

.field public static final Upgrade:Ljava/lang/String;

.field public static final Vary:Ljava/lang/String;

.field public static final Via:Ljava/lang/String;

.field public static final WWWAuthenticate:Ljava/lang/String;

.field public static final Warning:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\u0b67"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Warning:Ljava/lang/String;

    const-string v0, "\u0b68"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentRange:Ljava/lang/String;

    const-string v0, "\u0b69"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentType:Ljava/lang/String;

    const-string v0, "\u0b6a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Server:Ljava/lang/String;

    const-string v0, "\u0b6b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentLanguage:Ljava/lang/String;

    const-string v0, "\u0b6c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentEncoding:Ljava/lang/String;

    const-string v0, "\u0b6d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->P3P:Ljava/lang/String;

    const-string v0, "\u0b6e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->StrictTransportSecurity:Ljava/lang/String;

    const-string v0, "\u0b6f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Upgrade:Ljava/lang/String;

    const-string v0, "\u0b70"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Trailer:Ljava/lang/String;

    const-string v0, "\u0b71"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->LastModified:Ljava/lang/String;

    const-string v0, "\u0b72"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Refresh:Ljava/lang/String;

    const-string v0, "\u0b73"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentMD5:Ljava/lang/String;

    const-string v0, "\u0b74"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->AcceptRanges:Ljava/lang/String;

    const-string v0, "\u0b75"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Age:Ljava/lang/String;

    const-string v0, "\u0b76"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->TransferEncoding:Ljava/lang/String;

    const-string v0, "\u0b77"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Status:Ljava/lang/String;

    const-string v0, "\u0b78"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->RetryAfter:Ljava/lang/String;

    const-string v0, "\u0b79"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Connection:Ljava/lang/String;

    const-string v0, "\u0b7a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Pragma:Ljava/lang/String;

    const-string v0, "\u0b7b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Date:Ljava/lang/String;

    const-string v0, "\u0b7c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Allow:Ljava/lang/String;

    const-string v0, "\u0b7d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Via:Ljava/lang/String;

    const-string v0, "\u0b7e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ProxyAuthenticate:Ljava/lang/String;

    const-string v0, "\u0b7f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentDisposition:Ljava/lang/String;

    const-string v0, "\u0b80"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ETag:Ljava/lang/String;

    const-string v0, "\u0b81"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->WWWAuthenticate:Ljava/lang/String;

    const-string v0, "\u0b82"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentLocation:Ljava/lang/String;

    const-string v0, "\u0b83"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->SetCookie:Ljava/lang/String;

    const-string v0, "\u0b84"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->AccessControlAllowOrigin:Ljava/lang/String;

    const-string v0, "\u0b85"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Vary:Ljava/lang/String;

    const-string v0, "\u0b86"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->CacheControl:Ljava/lang/String;

    const-string v0, "\u0b87"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->ContentLength:Ljava/lang/String;

    const-string v0, "\u0b88"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Expires:Ljava/lang/String;

    const-string v0, "\u0b89"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Link:Ljava/lang/String;

    const-string v0, "\u0b8a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/net/HttpResponseHeader;->Location:Ljava/lang/String;

    return-void
.end method
