.class public final Lio/appmetrica/analytics/impl/zm;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Am;

.field public volatile b:Lio/appmetrica/analytics/networktasks/internal/NetworkTask;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Am;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    return-void
.end method

.method public static final synthetic a(Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/Am;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    return-object p0
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/R4;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->f:Lio/appmetrica/analytics/impl/w4;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/am;J)Lio/appmetrica/analytics/impl/em;
    .locals 8

    .prologue
    iget-object v0, p2, Lio/appmetrica/analytics/impl/am;->h:Ljava/util/Map;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p2, Lio/appmetrica/analytics/impl/am;->i:Lio/appmetrica/analytics/impl/s3;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/s3;->a:Ljava/util/Map;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/cm;->j:Ljava/lang/String;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v3

    iget-object v3, v3, Lio/appmetrica/analytics/impl/em;->k:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v4

    invoke-static {v4}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/HashMap;)Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v3}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/HashMap;)Z

    move-result v2

    if-eqz v2, :cond_1

    move-object v2, v3

    goto :goto_0

    :cond_1
    move-object v2, v5

    :goto_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v3

    iget-object v3, v3, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    if-eqz v3, :cond_3

    invoke-static {v3}, Lkotlin/text/g;->f0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    move-object v5, v3

    :cond_2
    if-nez v5, :cond_4

    :cond_3
    iget-object v5, p1, Lio/appmetrica/analytics/impl/cm;->h:Ljava/lang/String;

    :cond_4
    new-instance v3, Lio/appmetrica/analytics/impl/hm;

    iget-object v4, p1, Lio/appmetrica/analytics/impl/cm;->b:Lio/appmetrica/analytics/impl/m4;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/hm;-><init>(Lio/appmetrica/analytics/impl/m4;)V

    iget-object v4, p1, Lio/appmetrica/analytics/impl/cm;->i:Ljava/lang/String;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v6, v6, Lio/appmetrica/analytics/impl/Am;->i:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-virtual {v6}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;->currentTimeSeconds()J

    move-result-wide v6

    iput-wide v6, v3, Lio/appmetrica/analytics/impl/hm;->o:J

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v6

    iget-object v6, v6, Lio/appmetrica/analytics/impl/em;->d:Ljava/lang/String;

    iput-object v6, v3, Lio/appmetrica/analytics/impl/hm;->a:Ljava/lang/String;

    iget-object v6, p1, Lio/appmetrica/analytics/impl/cm;->d:Ljava/lang/String;

    iput-object v6, v3, Lio/appmetrica/analytics/impl/hm;->c:Ljava/lang/String;

    iget-object v6, p1, Lio/appmetrica/analytics/impl/cm;->c:Ljava/util/List;

    iput-object v6, v3, Lio/appmetrica/analytics/impl/hm;->f:Ljava/util/List;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/am;->e:Ljava/util/List;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->e:Ljava/util/List;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->b:Ljava/util/List;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->f:Ljava/lang/String;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->d:Ljava/lang/String;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->g:Ljava/lang/String;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->e:Ljava/lang/String;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->n:Ljava/util/List;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->h:Ljava/util/List;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->o:Ljava/util/Map;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->i:Ljava/util/Map;

    iput-object v2, v3, Lio/appmetrica/analytics/impl/hm;->j:Ljava/lang/String;

    iput-object v0, v3, Lio/appmetrica/analytics/impl/hm;->k:Ljava/lang/String;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/Am;->k:Lio/appmetrica/analytics/impl/D3;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p2

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p2}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result p2

    goto :goto_1

    :cond_5
    invoke-interface {p2, v1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    move-result p2

    :goto_1
    iput-boolean p2, v3, Lio/appmetrica/analytics/impl/hm;->q:Z

    invoke-static {v1}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->l:Ljava/lang/String;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->m:Ljava/lang/String;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->r:Ljava/lang/String;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->k:Lio/appmetrica/analytics/impl/xe;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->n:Lio/appmetrica/analytics/impl/xe;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->p:Lio/appmetrica/analytics/impl/Fm;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->s:Lio/appmetrica/analytics/impl/Fm;

    const/4 p2, 0x1

    iput-boolean p2, v3, Lio/appmetrica/analytics/impl/hm;->p:Z

    iput-wide p3, v3, Lio/appmetrica/analytics/impl/hm;->t:J

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->d()Lio/appmetrica/analytics/impl/am;

    move-result-object p2

    iget-wide v0, p2, Lio/appmetrica/analytics/impl/am;->n:J

    const-wide/16 v6, 0x0

    cmp-long v0, v0, v6

    if-nez v0, :cond_6

    iput-wide p3, p2, Lio/appmetrica/analytics/impl/am;->n:J

    :cond_6
    iget-wide p2, p2, Lio/appmetrica/analytics/impl/am;->n:J

    iput-wide p2, v3, Lio/appmetrica/analytics/impl/hm;->u:J

    const/4 p2, 0x0

    iput-boolean p2, v3, Lio/appmetrica/analytics/impl/hm;->v:Z

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->q:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->w:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->r:Lio/appmetrica/analytics/impl/e3;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->x:Lio/appmetrica/analytics/impl/e3;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->s:Lio/appmetrica/analytics/impl/n2;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->y:Lio/appmetrica/analytics/impl/n2;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->t:Lio/appmetrica/analytics/impl/Bm;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->z:Lio/appmetrica/analytics/impl/Bm;

    iget-object p2, p1, Lio/appmetrica/analytics/impl/cm;->u:Ljava/util/Map;

    iput-object p2, v3, Lio/appmetrica/analytics/impl/hm;->A:Ljava/util/Map;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/cm;->v:Lio/appmetrica/analytics/impl/C9;

    iput-object p1, v3, Lio/appmetrica/analytics/impl/hm;->B:Lio/appmetrica/analytics/impl/C9;

    new-instance p1, Lio/appmetrica/analytics/impl/em;

    new-instance p2, Lio/appmetrica/analytics/impl/im;

    invoke-direct {p2, v3}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-direct {p1, v5, v4, p2}, Lio/appmetrica/analytics/impl/em;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/impl/im;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Il;)V
    .locals 3

    .prologue
    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lio/appmetrica/analytics/impl/zm;->b:Lio/appmetrica/analytics/networktasks/internal/NetworkTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Am;->d:Lio/appmetrica/analytics/impl/El;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->f:Lio/appmetrica/analytics/impl/w4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v2

    invoke-virtual {v1, v0, p1, v2}, Lio/appmetrica/analytics/impl/El;->a(Ljava/lang/String;Lio/appmetrica/analytics/impl/Il;Lio/appmetrica/analytics/impl/em;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/Yl;)V
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Hl;->a(Lio/appmetrica/analytics/impl/Yl;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->d()Lio/appmetrica/analytics/impl/am;

    move-result-object p1

    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/am;->k:Z

    if-eqz v0, :cond_2

    iget-object v0, p1, Lio/appmetrica/analytics/impl/am;->j:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lio/appmetrica/analytics/impl/am;->e:Ljava/util/List;

    invoke-static {v0, p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object p1

    iget-object v1, p1, Lio/appmetrica/analytics/impl/em;->c:Lio/appmetrica/analytics/impl/im;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/im;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;

    move-result-object v1

    iget-object v2, p1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/em;->b:Ljava/lang/String;

    iput-object v0, v1, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    new-instance v0, Lio/appmetrica/analytics/impl/em;

    new-instance v3, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v3, v1}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-direct {v0, v2, p1, v3}, Lio/appmetrica/analytics/impl/em;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/impl/im;)V

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/zm;->b(Lio/appmetrica/analytics/impl/em;)V

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/em;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    iget-object p1, p1, Lio/appmetrica/analytics/impl/am;->e:Ljava/util/List;

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    const/4 v0, 0x1

    xor-int/2addr p1, v0

    if-ne p1, v0, :cond_2

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object p1

    iget-object v0, p1, Lio/appmetrica/analytics/impl/em;->c:Lio/appmetrica/analytics/impl/im;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/im;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;

    move-result-object v0

    iget-object v1, p1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/em;->b:Ljava/lang/String;

    const/4 v2, 0x0

    iput-object v2, v0, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    new-instance v2, Lio/appmetrica/analytics/impl/em;

    new-instance v3, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v3, v0}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-direct {v2, v1, p1, v3}, Lio/appmetrica/analytics/impl/em;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/impl/im;)V

    invoke-virtual {p0, v2}, Lio/appmetrica/analytics/impl/zm;->b(Lio/appmetrica/analytics/impl/em;)V

    invoke-virtual {p0, v2}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/em;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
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

.method public final a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/am;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/cm;",
            "Lio/appmetrica/analytics/impl/am;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-static {p3}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "\ufe0c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->getFromMapIgnoreCase(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/List;

    invoke-static {p3}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :try_start_1
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "\ufe0d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    invoke-virtual {v0, p3}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object p3

    invoke-virtual {p3}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catchall_1
    :cond_0
    const/4 p3, 0x0

    :goto_0
    if-eqz p3, :cond_1

    :try_start_2
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_1

    :cond_1
    const-wide/16 v0, 0x0

    :goto_1
    iget-object p3, p1, Lio/appmetrica/analytics/impl/cm;->l:Ljava/lang/Long;

    sget-object v2, Lio/appmetrica/analytics/impl/Vj;->a:Lio/appmetrica/analytics/impl/Wj;

    invoke-virtual {v2, v0, v1, p3}, Lio/appmetrica/analytics/impl/Wj;->a(JLjava/lang/Long;)V

    invoke-virtual {p0, p1, p2, v0, v1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/am;J)Lio/appmetrica/analytics/impl/em;

    move-result-object p1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->h()V

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/zm;->b(Lio/appmetrica/analytics/impl/em;)V

    sget-object p2, Lz6/q;->a:Lz6/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/em;)V

    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/em;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Am;->d:Lio/appmetrica/analytics/impl/El;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->b:Ljava/lang/String;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/El;->a:Lio/appmetrica/analytics/impl/Gl;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_0
    iget-object v1, v1, Lio/appmetrica/analytics/impl/El;->a:Lio/appmetrica/analytics/impl/Gl;

    iput-object p1, v1, Lio/appmetrica/analytics/impl/Gl;->c:Lio/appmetrica/analytics/impl/em;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Gl;->a:Lio/appmetrica/analytics/impl/qa;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/qa;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object v0, v1

    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/Pl;

    invoke-interface {v1, p1}, Lio/appmetrica/analytics/impl/Pl;->a(Lio/appmetrica/analytics/impl/em;)V

    goto :goto_1

    :cond_1
    return-void

    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized a(Ljava/util/List;Ljava/util/Map;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/ym;

    invoke-direct {v1, p0}, Lio/appmetrica/analytics/impl/ym;-><init>(Lio/appmetrica/analytics/impl/zm;)V

    invoke-static {v0, p1, p2, v1}, Lio/appmetrica/analytics/impl/bm;->a(Lio/appmetrica/analytics/impl/em;Ljava/util/Collection;Ljava/util/Map;Ll7/a;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/lit8 p1, p1, 0x1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->a:Landroid/content/Context;

    return-object v0
.end method

.method public final declared-synchronized b(Lio/appmetrica/analytics/impl/em;)V
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/p5;->a(Lio/appmetrica/analytics/impl/em;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->g:Lio/appmetrica/analytics/impl/dm;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/dm;->b:Lio/appmetrica/analytics/impl/vo;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/vo;->a(Ljava/lang/String;)V

    iget-object v1, v0, Lio/appmetrica/analytics/impl/dm;->b:Lio/appmetrica/analytics/impl/vo;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/em;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/vo;->b(Ljava/lang/String;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/dm;->a:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/em;->c:Lio/appmetrica/analytics/impl/im;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->save(Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->e:Lio/appmetrica/analytics/impl/gm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/gm;->a(Lio/appmetrica/analytics/impl/em;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized c()Lio/appmetrica/analytics/networktasks/internal/NetworkTask;
    .locals 14

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->b:Lio/appmetrica/analytics/networktasks/internal/NetworkTask;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/NetworkTask;->isRemoved()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->d()Lio/appmetrica/analytics/impl/am;

    move-result-object v0

    sget-object v1, Lio/appmetrica/analytics/impl/Vd;->a:Lio/appmetrica/analytics/impl/Vd;

    new-instance v1, Lio/appmetrica/analytics/impl/Wl;

    new-instance v2, Lio/appmetrica/analytics/impl/ge;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/ge;-><init>()V

    sget-object v3, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/oa;->p()Lio/appmetrica/analytics/impl/wk;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lio/appmetrica/analytics/impl/Wl;-><init>(Lio/appmetrica/analytics/impl/ge;Lio/appmetrica/analytics/impl/od;)V

    new-instance v10, Lio/appmetrica/analytics/networktasks/internal/FinalConfigProvider;

    invoke-direct {v10, v0}, Lio/appmetrica/analytics/networktasks/internal/FinalConfigProvider;-><init>(Ljava/lang/Object;)V

    new-instance v0, Lio/appmetrica/analytics/networktasks/internal/NetworkTask;

    new-instance v3, Lio/appmetrica/analytics/coreutils/internal/executors/SynchronizedBlockingExecutor;

    invoke-direct {v3}, Lio/appmetrica/analytics/coreutils/internal/executors/SynchronizedBlockingExecutor;-><init>()V

    new-instance v11, Lio/appmetrica/analytics/impl/q5;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/Am;->a:Landroid/content/Context;

    invoke-direct {v11, v2}, Lio/appmetrica/analytics/impl/q5;-><init>(Landroid/content/Context;)V

    new-instance v12, Lio/appmetrica/analytics/networktasks/internal/AllHostsExponentialBackoffPolicy;

    sget-object v2, Lio/appmetrica/analytics/impl/Vd;->a:Lio/appmetrica/analytics/impl/Vd;

    sget-object v4, Lio/appmetrica/analytics/impl/Td;->b:Lio/appmetrica/analytics/impl/Td;

    invoke-virtual {v2, v4}, Lio/appmetrica/analytics/impl/Vd;->a(Lio/appmetrica/analytics/impl/Td;)Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;

    move-result-object v2

    invoke-direct {v12, v2}, Lio/appmetrica/analytics/networktasks/internal/AllHostsExponentialBackoffPolicy;-><init>(Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;)V

    new-instance v13, Lio/appmetrica/analytics/impl/xm;

    new-instance v7, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    invoke-direct {v7, v1, v10}, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;-><init>(Lio/appmetrica/analytics/networktasks/internal/IParamsAppender;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V

    new-instance v8, Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    invoke-direct {v8}, Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;-><init>()V

    new-instance v9, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    new-instance v1, Lio/appmetrica/analytics/networktasks/internal/DefaultResponseValidityChecker;

    invoke-direct {v1}, Lio/appmetrica/analytics/networktasks/internal/DefaultResponseValidityChecker;-><init>()V

    invoke-direct {v9, v1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;-><init>(Lio/appmetrica/analytics/networktasks/internal/ResponseValidityChecker;)V

    new-instance v6, Lio/appmetrica/analytics/impl/Ql;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/Ql;-><init>()V

    move-object v4, v13

    move-object v5, p0

    invoke-direct/range {v4 .. v10}, Lio/appmetrica/analytics/impl/xm;-><init>(Lio/appmetrica/analytics/impl/zm;Lio/appmetrica/analytics/impl/Ql;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V

    invoke-static {}, La7/r;->j()Ljava/util/List;

    move-result-object v7

    sget-object v8, Lio/appmetrica/analytics/impl/Vd;->c:Ljava/lang/String;

    move-object v2, v0

    move-object v4, v11

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v2 .. v8}, Lio/appmetrica/analytics/networktasks/internal/NetworkTask;-><init>(Ljava/util/concurrent/Executor;Lio/appmetrica/analytics/coreapi/internal/io/IExecutionPolicy;Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffPolicy;Lio/appmetrica/analytics/networktasks/internal/UnderlyingNetworkTask;Ljava/util/List;Ljava/lang/String;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/zm;->b:Lio/appmetrica/analytics/networktasks/internal/NetworkTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :cond_2
    :goto_1
    monitor-exit p0

    return-object v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final d()Lio/appmetrica/analytics/impl/am;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p5;->a()Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/am;

    return-object v0
.end method

.method public final e()Lio/appmetrica/analytics/impl/em;
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/p5;->c:Lio/appmetrica/analytics/impl/M5;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/M5;->a:Lio/appmetrica/analytics/impl/em;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final f()V
    .locals 6

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/p5;->c:Lio/appmetrica/analytics/impl/M5;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/M5;->a:Lio/appmetrica/analytics/impl/em;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, v1, Lio/appmetrica/analytics/impl/em;->c:Lio/appmetrica/analytics/impl/im;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/im;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;

    move-result-object v0

    iget-object v2, v1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/em;->b:Ljava/lang/String;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/Am;->n:Lio/appmetrica/analytics/impl/oo;

    iget-object v5, v1, Lio/appmetrica/analytics/impl/em;->d:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v4, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/Am;->m:Lio/appmetrica/analytics/impl/vd;

    invoke-virtual {v4}, Lio/appmetrica/analytics/impl/vd;->a()Lio/appmetrica/analytics/internal/IdentifiersResult;

    move-result-object v4

    iget-object v4, v4, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    iput-object v4, v0, Lio/appmetrica/analytics/impl/hm;->a:Ljava/lang/String;

    :cond_0
    iget-object v1, v1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    iget-object v1, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Am;->h:Lio/appmetrica/analytics/impl/N7;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/N7;->a()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    :cond_2
    iget-object v1, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Am;->c:Lio/appmetrica/analytics/impl/Yl;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Yl;->e:Ljava/util/List;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    new-instance v1, Lio/appmetrica/analytics/impl/em;

    new-instance v4, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v4, v0}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-direct {v1, v2, v3, v4}, Lio/appmetrica/analytics/impl/em;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/impl/im;)V

    invoke-virtual {p0, v1}, Lio/appmetrica/analytics/impl/zm;->b(Lio/appmetrica/analytics/impl/em;)V

    invoke-virtual {p0, v1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/em;)V

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final declared-synchronized g()Z
    .locals 7

    .prologue
    const/4 v0, 0x1

    monitor-enter p0

    :try_start_0
    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->h()Lio/appmetrica/analytics/impl/F6;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/F6;->isRestrictedForSdk()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    monitor-exit p0

    return v2

    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v1

    sget-object v3, Lio/appmetrica/analytics/impl/bm;->a:Ljava/util/Set;

    iget-boolean v3, v1, Lio/appmetrica/analytics/impl/em;->w:Z

    if-nez v3, :cond_2

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/em;->o:J

    iget-object v5, v1, Lio/appmetrica/analytics/impl/em;->z:Lio/appmetrica/analytics/impl/Bm;

    iget v5, v5, Lio/appmetrica/analytics/impl/Bm;->a:I

    int-to-long v5, v5

    add-long/2addr v3, v5

    sget-object v5, Lio/appmetrica/analytics/impl/bm;->b:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-virtual {v5}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;->currentTimeSeconds()J

    move-result-wide v5

    cmp-long v3, v5, v3

    if-lez v3, :cond_1

    goto :goto_0

    :cond_1
    move v3, v2

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_2
    :goto_0
    move v3, v0

    :goto_1
    if-nez v3, :cond_4

    iget-object v3, v1, Lio/appmetrica/analytics/impl/em;->d:Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/bm;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, v1, Lio/appmetrica/analytics/impl/em;->a:Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/bm;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, v1, Lio/appmetrica/analytics/impl/em;->b:Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/bm;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    move v2, v0

    :cond_3
    xor-int/lit8 v3, v2, 0x1

    iget-object v4, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/Am;->k:Lio/appmetrica/analytics/impl/D3;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/zm;->d()Lio/appmetrica/analytics/impl/am;

    move-result-object v5

    iget-object v5, v5, Lio/appmetrica/analytics/impl/am;->h:Ljava/util/Map;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v6, v6, Lio/appmetrica/analytics/impl/Am;->j:Lio/appmetrica/analytics/impl/A3;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5, v1, v6}, Lio/appmetrica/analytics/impl/D3;->a(Ljava/util/Map;Lio/appmetrica/analytics/impl/em;Lio/appmetrica/analytics/impl/A3;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_4

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    move v0, v3

    :goto_2
    monitor-exit p0

    return v0

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized h()V
    .locals 1

    .prologue
    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lio/appmetrica/analytics/impl/zm;->b:Lio/appmetrica/analytics/networktasks/internal/NetworkTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
