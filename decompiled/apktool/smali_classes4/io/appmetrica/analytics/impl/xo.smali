.class public final Lio/appmetrica/analytics/impl/xo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ao;

.field public final b:Lio/appmetrica/analytics/impl/Ao;

.field public final c:Lio/appmetrica/analytics/impl/yo;

.field public d:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Ao;Lio/appmetrica/analytics/impl/Ao;Lio/appmetrica/analytics/impl/yo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/xo;->a:Lio/appmetrica/analytics/impl/Ao;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/xo;->b:Lio/appmetrica/analytics/impl/Ao;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/xo;->c:Lio/appmetrica/analytics/impl/yo;

    return-void
.end method

.method public static a(Lio/appmetrica/analytics/impl/Ao;)Lorg/json/JSONObject;
    .locals 1

    .prologue
    :try_start_0
    invoke-interface {p0}, Lio/appmetrica/analytics/impl/Ao;->a()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :goto_0
    return-object v0
.end method


# virtual methods
.method public final declared-synchronized a()Lorg/json/JSONObject;
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xo;->d:Lorg/json/JSONObject;

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xo;->a:Lio/appmetrica/analytics/impl/Ao;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/xo;->a(Lio/appmetrica/analytics/impl/Ao;)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/xo;->b:Lio/appmetrica/analytics/impl/Ao;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/xo;->a(Lio/appmetrica/analytics/impl/Ao;)Lorg/json/JSONObject;

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/xo;->c:Lio/appmetrica/analytics/impl/yo;

    invoke-interface {v2, v0, v1}, Lio/appmetrica/analytics/impl/yo;->a(Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/xo;->d:Lorg/json/JSONObject;

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/xo;->a(Lorg/json/JSONObject;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xo;->d:Lorg/json/JSONObject;

    if-nez v0, :cond_1

    const-string v0, "\ufddb"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :cond_1
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized a(Lorg/json/JSONObject;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xo;->a:Lio/appmetrica/analytics/impl/Ao;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Ao;->a(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :try_start_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xo;->b:Lio/appmetrica/analytics/impl/Ao;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Ao;->a(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    monitor-exit p0

    return-void

    :catchall_2
    move-exception p1

    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw p1
.end method
