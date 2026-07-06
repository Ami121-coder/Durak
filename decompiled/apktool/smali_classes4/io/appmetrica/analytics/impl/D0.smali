.class public abstract Lio/appmetrica/analytics/impl/D0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Lio/appmetrica/analytics/impl/C6;)Lio/appmetrica/analytics/impl/Af;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v0, p0, p1}, Lio/appmetrica/analytics/impl/Af;-><init>(Landroid/content/Context;Landroid/os/ResultReceiver;)V

    return-object v0
.end method

.method public static a(Landroid/os/Handler;Lio/appmetrica/analytics/impl/C0;)Lio/appmetrica/analytics/impl/C6;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/C6;

    invoke-direct {v0, p0, p1}, Lio/appmetrica/analytics/impl/C6;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/B6;)V

    return-object v0
.end method

.method public static a(Landroid/content/Context;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)Lio/appmetrica/analytics/impl/Nl;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Nl;

    new-instance v1, Lio/appmetrica/analytics/impl/Vl;

    invoke-direct {v1, p0, p2}, Lio/appmetrica/analytics/impl/Vl;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Ue;)V

    invoke-direct {v0, p1, v1, p3}, Lio/appmetrica/analytics/impl/Nl;-><init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Vl;Landroid/os/Handler;)V

    return-object v0
.end method

.method public static a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/cd;
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/cd;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v1

    iget-object v1, v1, Lio/appmetrica/analytics/impl/c4;->c:Lio/appmetrica/analytics/impl/S3;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/S3;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v1

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v2

    invoke-virtual {v2, p0}, Lio/appmetrica/analytics/impl/c4;->b(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object p0

    new-instance v2, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v2}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;-><init>()V

    const-string v3, "\uf731"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v1, p0, v3, v2}, Lio/appmetrica/analytics/impl/cd;-><init>(Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;Lio/appmetrica/analytics/impl/yd;Ljava/lang/String;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V

    return-object v0
.end method

.method public static a(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)Lio/appmetrica/analytics/impl/ig;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/ig;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->s()Z

    move-result v1

    invoke-direct {v0, p0, p1, p2, v1}, Lio/appmetrica/analytics/impl/ig;-><init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;Z)V

    return-object v0
.end method

.method public static a(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Landroid/os/Handler;Lio/appmetrica/analytics/impl/Nl;)Lio/appmetrica/analytics/impl/ii;
    .locals 7

    new-instance v6, Lio/appmetrica/analytics/impl/ii;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/ii;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Landroid/os/Handler;Lio/appmetrica/analytics/impl/Nl;)V

    return-object v6
.end method

.method public static a(Lio/appmetrica/analytics/impl/Af;Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;)Lio/appmetrica/analytics/impl/vi;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/vi;

    new-instance v1, Lio/appmetrica/analytics/impl/p0;

    invoke-direct {v1, p1, p2}, Lio/appmetrica/analytics/impl/p0;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;)V

    new-instance p2, Lio/appmetrica/analytics/impl/Rn;

    new-instance v2, Lio/appmetrica/analytics/impl/mb;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/mb;-><init>()V

    invoke-direct {p2, v2}, Lio/appmetrica/analytics/impl/Rn;-><init>(Lio/appmetrica/analytics/impl/mb;)V

    new-instance v2, Lio/appmetrica/analytics/impl/G4;

    invoke-direct {v2, p0}, Lio/appmetrica/analytics/impl/G4;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance p0, Lio/appmetrica/analytics/impl/Xj;

    invoke-direct {p0, p1, v1}, Lio/appmetrica/analytics/impl/Xj;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/p0;)V

    invoke-direct {v0, v1, p2, v2, p0}, Lio/appmetrica/analytics/impl/vi;-><init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Rn;Lio/appmetrica/analytics/impl/G4;Lio/appmetrica/analytics/impl/Xj;)V

    return-object v0
.end method
