.class public interface abstract Lio/appmetrica/analytics/internal/IAppMetricaService;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/appmetrica/analytics/internal/IAppMetricaService$_Parcel;,
        Lio/appmetrica/analytics/internal/IAppMetricaService$Stub;,
        Lio/appmetrica/analytics/internal/IAppMetricaService$Default;
    }
.end annotation


# static fields
.field public static final DESCRIPTOR:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\ufdf8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/internal/IAppMetricaService;->DESCRIPTOR:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract pauseUserSession(Landroid/os/Bundle;)V
.end method

.method public abstract reportData(ILandroid/os/Bundle;)V
.end method

.method public abstract resumeUserSession(Landroid/os/Bundle;)V
.end method
