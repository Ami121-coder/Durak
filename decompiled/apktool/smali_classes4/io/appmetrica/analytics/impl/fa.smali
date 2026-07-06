.class public final Lio/appmetrica/analytics/impl/fa;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Lio/appmetrica/analytics/impl/fa;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/sd;

.field public final b:Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentsInitializer;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/fa;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/fa;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/fa;->d:Lio/appmetrica/analytics/impl/fa;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/sd;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/sd;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fa;->a:Lio/appmetrica/analytics/impl/sd;

    invoke-static {}, Lio/appmetrica/analytics/impl/ak;->a()Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentsInitializer;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fa;->b:Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentsInitializer;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/fa;->c:Z

    return-void
.end method

.method public static a()Lio/appmetrica/analytics/impl/cd;
    .locals 7

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/cd;

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/oa;->d:Lio/appmetrica/analytics/impl/jk;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/jk;->b:Lio/appmetrica/analytics/impl/A9;

    if-nez v2, :cond_1

    monitor-enter v1

    :try_start_0
    iget-object v2, v1, Lio/appmetrica/analytics/impl/jk;->b:Lio/appmetrica/analytics/impl/A9;

    if-nez v2, :cond_0

    iget-object v2, v1, Lio/appmetrica/analytics/impl/jk;->a:Lio/appmetrica/analytics/impl/ik;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/A9;

    const-string v3, "\ufb7e"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/impl/A9;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/db;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v4

    new-instance v5, Landroid/os/Handler;

    invoke-virtual {v3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-direct {v2, v3, v4, v5}, Lio/appmetrica/analytics/impl/A9;-><init>(Lio/appmetrica/analytics/impl/db;Landroid/os/Looper;Landroid/os/Handler;)V

    iput-object v2, v1, Lio/appmetrica/analytics/impl/jk;->b:Lio/appmetrica/analytics/impl/A9;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    :goto_2
    iget-object v1, v1, Lio/appmetrica/analytics/impl/jk;->b:Lio/appmetrica/analytics/impl/A9;

    sget-object v2, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/oa;->y()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v2

    new-instance v3, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v3}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;-><init>()V

    const-string v4, "\ufb7f"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v1, v2, v4, v3}, Lio/appmetrica/analytics/impl/cd;-><init>(Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;Lio/appmetrica/analytics/impl/yd;Ljava/lang/String;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V

    return-object v0
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 5

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/oa;->a(Landroid/content/Context;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/fa;->b:Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentsInitializer;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentsInitializer;->onCreate(Landroid/content/Context;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/fa;->a:Lio/appmetrica/analytics/impl/sd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/oa;->s:Lio/appmetrica/analytics/impl/Sc;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Sc;->a()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, La7/r;->u(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-class v3, Lio/appmetrica/analytics/modulesapi/internal/service/ModuleServiceEntryPoint;

    invoke-static {v2, v3}, Lio/appmetrica/analytics/coreutils/internal/reflection/ReflectionUtils;->loadAndInstantiateClassWithDefaultConstructor(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    new-instance v3, Lio/appmetrica/analytics/impl/bd;

    const/4 v4, 0x0

    invoke-direct {v3, v2, v4}, Lio/appmetrica/analytics/impl/bd;-><init>(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_0
    check-cast v3, Lio/appmetrica/analytics/modulesapi/internal/service/ModuleServiceEntryPoint;

    sget-object v4, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v4}, Lio/appmetrica/analytics/impl/oa;->p()Lio/appmetrica/analytics/impl/wk;

    move-result-object v4

    invoke-virtual {v4, v3}, Lio/appmetrica/analytics/impl/wk;->a(Lio/appmetrica/analytics/modulesapi/internal/service/ModuleServiceEntryPoint;)V

    new-instance v3, Lio/appmetrica/analytics/impl/bd;

    const/4 v4, 0x1

    invoke-direct {v3, v2, v4}, Lio/appmetrica/analytics/impl/bd;-><init>(Ljava/lang/String;Z)V

    :goto_1
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v0, Lio/appmetrica/analytics/impl/mk;

    sget-object v2, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/oa;->D()Lio/appmetrica/analytics/impl/zo;

    move-result-object v2

    iget-object v2, v2, Lio/appmetrica/analytics/impl/zo;->d:Lio/appmetrica/analytics/impl/vo;

    invoke-direct {v0, v2}, Lio/appmetrica/analytics/impl/mk;-><init>(Lio/appmetrica/analytics/impl/vo;)V

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Kc;->a(Landroid/content/Context;)V

    sget-object p1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/oa;->D()Lio/appmetrica/analytics/impl/zo;

    move-result-object p1

    iget-object p1, p1, Lio/appmetrica/analytics/impl/zo;->c:Lio/appmetrica/analytics/impl/vo;

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, Lio/appmetrica/analytics/impl/vo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    sget-object p1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/oa;->q()Lio/appmetrica/analytics/impl/vd;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/vd;->a()Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-static {}, Lio/appmetrica/analytics/impl/fa;->a()Lio/appmetrica/analytics/impl/cd;

    move-result-object p1

    invoke-virtual {p1, v1}, Lio/appmetrica/analytics/impl/cd;->a(Ljava/util/ArrayList;)V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public final b(Landroid/content/Context;)V
    .locals 1

    .prologue
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/fa;->c:Z

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/fa;->c:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/fa;->a(Landroid/content/Context;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lio/appmetrica/analytics/impl/fa;->c:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_2
    return-void
.end method
