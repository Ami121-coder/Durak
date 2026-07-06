.class La4/p$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La4/p;->a(Landroid/content/Context;Ljava/util/UUID;Landroidx/work/e;)Lcom/google/common/util/concurrent/ListenableFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/impl/utils/futures/a;

.field final synthetic c:Ljava/util/UUID;

.field final synthetic d:Landroidx/work/e;

.field final synthetic e:Landroid/content/Context;

.field final synthetic f:La4/p;


# direct methods
.method constructor <init>(La4/p;Landroidx/work/impl/utils/futures/a;Ljava/util/UUID;Landroidx/work/e;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, La4/p$a;->f:La4/p;

    iput-object p2, p0, La4/p$a;->b:Landroidx/work/impl/utils/futures/a;

    iput-object p3, p0, La4/p$a;->c:Ljava/util/UUID;

    iput-object p4, p0, La4/p$a;->d:Landroidx/work/e;

    iput-object p5, p0, La4/p$a;->e:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    :try_start_0
    iget-object v0, p0, La4/p$a;->b:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {v0}, Landroidx/work/impl/utils/futures/AbstractFuture;->isCancelled()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, La4/p$a;->c:Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, La4/p$a;->f:La4/p;

    iget-object v1, v1, La4/p;->c:Lz3/q;

    invoke-interface {v1, v0}, Lz3/q;->f(Ljava/lang/String;)Landroidx/work/WorkInfo$State;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/work/WorkInfo$State;->a()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, La4/p$a;->f:La4/p;

    iget-object v1, v1, La4/p;->b:Ly3/a;

    iget-object v2, p0, La4/p$a;->d:Landroidx/work/e;

    invoke-interface {v1, v0, v2}, Ly3/a;->b(Ljava/lang/String;Landroidx/work/e;)V

    iget-object v1, p0, La4/p$a;->e:Landroid/content/Context;

    iget-object v2, p0, La4/p$a;->d:Landroidx/work/e;

    invoke-static {v1, v0, v2}, Landroidx/work/impl/foreground/a;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/e;)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, La4/p$a;->e:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    const-string v0, "Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget-object v0, p0, La4/p$a;->b:Landroidx/work/impl/utils/futures/a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/work/impl/utils/futures/a;->o(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    iget-object v1, p0, La4/p$a;->b:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {v1, v0}, Landroidx/work/impl/utils/futures/a;->p(Ljava/lang/Throwable;)Z

    :goto_2
    return-void
.end method
