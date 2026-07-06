.class public final Lio/appmetrica/analytics/impl/Ve;
.super Lio/appmetrica/analytics/impl/yd;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ao;


# static fields
.field public static final d:J = 0x0L

.field public static final e:I = -0x1

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Lio/appmetrica/analytics/impl/Xe;

.field public static final i:Lio/appmetrica/analytics/impl/Xe;

.field public static final j:Lio/appmetrica/analytics/impl/Xe;

.field public static final k:Lio/appmetrica/analytics/impl/Xe;

.field public static final l:Lio/appmetrica/analytics/impl/Xe;

.field public static final m:Lio/appmetrica/analytics/impl/Xe;

.field public static final n:Lio/appmetrica/analytics/impl/Xe;

.field public static final o:Lio/appmetrica/analytics/impl/Xe;

.field public static final p:Lio/appmetrica/analytics/impl/Xe;

.field public static final q:Lio/appmetrica/analytics/impl/Xe;

.field public static final r:Ljava/lang/String;

.field public static final s:Lio/appmetrica/analytics/impl/Xe;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "\uf9f5"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->r:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->f:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->g:Ljava/lang/String;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->h:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->i:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->j:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->k:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9fa"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->l:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9fb"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->m:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9fc"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->n:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9fd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->o:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9fe"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->p:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9ff"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->q:Lio/appmetrica/analytics/impl/Xe;

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\ufa00"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/Ve;->s:Lio/appmetrica/analytics/impl/Xe;

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Ia;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/yd;-><init>(Lio/appmetrica/analytics/impl/Ia;)V

    return-void
.end method


# virtual methods
.method public final a(I)Lio/appmetrica/analytics/impl/Ve;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->l:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;I)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final a(J)Lio/appmetrica/analytics/impl/Ve;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->h:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1, p2}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;J)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/i0;)Lio/appmetrica/analytics/impl/Ve;
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->j:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/i0;->a:Ljava/lang/String;

    invoke-virtual {p0, v0, v1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->k:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/i0;->b:J

    invoke-virtual {p0, v0, v1, v2}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;J)Lio/appmetrica/analytics/impl/We;

    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ve;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lio/appmetrica/analytics/impl/Ve;"
        }
    .end annotation

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->n:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->a(Ljava/lang/String;Ljava/util/List;)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final a()Ljava/lang/String;
    .locals 3

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->o:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const/4 v1, 0x0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v2, v0, v1}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final a(Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->o:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    return-void
.end method

.method public final a(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :catchall_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    :try_start_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_0
    sget-object p1, Lio/appmetrica/analytics/impl/Ve;->q:Lio/appmetrica/analytics/impl/Xe;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    return-void
.end method

.method public final a(Z)Z
    .locals 2

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->s:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v1, v0, p1}, Lio/appmetrica/analytics/impl/Ia;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    return p1
.end method

.method public final b(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :catchall_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    :try_start_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_0
    sget-object p1, Lio/appmetrica/analytics/impl/Ve;->p:Lio/appmetrica/analytics/impl/Xe;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    return-void
.end method

.method public final b(Z)V
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->s:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Z)Lio/appmetrica/analytics/impl/We;

    return-void
.end method

.method public final c()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v0}, Lio/appmetrica/analytics/impl/Ia;->a()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final d()Lio/appmetrica/analytics/impl/i0;
    .locals 6

    .prologue
    monitor-enter p0

    :try_start_0
    new-instance v0, Lio/appmetrica/analytics/impl/i0;

    sget-object v1, Lio/appmetrica/analytics/impl/Ve;->j:Lio/appmetrica/analytics/impl/Xe;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const-string v2, "\ufa01"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v3, v1, v2}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lio/appmetrica/analytics/impl/Ve;->k:Lio/appmetrica/analytics/impl/Xe;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    const-wide/16 v4, 0x0

    invoke-interface {v3, v2, v4, v5}, Lio/appmetrica/analytics/impl/Ia;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    invoke-direct {v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/i0;-><init>(Ljava/lang/String;J)V

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ve;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f5"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->m:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const-string v1, ""

    iget-object v2, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v2, v0, v1}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final f(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    return-object p1
.end method

.method public final f()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    :try_start_0
    sget-object v1, Lio/appmetrica/analytics/impl/Ve;->q:Lio/appmetrica/analytics/impl/Xe;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    const/4 v3, 0x0

    invoke-interface {v2, v1, v3}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    return-object v0
.end method

.method public final g()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->n:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    :goto_0
    iget-object v3, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v3, v0, v2}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1

    :try_start_0
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v0

    new-array v1, v0, [Ljava/lang/String;

    const/4 v0, 0x0

    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-ge v0, v4, :cond_1

    invoke-virtual {v3, v0}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catchall_0
    :cond_1
    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    :goto_2
    return-object v2
.end method

.method public final h()I
    .locals 3

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->l:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const/4 v1, -0x1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v2, v0, v1}, Lio/appmetrica/analytics/impl/Ia;->getInt(Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public final h(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Xe;

    const-string v1, "\uf9f5"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lio/appmetrica/analytics/impl/Xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const-string v0, ""

    iget-object v1, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v1, p1, v0}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final i()J
    .locals 4

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->h:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    const-wide/16 v1, 0x0

    iget-object v3, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    invoke-interface {v3, v0, v1, v2}, Lio/appmetrica/analytics/impl/Ia;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ve;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->m:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final j(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ve;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->i:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/We;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/We;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/Ve;

    return-object p1
.end method

.method public final j()Ljava/lang/String;
    .locals 3

    sget-object v0, Lio/appmetrica/analytics/impl/Ve;->i:Lio/appmetrica/analytics/impl/Xe;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    const/4 v2, 0x0

    invoke-interface {v1, v0, v2}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final k()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    :try_start_0
    sget-object v1, Lio/appmetrica/analytics/impl/Ve;->p:Lio/appmetrica/analytics/impl/Xe;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Xe;->b:Ljava/lang/String;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/We;->a:Lio/appmetrica/analytics/impl/Ia;

    const/4 v3, 0x0

    invoke-interface {v2, v1, v3}, Lio/appmetrica/analytics/impl/Ia;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    return-object v0
.end method
