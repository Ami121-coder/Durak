.class public final Lio/appmetrica/analytics/impl/Mk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lio/appmetrica/analytics/impl/Hk;

.field public final c:Lio/appmetrica/analytics/impl/Lk;

.field public final d:Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/R4;->a()Ljava/lang/String;

    const-string v0, "\uf87f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Mk;->a:Ljava/lang/String;

    new-instance v0, Lio/appmetrica/analytics/impl/Hk;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Hk;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Mk;->b:Lio/appmetrica/analytics/impl/Hk;

    new-instance v0, Lio/appmetrica/analytics/impl/Lk;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Lk;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Mk;->c:Lio/appmetrica/analytics/impl/Lk;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->B()Lio/appmetrica/analytics/impl/xk;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/impl/xk;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;)Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Mk;->d:Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 3

    .prologue
    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Mk;->d:Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Mk;->a:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;->get(Ljava/lang/String;)[B

    move-result-object v0

    if-eqz v0, :cond_1

    array-length v1, v0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Mk;->b:Lio/appmetrica/analytics/impl/Hk;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Mk;->c:Lio/appmetrica/analytics/impl/Lk;

    invoke-virtual {v2, v0}, Lio/appmetrica/analytics/impl/Lk;->a([B)Lio/appmetrica/analytics/impl/Jk;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/impl/Hk;->a(Lio/appmetrica/analytics/impl/Jk;)Ljava/util/Map;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    :cond_1
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Mk;->b:Lio/appmetrica/analytics/impl/Hk;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Mk;->c:Lio/appmetrica/analytics/impl/Lk;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/Jk;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/Jk;-><init>()V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Hk;->a(Lio/appmetrica/analytics/impl/Jk;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
