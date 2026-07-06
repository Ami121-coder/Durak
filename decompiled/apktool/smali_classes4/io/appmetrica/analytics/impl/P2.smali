.class public final Lio/appmetrica/analytics/impl/P2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/kk;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Landroid/content/Intent;

.field public final c:Landroid/content/Context;

.field public final d:Lio/appmetrica/analytics/impl/H5;

.field public final e:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lio/appmetrica/analytics/impl/P2;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/P2;->a:Ljava/util/ArrayList;

    const/4 p3, 0x0

    iput-object p3, p0, Lio/appmetrica/analytics/impl/P2;->b:Landroid/content/Intent;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/P2;->c:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/P2;->e:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance p1, Lio/appmetrica/analytics/impl/u2;

    new-instance p3, Lio/appmetrica/analytics/impl/O2;

    invoke-direct {p3, p0}, Lio/appmetrica/analytics/impl/O2;-><init>(Lio/appmetrica/analytics/impl/P2;)V

    invoke-direct {p1, p3, p2}, Lio/appmetrica/analytics/impl/u2;-><init>(Lio/appmetrica/analytics/impl/O2;Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;)V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/G5;->a(Lio/appmetrica/analytics/impl/u2;)Lio/appmetrica/analytics/impl/H5;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/P2;->d:Lio/appmetrica/analytics/impl/H5;

    return-void
.end method


# virtual methods
.method public final a()Landroid/content/Intent;
    .locals 6

    .prologue
    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "\uf8f5"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/P2;->d:Lio/appmetrica/analytics/impl/H5;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/P2;->c:Landroid/content/Context;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/P2;->e:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    monitor-enter v1

    const/4 v4, 0x0

    :try_start_0
    iget-object v5, v1, Lio/appmetrica/analytics/impl/H5;->a:Landroid/content/BroadcastReceiver;

    invoke-interface {v3}, Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;->getHandler()Landroid/os/Handler;

    move-result-object v3

    invoke-virtual {v2, v5, v0, v4, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    move-result-object v4

    const/4 v0, 0x1

    iput-boolean v0, v1, Lio/appmetrica/analytics/impl/H5;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    monitor-exit v1

    return-object v4
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;)Landroid/content/Intent;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/coreapi/internal/backport/Consumer<",
            "Landroid/content/Intent;",
            ">;)",
            "Landroid/content/Intent;"
        }
    .end annotation

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/P2;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/appmetrica/analytics/impl/P2;->b:Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b()V
    .locals 3

    .prologue
    const/4 v0, 0x0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/P2;->b:Landroid/content/Intent;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/P2;->d:Lio/appmetrica/analytics/impl/H5;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/P2;->c:Landroid/content/Context;

    monitor-enter v0

    :try_start_0
    iget-boolean v2, v0, Lio/appmetrica/analytics/impl/H5;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v2, :cond_0

    :try_start_1
    iget-object v2, v0, Lio/appmetrica/analytics/impl/H5;->a:Landroid/content/BroadcastReceiver;

    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/H5;->b:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_0
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final declared-synchronized onCreate()V
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/P2;->a()Landroid/content/Intent;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/P2;->b:Landroid/content/Intent;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/P2;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;

    invoke-interface {v2, v0}, Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;->consume(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized onDestroy()V
    .locals 3

    .prologue
    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lio/appmetrica/analytics/impl/P2;->b:Landroid/content/Intent;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/P2;->b()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/P2;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;

    invoke-interface {v2, v0}, Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;->consume(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
