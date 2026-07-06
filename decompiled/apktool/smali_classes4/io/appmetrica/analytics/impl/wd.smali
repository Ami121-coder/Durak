.class public abstract Lio/appmetrica/analytics/impl/wd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lio/appmetrica/analytics/impl/y9;


# direct methods
.method public static final declared-synchronized a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/y9;
    .locals 3

    .prologue
    const-class v0, Lio/appmetrica/analytics/impl/wd;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lio/appmetrica/analytics/impl/wd;->a:Lio/appmetrica/analytics/impl/y9;

    if-nez v1, :cond_0

    new-instance v1, Lio/appmetrica/analytics/impl/y9;

    const-string v2, "\ufdac"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, p0, v2}, Lio/appmetrica/analytics/impl/y9;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    sput-object v1, Lio/appmetrica/analytics/impl/wd;->a:Lio/appmetrica/analytics/impl/y9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method
