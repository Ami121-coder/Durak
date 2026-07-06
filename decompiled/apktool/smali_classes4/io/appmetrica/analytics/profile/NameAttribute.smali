.class public Lio/appmetrica/analytics/profile/NameAttribute;
.super Lio/appmetrica/analytics/profile/StringAttribute;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/Wm;

    const/16 v1, 0x64

    const-string v2, "\uff23"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Wm;-><init>(ILjava/lang/String;)V

    new-instance v1, Lio/appmetrica/analytics/impl/b8;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/b8;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/xl;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/xl;-><init>()V

    const-string v3, "\uff24"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3, v0, v1, v2}, Lio/appmetrica/analytics/profile/StringAttribute;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/impl/Wm;Lio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/k2;)V

    return-void
.end method
