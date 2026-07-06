.class public final Lio/appmetrica/analytics/impl/aj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/l;


# instance fields
.field public a:Lio/appmetrica/analytics/impl/Ue;

.field public b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

.field public c:Z

.field public d:Z

.field public final e:Lio/appmetrica/analytics/impl/Zi;

.field public f:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/Zi;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Zi;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->e:Lio/appmetrica/analytics/impl/Zi;

    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->f:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->a:Lio/appmetrica/analytics/impl/Ue;

    if-nez v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/Ue;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/c4;->c(Landroid/content/Context;)Lio/appmetrica/analytics/impl/d4;

    move-result-object v1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/d4;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ia;

    move-result-object p1

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Ue;-><init>(Lio/appmetrica/analytics/impl/Ia;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->a:Lio/appmetrica/analytics/impl/Ue;

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/aj;->a:Lio/appmetrica/analytics/impl/Ue;

    invoke-static {p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    return-object p1
.end method

.method public final declared-synchronized a(Landroid/app/Activity;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->f:Ljava/lang/ref/WeakReference;

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->d:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->p()Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->t()Z

    move-result v0

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->c:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->d:Z

    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->c(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    monitor-exit p0

    return-void

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ue;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/aj;->a:Lio/appmetrica/analytics/impl/Ue;

    return-void
.end method

.method public final declared-synchronized b(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->d:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->p()Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->t()Z

    move-result v0

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->c:Z

    iput-boolean v1, p0, Lio/appmetrica/analytics/impl/aj;->d:Z

    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->f:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/aj;->c(Landroid/content/Context;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    if-nez v0, :cond_2

    const/16 v0, 0x1e

    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/AndroidUtils;->isApiAchieved(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/aj;->c:Z

    if-nez v0, :cond_2

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->c(Landroid/content/Context;)V

    iput-boolean v1, p0, Lio/appmetrica/analytics/impl/aj;->c:Z

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->v()V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->c(Landroid/content/Context;)V

    :cond_2
    :goto_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c(Landroid/content/Context;)V
    .locals 2

    .prologue
    if-eqz p1, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->e:Lio/appmetrica/analytics/impl/Zi;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Zi;->a(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/aj;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/aj;->b:Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/Ue;->a(Lio/appmetrica/analytics/coreapi/internal/model/ScreenInfo;)V

    :cond_0
    return-void
.end method
