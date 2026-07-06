.class public final Lio/appmetrica/analytics/impl/mk;
.super Lio/appmetrica/analytics/impl/Kc;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/vo;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->D()Lio/appmetrica/analytics/impl/zo;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zo;->b()Lio/appmetrica/analytics/impl/vo;

    move-result-object v0

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/mk;-><init>(Lio/appmetrica/analytics/impl/vo;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/vo;)V
    .locals 0

    invoke-direct {p0}, Lio/appmetrica/analytics/impl/Kc;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/mk;->a:Lio/appmetrica/analytics/impl/vo;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/mk;->a:Lio/appmetrica/analytics/impl/vo;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/vo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "\ufc87"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/xo;->a(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b()I
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/mk;->a:Lio/appmetrica/analytics/impl/vo;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/vo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "\ufc87"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, -0x1

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final c()Landroid/util/SparseArray;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "Lio/appmetrica/analytics/impl/Jc;",
            ">;"
        }
    .end annotation

    new-instance v0, Landroid/util/SparseArray;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    new-instance v1, Lio/appmetrica/analytics/impl/nk;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/mk;->a:Lio/appmetrica/analytics/impl/vo;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/nk;-><init>(Lio/appmetrica/analytics/impl/vo;)V

    const/16 v2, 0x70

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/ok;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/ok;-><init>()V

    const/16 v2, 0x73

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/rk;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/rk;-><init>()V

    const/16 v2, 0x74

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-object v0
.end method
