.class public final Lio/appmetrica/analytics/impl/gm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/jm;


# instance fields
.field public volatile a:Lio/appmetrica/analytics/impl/em;

.field public final b:Ljava/util/concurrent/CopyOnWriteArrayList;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/gm;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 4

    .prologue
    const-class v0, Lio/appmetrica/analytics/impl/im;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Om;->a(Ljava/lang/Class;)Lio/appmetrica/analytics/impl/Pm;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Qm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qm;->create(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    move-result-object p1

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->D()Lio/appmetrica/analytics/impl/zo;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zo;->a()Lio/appmetrica/analytics/impl/vo;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/em;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lio/appmetrica/analytics/impl/vo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "\ufbb6"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optStringOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/vo;->a()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->read()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v1, v2, v0, p1}, Lio/appmetrica/analytics/impl/em;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/impl/im;)V

    invoke-virtual {p0, v1}, Lio/appmetrica/analytics/impl/gm;->a(Lio/appmetrica/analytics/impl/em;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/em;)V
    .locals 2

    .prologue
    iput-object p1, p0, Lio/appmetrica/analytics/impl/gm;->a:Lio/appmetrica/analytics/impl/em;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/jm;

    invoke-interface {v1, p1}, Lio/appmetrica/analytics/impl/jm;->a(Lio/appmetrica/analytics/impl/em;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/jm;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->a:Lio/appmetrica/analytics/impl/em;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->a:Lio/appmetrica/analytics/impl/em;

    if-nez v0, :cond_0

    const-string v0, "\ufbb7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    invoke-interface {p1, v0}, Lio/appmetrica/analytics/impl/jm;->a(Lio/appmetrica/analytics/impl/em;)V

    :cond_1
    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/em;
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->a:Lio/appmetrica/analytics/impl/em;

    if-nez v0, :cond_0

    const-string v0, "\ufbb7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    return-object v0
.end method

.method public final b(Lio/appmetrica/analytics/impl/jm;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/gm;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method
