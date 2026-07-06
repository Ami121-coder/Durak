.class public La4/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field static final h:Ljava/lang/String;


# instance fields
.field final b:Landroidx/work/impl/utils/futures/a;

.field final c:Landroid/content/Context;

.field final d:Lz3/p;

.field final e:Landroidx/work/ListenableWorker;

.field final f:Landroidx/work/f;

.field final g:Lb4/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkForegroundRunnable"

    invoke-static {v0}, Landroidx/work/k;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, La4/o;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lz3/p;Landroidx/work/ListenableWorker;Landroidx/work/f;Lb4/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroidx/work/impl/utils/futures/a;->s()Landroidx/work/impl/utils/futures/a;

    move-result-object v0

    iput-object v0, p0, La4/o;->b:Landroidx/work/impl/utils/futures/a;

    iput-object p1, p0, La4/o;->c:Landroid/content/Context;

    iput-object p2, p0, La4/o;->d:Lz3/p;

    iput-object p3, p0, La4/o;->e:Landroidx/work/ListenableWorker;

    iput-object p4, p0, La4/o;->f:Landroidx/work/f;

    iput-object p5, p0, La4/o;->g:Lb4/a;

    return-void
.end method


# virtual methods
.method public a()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1

    iget-object v0, p0, La4/o;->b:Landroidx/work/impl/utils/futures/a;

    return-object v0
.end method

.method public run()V
    .locals 3

    .prologue
    iget-object v0, p0, La4/o;->d:Lz3/p;

    iget-boolean v0, v0, Lz3/p;->q:Z

    if-eqz v0, :cond_1

    invoke-static {}, Landroidx/core/os/a;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Landroidx/work/impl/utils/futures/a;->s()Landroidx/work/impl/utils/futures/a;

    move-result-object v0

    iget-object v1, p0, La4/o;->g:Lb4/a;

    invoke-interface {v1}, Lb4/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v1

    new-instance v2, La4/o$a;

    invoke-direct {v2, p0, v0}, La4/o$a;-><init>(La4/o;Landroidx/work/impl/utils/futures/a;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    new-instance v1, La4/o$b;

    invoke-direct {v1, p0, v0}, La4/o$b;-><init>(La4/o;Landroidx/work/impl/utils/futures/a;)V

    iget-object v2, p0, La4/o;->g:Lb4/a;

    invoke-interface {v2}, Lb4/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroidx/work/impl/utils/futures/AbstractFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, La4/o;->b:Landroidx/work/impl/utils/futures/a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/work/impl/utils/futures/a;->o(Ljava/lang/Object;)Z

    return-void
.end method
