.class Ls3/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls3/k;->k()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/google/common/util/concurrent/ListenableFuture;

.field final synthetic c:Landroidx/work/impl/utils/futures/a;

.field final synthetic d:Ls3/k;


# direct methods
.method constructor <init>(Ls3/k;Lcom/google/common/util/concurrent/ListenableFuture;Landroidx/work/impl/utils/futures/a;)V
    .locals 0

    iput-object p1, p0, Ls3/k$a;->d:Ls3/k;

    iput-object p2, p0, Ls3/k$a;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    iput-object p3, p0, Ls3/k$a;->c:Landroidx/work/impl/utils/futures/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .prologue
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Ls3/k$a;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    invoke-static {}, Landroidx/work/k;->c()Landroidx/work/k;

    move-result-object v1

    sget-object v2, Ls3/k;->u:Ljava/lang/String;

    const-string v3, "Starting work for %s"

    iget-object v4, p0, Ls3/k$a;->d:Ls3/k;

    iget-object v4, v4, Ls3/k;->f:Lz3/p;

    iget-object v4, v4, Lz3/p;->c:Ljava/lang/String;

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v4, v5, v0

    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v0, v0, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v3, v0}, Landroidx/work/k;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Ls3/k$a;->d:Ls3/k;

    iget-object v1, v0, Ls3/k;->g:Landroidx/work/ListenableWorker;

    invoke-virtual {v1}, Landroidx/work/ListenableWorker;->startWork()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v1

    iput-object v1, v0, Ls3/k;->s:Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v0, p0, Ls3/k$a;->c:Landroidx/work/impl/utils/futures/a;

    iget-object v1, p0, Ls3/k$a;->d:Ls3/k;

    iget-object v1, v1, Ls3/k;->s:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-virtual {v0, v1}, Landroidx/work/impl/utils/futures/a;->q(Lcom/google/common/util/concurrent/ListenableFuture;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Ls3/k$a;->c:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {v1, v0}, Landroidx/work/impl/utils/futures/a;->p(Ljava/lang/Throwable;)Z

    :goto_0
    return-void
.end method
