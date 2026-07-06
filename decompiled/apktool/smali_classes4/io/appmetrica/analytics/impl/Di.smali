.class public final Lio/appmetrica/analytics/impl/Di;
.super Lio/appmetrica/analytics/impl/wh;
.source "SourceFile"


# instance fields
.field public final e:Lio/appmetrica/analytics/impl/Af;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Yk;Lio/appmetrica/analytics/impl/Af;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/impl/wh;-><init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Yk;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Di;->e:Lio/appmetrica/analytics/impl/Af;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/internal/IAppMetricaService;)V
    .locals 3

    .prologue
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Di;->e:Lio/appmetrica/analytics/impl/Af;

    monitor-enter v1

    :try_start_0
    const-string v2, "\uf734"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-interface {p1, v0}, Lio/appmetrica/analytics/internal/IAppMetricaService;->resumeUserSession(Landroid/os/Bundle;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method
