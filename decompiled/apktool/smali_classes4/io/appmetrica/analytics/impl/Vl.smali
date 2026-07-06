.class public final Lio/appmetrica/analytics/impl/Vl;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/HashSet;

.field public final b:Ljava/util/HashMap;

.field public final c:Lio/appmetrica/analytics/impl/Sl;

.field public d:Ljava/util/List;

.field public e:Ljava/util/HashMap;

.field public f:J

.field public g:Z

.field public h:J

.field public final i:Lio/appmetrica/analytics/impl/Ue;

.field public final j:Lio/appmetrica/analytics/impl/P;

.field public final k:Lio/appmetrica/analytics/impl/D3;

.field public final l:Lio/appmetrica/analytics/impl/y6;

.field public final m:Lio/appmetrica/analytics/impl/U9;

.field public final n:Lio/appmetrica/analytics/impl/T9;

.field public final o:Lio/appmetrica/analytics/impl/oo;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Ue;)V
    .locals 9

    new-instance v2, Lio/appmetrica/analytics/impl/P;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/P;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/D3;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/D3;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/c4;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/vd;

    move-result-object v4

    new-instance v5, Lio/appmetrica/analytics/impl/y6;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/y6;-><init>()V

    new-instance v6, Lio/appmetrica/analytics/impl/U9;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/U9;-><init>()V

    new-instance v7, Lio/appmetrica/analytics/impl/T9;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/T9;-><init>()V

    new-instance v8, Lio/appmetrica/analytics/impl/oo;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/oo;-><init>()V

    move-object v0, p0

    move-object v1, p2

    invoke-direct/range {v0 .. v8}, Lio/appmetrica/analytics/impl/Vl;-><init>(Lio/appmetrica/analytics/impl/Ue;Lio/appmetrica/analytics/impl/P;Lio/appmetrica/analytics/impl/D3;Lio/appmetrica/analytics/impl/vd;Lio/appmetrica/analytics/impl/y6;Lio/appmetrica/analytics/impl/U9;Lio/appmetrica/analytics/impl/T9;Lio/appmetrica/analytics/impl/oo;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Ue;Lio/appmetrica/analytics/impl/P;Lio/appmetrica/analytics/impl/D3;Lio/appmetrica/analytics/impl/vd;Lio/appmetrica/analytics/impl/y6;Lio/appmetrica/analytics/impl/U9;Lio/appmetrica/analytics/impl/T9;Lio/appmetrica/analytics/impl/oo;)V
    .locals 4

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->a:Ljava/util/HashSet;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    new-instance v1, Lio/appmetrica/analytics/impl/Sl;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/Sl;-><init>()V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->c:Lio/appmetrica/analytics/impl/Sl;

    const-string v1, "\ufa04"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const-string v2, "\ufa05"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const-string v3, "\ufa06"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Vl;->i:Lio/appmetrica/analytics/impl/Ue;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Vl;->j:Lio/appmetrica/analytics/impl/P;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Vl;->k:Lio/appmetrica/analytics/impl/D3;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Vl;->l:Lio/appmetrica/analytics/impl/y6;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/Vl;->n:Lio/appmetrica/analytics/impl/T9;

    iput-object p8, p0, Lio/appmetrica/analytics/impl/Vl;->o:Lio/appmetrica/analytics/impl/oo;

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/vd;->a()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p0, p2}, Lio/appmetrica/analytics/impl/Vl;->c(Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->j()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    const-string p3, "\ufa07"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p3, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->i()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    const-string p3, "\ufa08"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p3, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->d()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    const-string p3, "\ufa09"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p3, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->e()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    const-string p3, "\ufa0a"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p3, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->o()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p0, p2}, Lio/appmetrica/analytics/impl/Vl;->b(Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->l()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p0, v1, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->m()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p0, v2, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->r()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p0, v3, p2}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->h()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object p2

    invoke-virtual {p5, p2}, Lio/appmetrica/analytics/impl/y6;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->k()Lio/appmetrica/analytics/impl/W9;

    move-result-object p2

    invoke-virtual {p6, p2}, Lio/appmetrica/analytics/impl/U9;->a(Lio/appmetrica/analytics/impl/W9;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->g()Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Vl;->d:Ljava/util/List;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/impl/Ue;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p3}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p2

    :goto_0
    iput-object p2, p0, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/impl/Ue;->a(Z)Z

    move-result p2

    iput-boolean p2, p0, Lio/appmetrica/analytics/impl/Vl;->g:Z

    const-wide/16 p2, 0x0

    invoke-virtual {p1, p2, p3}, Lio/appmetrica/analytics/impl/Ue;->b(J)J

    move-result-wide p2

    iput-wide p2, p0, Lio/appmetrica/analytics/impl/Vl;->f:J

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->n()J

    move-result-wide p1

    iput-wide p1, p0, Lio/appmetrica/analytics/impl/Vl;->h:J

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Vl;->c()V

    return-void
.end method

.method public static a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z
    .locals 0

    .prologue
    if-eqz p0, :cond_1

    iget-object p0, p0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lio/appmetrica/analytics/internal/IdentifiersResult;)V
    .locals 1

    .prologue
    if-eqz p2, :cond_1

    iget-object v0, p2, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_0
    return-void
.end method

.method public final a()Z
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v1, "\ufa0b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Vl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    return v2

    :cond_0
    iget-object v0, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    return v0

    :cond_1
    return v2
.end method

.method public final declared-synchronized a(Ljava/util/Collection;)Z
    .locals 6

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-nez v2, :cond_1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Vl;->l:Lio/appmetrica/analytics/impl/y6;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/y6;->c:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/internal/IdentifiersResult;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_1
    :goto_0
    if-nez v2, :cond_5

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/U9;->b:Lio/appmetrica/analytics/impl/W9;

    const-string v3, "\ufa0c"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    iget-object v3, v2, Lio/appmetrica/analytics/impl/W9;->a:Ljava/lang/Boolean;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iget-object v4, v2, Lio/appmetrica/analytics/impl/W9;->b:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/W9;->c:Ljava/lang/String;

    new-instance v5, Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-ne v3, v1, :cond_2

    const-string v1, "\ufa0d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_2
    if-nez v3, :cond_3

    const-string v1, "\ufa0e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_1
    invoke-direct {v5, v1, v4, v2}, Lio/appmetrica/analytics/internal/IdentifiersResult;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    move-object v2, v5

    goto :goto_2

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    const/4 v2, 0x0

    :cond_5
    :goto_2
    const-string v1, "\ufa0b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_7

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/Vl;->g:Z

    if-nez v0, :cond_6

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Vl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, v2, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    :cond_6
    monitor-exit p0

    return v3

    :cond_7
    :try_start_1
    const-string v1, "\ufa0c"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v0, :cond_8

    if-nez v2, :cond_0

    monitor-exit p0

    return v3

    :cond_8
    if-eqz v2, :cond_9

    :try_start_2
    iget-object v0, v2, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_0

    :cond_9
    monitor-exit p0

    return v3

    :cond_a
    monitor-exit p0

    return v1

    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final declared-synchronized a(Ljava/util/List;)Z
    .locals 8

    .prologue
    monitor-enter p0

    :try_start_0
    sget-object v0, Lio/appmetrica/analytics/impl/bm;->a:Ljava/util/Set;

    invoke-static {p1, v0}, La7/r;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/util/Collection;)Z

    move-result v0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Vl;->a:Ljava/util/HashSet;

    invoke-virtual {v4, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    move p1, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    move p1, v2

    :goto_0
    iget-wide v4, p0, Lio/appmetrica/analytics/impl/Vl;->h:J

    sget-object v1, Lio/appmetrica/analytics/impl/bm;->b:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-virtual {v1}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;->currentTimeSeconds()J

    move-result-wide v6

    cmp-long v1, v6, v4

    if-lez v1, :cond_2

    move v1, v3

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    if-eqz v0, :cond_3

    if-nez p1, :cond_3

    if-nez v1, :cond_3

    iget-boolean p1, p0, Lio/appmetrica/analytics/impl/Vl;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_4

    :cond_3
    move v2, v3

    :cond_4
    monitor-exit p0

    return v2

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b(Lio/appmetrica/analytics/internal/IdentifiersResult;)V
    .locals 2

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/Vl;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v1, "\ufa0b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final declared-synchronized b()Z
    .locals 6

    .prologue
    monitor-enter p0

    :try_start_0
    const-string v0, "\ufa0b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\ufa08"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufa07"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\ufa09"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\ufa0a"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "\ufa0f"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/Vl;->a(Ljava/util/List;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final c()V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->i:Lio/appmetrica/analytics/impl/Ue;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa0f"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->i(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa07"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->e(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa08"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->d(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa09"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->a(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa0a"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->b(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/Vl;->f:J

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/impl/Ue;->e(J)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa0b"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->h(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->e:Ljava/util/HashMap;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->j(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa04"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->f(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa05"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->g(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v2, "\ufa06"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->j(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-boolean v1, p0, Lio/appmetrica/analytics/impl/Vl;->g:Z

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->b(Z)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->l:Lio/appmetrica/analytics/impl/y6;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/y6;->d:Lio/appmetrica/analytics/internal/IdentifiersResult;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ue;->c(Lio/appmetrica/analytics/internal/IdentifiersResult;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/Vl;->h:J

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/impl/Ue;->d(J)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vl;->m:Lio/appmetrica/analytics/impl/U9;

    monitor-enter v1

    :try_start_0
    iget-object v2, v1, Lio/appmetrica/analytics/impl/U9;->b:Lio/appmetrica/analytics/impl/W9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/Ue;->a(Lio/appmetrica/analytics/impl/W9;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/We;->b()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final c(Lio/appmetrica/analytics/internal/IdentifiersResult;)V
    .locals 2

    .prologue
    if-eqz p1, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->o:Lio/appmetrica/analytics/impl/oo;

    iget-object v1, p1, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Vl;->b:Ljava/util/HashMap;

    const-string v1, "\ufa0f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
