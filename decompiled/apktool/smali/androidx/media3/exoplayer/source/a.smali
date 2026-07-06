.class public abstract Landroidx/media3/exoplayer/source/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/r;


# instance fields
.field private final a:Ljava/util/ArrayList;

.field private final b:Ljava/util/HashSet;

.field private final c:Landroidx/media3/exoplayer/source/s$a;

.field private final d:Landroidx/media3/exoplayer/drm/h$a;

.field private e:Landroid/os/Looper;

.field private f:Lv0/b0;

.field private g:Le1/s3;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    new-instance v0, Landroidx/media3/exoplayer/source/s$a;

    invoke-direct {v0}, Landroidx/media3/exoplayer/source/s$a;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/s$a;

    new-instance v0, Landroidx/media3/exoplayer/drm/h$a;

    invoke-direct {v0}, Landroidx/media3/exoplayer/drm/h$a;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/h$a;

    return-void
.end method


# virtual methods
.method protected abstract A()V
.end method

.method public final a(Landroidx/media3/exoplayer/source/r$c;Lb1/n;Le1/s3;)V
    .locals 2

    .prologue
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    if-eqz v1, :cond_1

    if-ne v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    invoke-static {v1}, Ly0/a;->a(Z)V

    iput-object p3, p0, Landroidx/media3/exoplayer/source/a;->g:Le1/s3;

    iget-object p3, p0, Landroidx/media3/exoplayer/source/a;->f:Lv0/b0;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    if-nez v1, :cond_2

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    iget-object p3, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/source/a;->y(Lb1/n;)V

    goto :goto_2

    :cond_2
    if-eqz p3, :cond_3

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->i(Landroidx/media3/exoplayer/source/r$c;)V

    invoke-interface {p1, p0, p3}, Landroidx/media3/exoplayer/source/r$c;->a(Landroidx/media3/exoplayer/source/r;Lv0/b0;)V

    :cond_3
    :goto_2
    return-void
.end method

.method public final b(Landroid/os/Handler;Landroidx/media3/exoplayer/source/s;)V
    .locals 1

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/s$a;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/s$a;->g(Landroid/os/Handler;Landroidx/media3/exoplayer/source/s;)V

    return-void
.end method

.method public final c(Landroidx/media3/exoplayer/source/s;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/s$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/s$a;->B(Landroidx/media3/exoplayer/source/s;)V

    return-void
.end method

.method public final f(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/h;)V
    .locals 1

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/h$a;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/drm/h$a;->g(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method public final g(Landroidx/media3/exoplayer/drm/h;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/h$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/drm/h$a;->t(Landroidx/media3/exoplayer/drm/h;)V

    return-void
.end method

.method public final i(Landroidx/media3/exoplayer/source/r$c;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->v()V

    :cond_0
    return-void
.end method

.method public final j(Landroidx/media3/exoplayer/source/r$c;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->e:Landroid/os/Looper;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->f:Lv0/b0;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->g:Le1/s3;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->A()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->k(Landroidx/media3/exoplayer/source/r$c;)V

    :goto_0
    return-void
.end method

.method public final k(Landroidx/media3/exoplayer/source/r$c;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    if-nez v0, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->u()V

    :cond_0
    return-void
.end method

.method public synthetic n()Z
    .locals 1

    invoke-static {p0}, Ln1/k;->b(Landroidx/media3/exoplayer/source/r;)Z

    move-result v0

    return v0
.end method

.method public synthetic o()Lv0/b0;
    .locals 1

    invoke-static {p0}, Ln1/k;->a(Landroidx/media3/exoplayer/source/r;)Lv0/b0;

    move-result-object v0

    return-object v0
.end method

.method public synthetic p(Lv0/r;)V
    .locals 0

    invoke-static {p0, p1}, Ln1/k;->c(Landroidx/media3/exoplayer/source/r;Lv0/r;)V

    return-void
.end method

.method protected final q(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/h$a;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/drm/h$a;->u(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;

    move-result-object p1

    return-object p1
.end method

.method protected final r(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->d:Landroidx/media3/exoplayer/drm/h$a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/drm/h$a;->u(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;

    move-result-object p1

    return-object p1
.end method

.method protected final s(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/s$a;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/s$a;->E(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;

    move-result-object p1

    return-object p1
.end method

.method protected final t(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->c:Landroidx/media3/exoplayer/source/s$a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/source/s$a;->E(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;

    move-result-object p1

    return-object p1
.end method

.method protected u()V
    .locals 0

    return-void
.end method

.method protected v()V
    .locals 0

    return-void
.end method

.method protected final w()Le1/s3;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->g:Le1/s3;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le1/s3;

    return-object v0
.end method

.method protected final x()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->b:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method protected abstract y(Lb1/n;)V
.end method

.method protected final z(Lv0/b0;)V
    .locals 2

    .prologue
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a;->f:Lv0/b0;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/r$c;

    invoke-interface {v1, p0, p1}, Landroidx/media3/exoplayer/source/r$c;->a(Landroidx/media3/exoplayer/source/r;Lv0/b0;)V

    goto :goto_0

    :cond_0
    return-void
.end method
