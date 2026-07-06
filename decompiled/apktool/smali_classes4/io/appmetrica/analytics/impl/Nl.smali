.class public final Lio/appmetrica/analytics/impl/Nl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ol;


# static fields
.field public static final k:Ljava/util/Map;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Lio/appmetrica/analytics/impl/vi;

.field public final c:Lio/appmetrica/analytics/impl/Vl;

.field public final d:Landroid/os/Handler;

.field public e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

.field public final f:Lio/appmetrica/analytics/impl/Ll;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/WeakHashMap;

.field public i:Ljava/util/HashMap;

.field public j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Kl;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Kl;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/Nl;->k:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Vl;

    invoke-direct {v0, p1, p3}, Lio/appmetrica/analytics/impl/Vl;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Ue;)V

    invoke-direct {p0, p2, v0, p4}, Lio/appmetrica/analytics/impl/Nl;-><init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Vl;Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Vl;Landroid/os/Handler;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v4, "\uf8c4"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "\uf8c5"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v0, "\uf8c6"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\uf8c7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\uf8c8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\uf8c9"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->a:Ljava/util/List;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/Nl;->j:Z

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Nl;->d:Landroid/os/Handler;

    new-instance p1, Lio/appmetrica/analytics/impl/Ll;

    invoke-direct {p1, p0}, Lio/appmetrica/analytics/impl/Ll;-><init>(Lio/appmetrica/analytics/impl/Nl;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->f:Lio/appmetrica/analytics/impl/Ll;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/AdvIdentifiersResult;
    .locals 5

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Vl;->j:Lio/appmetrica/analytics/impl/P;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v3, "\uf8ca"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/internal/IdentifiersResult;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v4, "\uf8cb"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/appmetrica/analytics/internal/IdentifiersResult;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v4, "\uf8cc"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    new-instance v4, Lio/appmetrica/analytics/AdvIdentifiersResult;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/P;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;

    move-result-object v1

    invoke-static {v3}, Lio/appmetrica/analytics/impl/P;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;

    move-result-object v2

    invoke-static {v0}, Lio/appmetrica/analytics/impl/P;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;

    move-result-object v0

    invoke-direct {v4, v1, v2, v0}, Lio/appmetrica/analytics/AdvIdentifiersResult;-><init>(Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;Lio/appmetrica/analytics/AdvIdentifiersResult$AdvId;)V

    return-object v4
.end method

.method public final a(Ljava/util/List;)Lio/appmetrica/analytics/StartupParamsCallback$Result;
    .locals 6

    .prologue
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    monitor-enter v1

    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-eqz v4, :cond_0

    iget-object v5, v1, Lio/appmetrica/analytics/impl/Vl;->c:Lio/appmetrica/analytics/impl/Sl;

    invoke-virtual {v5, v4}, Lio/appmetrica/analytics/impl/Sl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/StartupParamsItem;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->l:Lio/appmetrica/analytics/impl/y6;

    invoke-virtual {v2, p1, v0}, Lio/appmetrica/analytics/impl/y6;->a(Ljava/util/List;Ljava/util/HashMap;)V

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    invoke-virtual {v2, p1, v0}, Lio/appmetrica/analytics/impl/U9;->a(Ljava/util/List;Ljava/util/HashMap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    new-instance p1, Lio/appmetrica/analytics/StartupParamsCallback$Result;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/StartupParamsCallback$Result;-><init>(Ljava/util/Map;)V

    return-object p1

    :goto_1
    monitor-exit v1

    throw p1
.end method

.method public final a(Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/Nl;->b(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V

    return-void
.end method

.method public final a(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V
    .locals 6

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v2, p2}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v2, p2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v3, v2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/util/Collection;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p0, v2}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/util/List;)Lio/appmetrica/analytics/StartupParamsCallback$Result;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/appmetrica/analytics/StartupParamsCallback;->onReceive(Lio/appmetrica/analytics/StartupParamsCallback$Result;)V

    goto :goto_2

    :cond_0
    const-string v3, "\uf8cd"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    const-string v3, "\uf8cd"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    sget-object v3, Lio/appmetrica/analytics/impl/Il;->b:Lio/appmetrica/analytics/impl/Il;

    if-eq p1, v1, :cond_2

    const/4 v5, 0x2

    if-eq p1, v5, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, Lio/appmetrica/analytics/impl/Il;->d:Lio/appmetrica/analytics/impl/Il;

    goto :goto_0

    :cond_2
    sget-object v3, Lio/appmetrica/analytics/impl/Il;->c:Lio/appmetrica/analytics/impl/Il;

    goto :goto_0

    :cond_3
    move-object v3, v4

    :goto_0
    if-nez v3, :cond_6

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Vl;->a()Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    if-eqz p1, :cond_4

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Nl;->i:Ljava/util/HashMap;

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v4, v1, v0

    const-string v4, "\uf8ce"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4
    new-instance v4, Lio/appmetrica/analytics/StartupParamsCallback$Reason;

    const-string p1, "\uf8cf"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v4, p1}, Lio/appmetrica/analytics/StartupParamsCallback$Reason;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    sget-object v3, Lio/appmetrica/analytics/impl/Il;->b:Lio/appmetrica/analytics/impl/Il;

    :cond_6
    :goto_1
    if-nez v4, :cond_7

    sget-object p1, Lio/appmetrica/analytics/impl/Nl;->k:Ljava/util/Map;

    sget-object v1, Lio/appmetrica/analytics/StartupParamsCallback$Reason;->UNKNOWN:Lio/appmetrica/analytics/StartupParamsCallback$Reason;

    invoke-static {p1, v3, v1}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->getOrDefault(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, Lio/appmetrica/analytics/StartupParamsCallback$Reason;

    :cond_7
    invoke-virtual {p0, v2}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/util/List;)Lio/appmetrica/analytics/StartupParamsCallback$Result;

    move-result-object p1

    invoke-interface {p2, v4, p1}, Lio/appmetrica/analytics/StartupParamsCallback;->onRequestError(Lio/appmetrica/analytics/StartupParamsCallback$Reason;Lio/appmetrica/analytics/StartupParamsCallback$Result;)V

    :goto_2
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {p1, p2}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {p1}, Ljava/util/WeakHashMap;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/p0;->f:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iput-boolean v0, p1, Lio/appmetrica/analytics/impl/p0;->c:Z

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/p0;->c()V

    monitor-exit p2

    goto :goto_3

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_8
    :goto_3
    return-void
.end method

.method public final a(Lio/appmetrica/analytics/StartupParamsCallback;Ljava/util/List;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Ljava/util/WeakHashMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/p0;->f:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, v0, Lio/appmetrica/analytics/impl/p0;->c:Z

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p0;->b()V

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/StartupParamsCallback;Ljava/util/List;Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/StartupParamsCallback;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    invoke-static {p3, v2}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, p3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    iput-boolean v3, v1, Lio/appmetrica/analytics/impl/Vl;->g:Z

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Vl;->c()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {p0, p1, p2}, Lio/appmetrica/analytics/impl/Nl;->a(Lio/appmetrica/analytics/StartupParamsCallback;Ljava/util/List;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v1, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/util/List;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lio/appmetrica/analytics/impl/Ml;

    invoke-direct {v1, p0, p1}, Lio/appmetrica/analytics/impl/Ml;-><init>(Lio/appmetrica/analytics/impl/Nl;Lio/appmetrica/analytics/StartupParamsCallback;)V

    invoke-virtual {p0, p2, v1, p3, v3}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/util/List;Lio/appmetrica/analytics/impl/B6;Ljava/util/Map;Z)V

    goto :goto_1

    :cond_1
    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {p0, p2, p1}, Lio/appmetrica/analytics/impl/Nl;->a(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V

    :goto_1
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/lang/String;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final a(Ljava/util/List;Lio/appmetrica/analytics/impl/B6;Ljava/util/Map;Z)V
    .locals 8

    new-instance v0, Lio/appmetrica/analytics/impl/C6;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->d:Landroid/os/Handler;

    invoke-direct {v0, v1, p2}, Lio/appmetrica/analytics/impl/C6;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/B6;)V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/Ya;

    invoke-direct {v2, v0, p1, p3, p4}, Lio/appmetrica/analytics/impl/Ya;-><init>(Lio/appmetrica/analytics/impl/C6;Ljava/util/List;Ljava/util/Map;Z)V

    const-string p1, "\uf8d0"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    sget-object p1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    invoke-static {}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v7

    sget-object p1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance p1, Lio/appmetrica/analytics/impl/N3;

    const-string v3, ""

    const/4 v6, 0x0

    const-string v4, ""

    const/16 v5, 0x600

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iput-object v1, p1, Lio/appmetrica/analytics/impl/Q5;->m:Landroid/os/Bundle;

    iget-object p3, p2, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    invoke-static {p1, p3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    const/4 p4, 0x0

    const/4 v0, 0x1

    invoke-virtual {p2, p1, p3, v0, p4}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final a(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {p1}, Lio/appmetrica/analytics/impl/Em;->b(Ljava/util/Map;)Ljava/util/HashMap;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->i:Ljava/util/HashMap;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/util/HashMap;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    invoke-static {p1, v2}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v2, v1, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    const/4 p1, 0x1

    iput-boolean p1, v1, Lio/appmetrica/analytics/impl/Vl;->g:Z

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Vl;->c()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_2
    return-void
.end method

.method public final b()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    const-string v1, "\uf8c5"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, Lio/appmetrica/analytics/impl/hb;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v0

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->i:Ljava/util/HashMap;

    :goto_1
    return-object v0
.end method

.method public final b(Landroid/os/Bundle;)V
    .locals 19

    .prologue
    move-object/from16 v0, p1

    const-string v1, "\uf8d1"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v1

    const-string v2, "\uf8d2"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v2

    const-string v3, "\uf8d3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v3

    const-string v4, "\uf8d4"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v4

    const-string v5, "\uf8d5"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v5

    const-string v6, "\uf8d6"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v0, v6}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v6

    const-string v7, "\uf8d7"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v0, v7}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v7

    const-string v8, "\uf8d8"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v0, v8}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v8

    const-string v9, "\uf8d9"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v0, v9}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v9

    const-string v10, "\uf8da"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v0, v10}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v10

    const-string v11, "\uf8db"

    invoke-static {v11}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v0, v11}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;Ljava/lang/String;)Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v11

    const-string v12, "\uf8dc"

    invoke-static {v12}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0, v12}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v12

    const-string v14, "\uf8dd"

    invoke-static {v14}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0, v14}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v14

    move-wide/from16 v16, v14

    invoke-static/range {p1 .. p1}, Lio/appmetrica/analytics/impl/T3;->a(Landroid/os/Bundle;)Lio/appmetrica/analytics/impl/W9;

    move-result-object v14

    const-string v15, "\uf8de"

    invoke-static {v15}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v0, v15}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    move-object/from16 v15, p0

    move-object/from16 v18, v6

    iget-object v6, v15, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    monitor-enter v6

    :try_start_0
    iget-object v15, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    move-object/from16 p1, v0

    const-string v0, "\uf8c6"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v15, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-eqz v0, :cond_0

    iget-object v15, v6, Lio/appmetrica/analytics/impl/Vl;->o:Lio/appmetrica/analytics/impl/oo;

    iget-object v0, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {v6, v1}, Lio/appmetrica/analytics/impl/Vl;->c(Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    :goto_0
    const-string v0, "\uf8c7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0, v2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    const-string v0, "\uf8c8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0, v3}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v15, "\uf8ca"

    invoke-static {v15}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v0, v15, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v8, "\uf8cb"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v8, "\uf8cc"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->l:Lio/appmetrica/analytics/impl/y6;

    invoke-virtual {v0, v11}, Lio/appmetrica/analytics/impl/y6;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    invoke-virtual {v0, v14}, Lio/appmetrica/analytics/impl/U9;->a(Lio/appmetrica/analytics/impl/W9;)V

    invoke-static {v5}, Lio/appmetrica/analytics/impl/Vl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v8, "\uf8c9"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-static {v4}, Lio/appmetrica/analytics/impl/Vl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v5, "\uf8c4"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iput-wide v12, v6, Lio/appmetrica/analytics/impl/Vl;->f:J

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->k:Lio/appmetrica/analytics/impl/D3;

    iget-object v4, v6, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    iget-object v5, v7, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-static {v5}, Lio/appmetrica/analytics/impl/hb;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v5

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {v5}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    goto :goto_1

    :cond_3
    invoke-interface {v4, v5}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_4

    iget-object v0, v6, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v4, "\uf8c5"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v5, v18

    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, v6, Lio/appmetrica/analytics/impl/Vl;->g:Z

    :cond_4
    move-wide/from16 v4, v16

    iput-wide v4, v6, Lio/appmetrica/analytics/impl/Vl;->h:J

    invoke-virtual {v6}, Lio/appmetrica/analytics/impl/Vl;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v6

    new-instance v0, Lio/appmetrica/analytics/coreapi/internal/identifiers/SdkIdentifiers;

    iget-object v1, v1, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    iget-object v2, v2, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    iget-object v3, v3, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-direct {v0, v1, v2, v3}, Lio/appmetrica/analytics/coreapi/internal/identifiers/SdkIdentifiers;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/c4;->m()Lio/appmetrica/analytics/impl/Z3;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-virtual {v1, v2, v0}, Lio/appmetrica/analytics/impl/Z3;->a(Landroid/os/Bundle;Lio/appmetrica/analytics/coreapi/internal/identifiers/SdkIdentifiers;)V

    invoke-virtual/range {p0 .. p0}, Lio/appmetrica/analytics/impl/Nl;->h()V

    return-void

    :goto_2
    monitor-exit v6

    throw v0
.end method

.method public final b(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Nl;->b(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Nl;->h()V

    if-eqz p2, :cond_0

    invoke-virtual {p0, p1, p2}, Lio/appmetrica/analytics/impl/Nl;->a(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/vi;->b(Ljava/lang/String;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Vl;->d:Ljava/util/List;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    const/4 v1, 0x0

    iput-object v1, p1, Lio/appmetrica/analytics/impl/Vl;->d:Ljava/util/List;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Vl;->i:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {p1, v1}, Lio/appmetrica/analytics/impl/Ue;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ue;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {p1, v1}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/util/List;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-static {p1, v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iput-object p1, v1, Lio/appmetrica/analytics/impl/Vl;->d:Ljava/util/List;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Vl;->i:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Ue;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ue;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/util/List;)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Nl;->b:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {p1, v1}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/util/List;)V

    :cond_2
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final c()Lio/appmetrica/analytics/impl/B6;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->f:Lio/appmetrica/analytics/impl/Ll;

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    const-string v1, "\uf8c7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    :goto_0
    return-object v0
.end method

.method public final e()Lio/appmetrica/analytics/impl/Y9;
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Vl;->n:Lio/appmetrica/analytics/impl/T9;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lio/appmetrica/analytics/impl/U9;->b:Lio/appmetrica/analytics/impl/W9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/appmetrica/analytics/impl/Y9;

    iget-object v1, v2, Lio/appmetrica/analytics/impl/W9;->a:Ljava/lang/Boolean;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Y9;-><init>()V

    return-object v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final f()J
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    iget-wide v0, v0, Lio/appmetrica/analytics/impl/Vl;->f:J

    return-wide v0
.end method

.method public final g()Ljava/lang/String;
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    const-string v1, "\uf8c6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    :goto_0
    return-object v0
.end method

.method public final h()V
    .locals 5

    .prologue
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v1}, Ljava/util/WeakHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v4, v3}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/util/Collection;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/StartupParamsCallback;

    invoke-virtual {v0, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/StartupParamsCallback;

    if-eqz v2, :cond_2

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {p0, v3, v2}, Lio/appmetrica/analytics/impl/Nl;->a(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    return-void
.end method

.method public final i()V
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Nl;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lio/appmetrica/analytics/impl/Nl;->j:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->c:Lio/appmetrica/analytics/impl/Vl;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Vl;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lio/appmetrica/analytics/impl/Nl;->j:Z

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Nl;->i:Ljava/util/HashMap;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Nl;->a:Ljava/util/List;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Nl;->f:Lio/appmetrica/analytics/impl/Ll;

    const/4 v4, 0x0

    invoke-virtual {p0, v2, v3, v1, v4}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/util/List;Lio/appmetrica/analytics/impl/B6;Ljava/util/Map;Z)V

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
