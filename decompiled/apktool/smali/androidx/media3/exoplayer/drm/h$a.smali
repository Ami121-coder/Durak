.class public Landroidx/media3/exoplayer/drm/h$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/h$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Landroidx/media3/exoplayer/source/r$b;

.field private final c:Ljava/util/concurrent/CopyOnWriteArrayList;


# direct methods
.method public constructor <init>()V
    .locals 3

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/drm/h$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private constructor <init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    iput p2, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iput-object p3, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/h$a;->p(Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/h$a;->s(Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/drm/h$a;->q(Landroidx/media3/exoplayer/drm/h;I)V

    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/h$a;->n(Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/drm/h$a;->r(Landroidx/media3/exoplayer/drm/h;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/h$a;->o(Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method private synthetic n(Landroidx/media3/exoplayer/drm/h;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/h;->G(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic o(Landroidx/media3/exoplayer/drm/h;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/h;->N(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic p(Landroidx/media3/exoplayer/drm/h;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/h;->Q(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic q(Landroidx/media3/exoplayer/drm/h;I)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/h;->K(ILandroidx/media3/exoplayer/source/r$b;)V

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2}, Landroidx/media3/exoplayer/drm/h;->J(ILandroidx/media3/exoplayer/source/r$b;I)V

    return-void
.end method

.method private synthetic r(Landroidx/media3/exoplayer/drm/h;Ljava/lang/Exception;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2}, Landroidx/media3/exoplayer/drm/h;->O(ILandroidx/media3/exoplayer/source/r$b;Ljava/lang/Exception;)V

    return-void
.end method

.method private synthetic s(Landroidx/media3/exoplayer/drm/h;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/drm/h$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/h;->W(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method


# virtual methods
.method public g(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/h;)V
    .locals 2

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Landroidx/media3/exoplayer/drm/h$a$a;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/drm/h$a$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/h;)V

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public h()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/k;

    invoke-direct {v3, p0, v2}, Li1/k;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public i()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/i;

    invoke-direct {v3, p0, v2}, Li1/i;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public j()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/j;

    invoke-direct {v3, p0, v2}, Li1/j;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public k(I)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/g;

    invoke-direct {v3, p0, v2, p1}, Li1/g;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;I)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public l(Ljava/lang/Exception;)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/f;

    invoke-direct {v3, p0, v2, p1}, Li1/f;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;Ljava/lang/Exception;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public m()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    iget-object v1, v1, Landroidx/media3/exoplayer/drm/h$a$a;->a:Landroid/os/Handler;

    new-instance v3, Li1/h;

    invoke-direct {v3, p0, v2}, Li1/h;-><init>(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/drm/h;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public t(Landroidx/media3/exoplayer/drm/h;)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/drm/h$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/drm/h$a$a;->b:Landroidx/media3/exoplayer/drm/h;

    if-ne v2, p1, :cond_0

    iget-object v2, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public u(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/drm/h$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/drm/h$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1, p1, p2}, Landroidx/media3/exoplayer/drm/h$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V

    return-object v0
.end method
