.class public final Lio/appmetrica/analytics/impl/Tb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Qb;
.implements Lio/appmetrica/analytics/coreapi/internal/control/ToggleObserver;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

.field public c:Lio/appmetrica/analytics/impl/Jn;

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->a:Ljava/util/ArrayList;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->w()Lio/appmetrica/analytics/impl/jk;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/jk;->b()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/Tb;Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;Z)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p2, :cond_1

    iget-boolean p0, p0, Lio/appmetrica/analytics/impl/Tb;->d:Z

    if-eqz p0, :cond_0

    invoke-interface {p1}, Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;->startLocationTracking()V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;->stopLocationTracking()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/Tb;Z)V
    .locals 1

    .prologue
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/Tb;->d:Z

    if-eq v0, p1, :cond_1

    iput-boolean p1, p0, Lio/appmetrica/analytics/impl/Tb;->d:Z

    if-eqz p1, :cond_0

    sget-object p1, Lio/appmetrica/analytics/impl/Rb;->a:Lio/appmetrica/analytics/impl/Rb;

    goto :goto_0

    :cond_0
    sget-object p1, Lio/appmetrica/analytics/impl/Sb;->a:Lio/appmetrica/analytics/impl/Sb;

    :goto_0
    iget-object p0, p0, Lio/appmetrica/analytics/impl/Tb;->a:Ljava/util/ArrayList;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;

    invoke-interface {p1, v0}, Ll7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/coreapi/internal/control/Toggle;)V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Jn;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Jn;-><init>(Lio/appmetrica/analytics/coreapi/internal/control/Toggle;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->c:Lio/appmetrica/analytics/impl/Jn;

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Jn;->c:Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;

    const/4 v0, 0x1

    invoke-virtual {p1, p0, v0}, Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;->registerObserver(Lio/appmetrica/analytics/coreapi/internal/control/ToggleObserver;Z)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;Z)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/sp;

    invoke-direct {v1, p0, p1, p2}, Lio/appmetrica/analytics/impl/sp;-><init>(Lio/appmetrica/analytics/impl/Tb;Lio/appmetrica/analytics/locationapi/internal/LocationControllerObserver;Z)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Ljava/lang/Object;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->c:Lio/appmetrica/analytics/impl/Jn;

    if-nez v0, :cond_0

    const-string v0, "\uf9a8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/Jn;->b:Lio/appmetrica/analytics/impl/Co;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Co;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public final a(Z)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->c:Lio/appmetrica/analytics/impl/Jn;

    if-nez v0, :cond_0

    const-string v0, "\uf9a8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/Jn;->a:Lio/appmetrica/analytics/impl/F3;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/F3;->a(Z)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->c:Lio/appmetrica/analytics/impl/Jn;

    if-nez v0, :cond_0

    const-string v0, "\uf9a8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/Jn;->b:Lio/appmetrica/analytics/impl/Co;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Co;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public final onStateChanged(Z)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Tb;->b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/rp;

    invoke-direct {v1, p0, p1}, Lio/appmetrica/analytics/impl/rp;-><init>(Lio/appmetrica/analytics/impl/Tb;Z)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
