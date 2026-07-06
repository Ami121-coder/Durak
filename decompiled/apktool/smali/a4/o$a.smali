.class La4/o$a;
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

    iput-object p1, p0, La4/o$a;->c:La4/o;

    iput-object p2, p0, La4/o$a;->b:Landroidx/work/impl/utils/futures/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, La4/o$a;->b:Landroidx/work/impl/utils/futures/a;

    iget-object v1, p0, La4/o$a;->c:La4/o;

    iget-object v1, v1, La4/o;->e:Landroidx/work/ListenableWorker;

    invoke-virtual {v1}, Landroidx/work/ListenableWorker;->getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/work/impl/utils/futures/a;->q(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    return-void
.end method
