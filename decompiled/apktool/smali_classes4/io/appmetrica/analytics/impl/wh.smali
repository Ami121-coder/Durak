.class public abstract Lio/appmetrica/analytics/impl/wh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# static fields
.field public static final d:Lio/appmetrica/analytics/impl/vh;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/p0;

.field public final b:Lio/appmetrica/analytics/impl/Yk;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/vh;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vh;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/wh;->d:Lio/appmetrica/analytics/impl/vh;

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Yk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/wh;->b:Lio/appmetrica/analytics/impl/Yk;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .prologue
    :try_start_0
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/wh;->c:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/wh;->c:Z

    const/4 v1, 0x0

    :cond_1
    iget-object v2, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v3, v2, Lio/appmetrica/analytics/impl/p0;->d:Lio/appmetrica/analytics/internal/IAppMetricaService;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v3, :cond_4

    :try_start_3
    invoke-virtual {p0, v3}, Lio/appmetrica/analytics/impl/wh;->a(Lio/appmetrica/analytics/internal/IAppMetricaService;)V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/wh;->b:Lio/appmetrica/analytics/impl/Yk;

    if-eqz v2, :cond_2

    check-cast v2, Lio/appmetrica/analytics/impl/hi;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/hi;->a()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_2
    :goto_0
    iget-object v2, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/p0;->c()V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_3
    return-void

    :catch_0
    :cond_4
    :try_start_4
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/wh;->c()Z

    move-result v2

    add-int/2addr v1, v0

    if-eqz v2, :cond_5

    sget-object v2, Lio/appmetrica/analytics/impl/P1;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-nez v2, :cond_5

    const/4 v2, 0x3

    if-lt v1, v2, :cond_1

    goto :goto_2

    :catchall_1
    move-exception v0

    monitor-exit v2

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_1
    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/wh;->a(Ljava/lang/Throwable;)V

    :cond_5
    :goto_2
    return-void
.end method

.method public abstract a(Lio/appmetrica/analytics/internal/IAppMetricaService;)V
.end method

.method public a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final a(Z)V
    .locals 0

    iput-boolean p1, p0, Lio/appmetrica/analytics/impl/wh;->c:Z

    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/p0;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    return-object v0
.end method

.method public c()Z
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/p0;->d:Lio/appmetrica/analytics/internal/IAppMetricaService;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/p0;->e:Ljava/util/concurrent/CountDownLatch;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/p0;->h:Lio/appmetrica/analytics/impl/H1;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/p0;->a:Landroid/content/Context;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/H1;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v1

    :try_start_1
    iget-object v3, v0, Lio/appmetrica/analytics/impl/p0;->g:Lio/appmetrica/analytics/impl/G1;

    iget-object v4, v0, Lio/appmetrica/analytics/impl/p0;->a:Landroid/content/Context;

    invoke-virtual {v3, v4}, Lio/appmetrica/analytics/impl/G1;->b(Landroid/content/Context;)V

    iget-object v3, v0, Lio/appmetrica/analytics/impl/p0;->a:Landroid/content/Context;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/p0;->j:Lio/appmetrica/analytics/impl/o0;

    invoke-virtual {v3, v1, v0, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/wh;->a:Lio/appmetrica/analytics/impl/p0;

    const-wide/16 v3, 0x1388

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/p0;->a(Ljava/lang/Long;)V

    return v2

    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/wh;->a()V

    sget-object v0, Lz6/q;->a:Lz6/q;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/wh;->c:Z

    return v0
.end method
