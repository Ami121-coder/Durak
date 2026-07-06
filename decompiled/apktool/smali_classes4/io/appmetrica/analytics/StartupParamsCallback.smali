.class public interface abstract Lio/appmetrica/analytics/StartupParamsCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/appmetrica/analytics/StartupParamsCallback$Reason;,
        Lio/appmetrica/analytics/StartupParamsCallback$Result;
    }
.end annotation


# static fields
.field public static final APPMETRICA_DEVICE_ID:Ljava/lang/String;

.field public static final APPMETRICA_DEVICE_ID_HASH:Ljava/lang/String;

.field public static final APPMETRICA_UUID:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\uec13"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/StartupParamsCallback;->APPMETRICA_DEVICE_ID:Ljava/lang/String;

    const-string v0, "\uec14"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/StartupParamsCallback;->APPMETRICA_DEVICE_ID_HASH:Ljava/lang/String;

    const-string v0, "\uec15"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/StartupParamsCallback;->APPMETRICA_UUID:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract onReceive(Lio/appmetrica/analytics/StartupParamsCallback$Result;)V
.end method

.method public abstract onRequestError(Lio/appmetrica/analytics/StartupParamsCallback$Reason;Lio/appmetrica/analytics/StartupParamsCallback$Result;)V
.end method
