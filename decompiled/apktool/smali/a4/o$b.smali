.class La4/o$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La4/o;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/impl/utils/futures/a;

.field final synthetic c:La4/o;


# direct methods
.method constructor <init>(La4/o;Landroidx/work/impl/utils/futures/a;)V
    .locals 0

    iput-object p1, p0, La4/o$b;->c:La4/o;

    iput-object p2, p0, La4/o$b;->b:Landroidx/work/impl/utils/futures/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    iget-object v2, p0, La4/o$b;->b:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {v2}, Landroidx/work/impl/utils/futures/AbstractFuture;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/work/e;

    if-eqz v2, :cond_0

    invoke-static {}, Landroidx/work/k;->c()Landroidx/work/k;

    move-result-object v3

    sget-object v4, La4/o;->h:Ljava/lang/String;

    const-string v5, "Updating notification for %s"

    iget-object v6, p0, La4/o$b;->c:La4/o;

    iget-object v6, v6, La4/o;->d:Lz3/p;

    iget-object v6, v6, Lz3/p;->c:Ljava/lang/String;

    new-array v7, v1, [Ljava/lang/Object;

    aput-object v6, v7, v0

    invoke-static {v5, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-array v0, v0, [Ljava/lang/Throwable;

    invoke-virtual {v3, v4, v5, v0}, Landroidx/work/k;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, La4/o$b;->c:La4/o;

    iget-object v0, v0, La4/o;->e:Landroidx/work/ListenableWorker;

    invoke-virtual {v0, v1}, Landroidx/work/ListenableWorker;->setRunInForeground(Z)V

    iget-object v0, p0, La4/o$b;->c:La4/o;

    iget-object v1, v0, La4/o;->b:Landroidx/work/impl/utils/futures/a;

    iget-object v3, v0, La4/o;->f:Landroidx/work/f;

    iget-object v4, v0, La4/o;->c:Landroid/content/Context;

    iget-object v0, v0, La4/o;->e:Landroidx/work/ListenableWorker;

    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->getId()Ljava/util/UUID;

    move-result-object v0

    invoke-interface {v3, v4, v0, v2}, Landroidx/work/f;->a(Landroid/content/Context;Ljava/util/UUID;Landroidx/work/e;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/work/impl/utils/futures/a;->q(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    const-string v2, "Worker was marked important (%s) but did not provide ForegroundInfo"

    iget-object v3, p0, La4/o$b;->c:La4/o;

    iget-object v3, v3, La4/o;->d:Lz3/p;

    iget-object v3, v3, Lz3/p;->c:Ljava/lang/String;

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v3, v1, v0

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    iget-object v1, p0, La4/o$b;->c:La4/o;

    iget-object v1, v1, La4/o;->b:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {v1, v0}, Landroidx/work/impl/utils/futures/a;->p(Ljava/lang/Throwable;)Z

    :goto_1
    return-void
.end method
