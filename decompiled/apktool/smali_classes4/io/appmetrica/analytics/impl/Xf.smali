.class public final Lio/appmetrica/analytics/impl/Xf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Vf;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/dg;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/dg;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Xf;->a:Lio/appmetrica/analytics/impl/dg;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xf;->a:Lio/appmetrica/analytics/impl/dg;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/dg;->b:Lio/appmetrica/analytics/impl/Aa;

    new-instance v2, Lio/appmetrica/analytics/impl/Wf;

    invoke-direct {v2, v0}, Lio/appmetrica/analytics/impl/Wf;-><init>(Lio/appmetrica/analytics/impl/dg;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    new-instance v3, Ljava/util/concurrent/FutureTask;

    new-instance v4, Lio/appmetrica/analytics/impl/za;

    invoke-direct {v4, v1}, Lio/appmetrica/analytics/impl/za;-><init>(Lio/appmetrica/analytics/impl/Aa;)V

    invoke-direct {v3, v4}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    sget-object v4, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/oa;->d:Lio/appmetrica/analytics/impl/jk;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/jk;->a:Lio/appmetrica/analytics/impl/ik;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "\ufa50"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lio/appmetrica/analytics/impl/zd;

    new-instance v5, Lio/appmetrica/analytics/coreapi/internal/executors/InterruptionSafeThread;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\ufa51"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Lio/appmetrica/analytics/impl/zd;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v4

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v5, v3, v4}, Lio/appmetrica/analytics/coreapi/internal/executors/InterruptionSafeThread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Thread;->start()V

    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0x5

    invoke-virtual {v3, v5, v6, v4}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/appmetrica/analytics/impl/mg;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Aa;->b:Landroid/database/Cursor;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    invoke-static {v0}, Lio/appmetrica/analytics/impl/dg;->a(Lio/appmetrica/analytics/impl/dg;)Lio/appmetrica/analytics/impl/Vf;

    move-result-object v1

    invoke-static {v0, v3, v1}, Lio/appmetrica/analytics/impl/dg;->a(Lio/appmetrica/analytics/impl/dg;Lio/appmetrica/analytics/impl/mg;Lio/appmetrica/analytics/impl/Vf;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_1
    invoke-virtual {v2, v0}, Lio/appmetrica/analytics/impl/Wf;->a(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v0, v1, Lio/appmetrica/analytics/impl/Aa;->b:Landroid/database/Cursor;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    :goto_0
    return-void

    :catchall_1
    move-exception v0

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Aa;->b:Landroid/database/Cursor;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    throw v0
.end method
