.class public final Lio/appmetrica/analytics/impl/Qk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Y4;

.field public final b:Lio/appmetrica/analytics/impl/Pk;

.field public final c:Lio/appmetrica/analytics/impl/X4;

.field public final d:Lio/appmetrica/analytics/impl/g;

.field public final e:Lio/appmetrica/analytics/impl/g;

.field public f:Lio/appmetrica/analytics/impl/Ck;

.field public g:I


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Pk;Lio/appmetrica/analytics/impl/X4;Lio/appmetrica/analytics/impl/ia;Lio/appmetrica/analytics/impl/A2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Qk;->d:Lio/appmetrica/analytics/impl/g;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Qk;->e:Lio/appmetrica/analytics/impl/g;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Qk;->b:Lio/appmetrica/analytics/impl/Pk;

    return-void
.end method

.method public static a(Lio/appmetrica/analytics/impl/Ck;J)Lio/appmetrica/analytics/impl/Sk;
    .locals 6

    new-instance v0, Lio/appmetrica/analytics/impl/Sk;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Sk;-><init>()V

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/Ck;->d:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/Sk;->a:J

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ck;->f:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Ck;->f:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v5, "\uf93b"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Tk;->b()V

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/Sk;->b:J

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    iget-wide v2, p0, Lio/appmetrica/analytics/impl/Ck;->e:J

    sub-long/2addr p1, v2

    iput-wide p1, p0, Lio/appmetrica/analytics/impl/Ck;->j:J

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "\uf93c"

    invoke-static {p2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2, p1}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/Ck;->j:J

    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide p1

    iput-wide p1, v0, Lio/appmetrica/analytics/impl/Sk;->c:J

    iget-object p0, p0, Lio/appmetrica/analytics/impl/Ck;->c:Lio/appmetrica/analytics/impl/Fk;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/Fk;->a:Lio/appmetrica/analytics/impl/Uk;

    iput-object p0, v0, Lio/appmetrica/analytics/impl/Sk;->d:Lio/appmetrica/analytics/impl/Uk;

    return-object v0
.end method


# virtual methods
.method public final declared-synchronized a()J
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    if-nez v0, :cond_0

    const-wide v0, 0x2540be400L

    goto :goto_0

    :cond_0
    iget-wide v0, v0, Lio/appmetrica/analytics/impl/Ck;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v2, 0x1

    sub-long/2addr v0, v2

    :goto_0
    monitor-exit p0

    return-wide v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;
    .locals 6

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->m:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf93d"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-wide v0, p1, Lio/appmetrica/analytics/impl/Q5;->i:J

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Qk;->d:Lio/appmetrica/analytics/impl/g;

    new-instance v3, Lio/appmetrica/analytics/impl/Dk;

    iget-wide v4, p1, Lio/appmetrica/analytics/impl/Q5;->j:J

    invoke-direct {v3, v0, v1, v4, v5}, Lio/appmetrica/analytics/impl/Dk;-><init>(JJ)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/g;->a(Lio/appmetrica/analytics/impl/Dk;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object v2

    const/4 v3, 0x3

    iput v3, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/Y4;->p:Lio/appmetrica/analytics/impl/r9;

    check-cast v3, Lio/appmetrica/analytics/impl/l5;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/l5;->e()V

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    sget-object v4, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v4}, Lio/appmetrica/analytics/impl/oa;->i()Lio/appmetrica/analytics/impl/N9;

    move-result-object v4

    invoke-static {p1, v4}, Lio/appmetrica/analytics/impl/Q5;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/N9;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    invoke-static {v2, v0, v1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;J)Lio/appmetrica/analytics/impl/Sk;

    move-result-object v0

    iget-object v1, v3, Lio/appmetrica/analytics/impl/X4;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    invoke-virtual {v1, p1, v0}, Lio/appmetrica/analytics/impl/l9;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Sk;)V

    return-object v2
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z
    .locals 16

    .prologue
    move-object/from16 v1, p1

    const/4 v0, 0x1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return v2

    :cond_0
    move-object/from16 v3, p2

    iget-wide v4, v3, Lio/appmetrica/analytics/impl/Q5;->i:J

    iget-wide v6, v1, Lio/appmetrica/analytics/impl/Ck;->d:J

    const-wide/16 v8, 0x0

    cmp-long v6, v6, v8

    if-ltz v6, :cond_1

    move v6, v0

    goto :goto_0

    :cond_1
    move v6, v2

    :goto_0
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Ck;->h:Lio/appmetrica/analytics/impl/Rk;

    if-nez v7, :cond_3

    monitor-enter p1

    :try_start_0
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Ck;->h:Lio/appmetrica/analytics/impl/Rk;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v7, :cond_2

    :try_start_1
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Ck;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v7, v7, Lio/appmetrica/analytics/impl/Y4;->e:Lio/appmetrica/analytics/impl/M6;

    iget-wide v8, v1, Lio/appmetrica/analytics/impl/Ck;->d:J

    iget-object v10, v1, Lio/appmetrica/analytics/impl/Ck;->c:Lio/appmetrica/analytics/impl/Fk;

    iget-object v10, v10, Lio/appmetrica/analytics/impl/Fk;->a:Lio/appmetrica/analytics/impl/Uk;

    invoke-virtual {v7, v8, v9, v10}, Lio/appmetrica/analytics/impl/M6;->a(JLio/appmetrica/analytics/impl/Uk;)Landroid/content/ContentValues;

    move-result-object v7

    const-string v8, "\uf93e"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_2

    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v7, Lio/appmetrica/analytics/impl/Rk;

    invoke-direct {v7, v8}, Lio/appmetrica/analytics/impl/Rk;-><init>(Lorg/json/JSONObject;)V

    iput-object v7, v1, Lio/appmetrica/analytics/impl/Ck;->h:Lio/appmetrica/analytics/impl/Rk;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_2
    :try_start_2
    monitor-exit p1

    goto :goto_1

    :catchall_1
    move-exception v0

    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :cond_3
    :goto_1
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Ck;->h:Lio/appmetrica/analytics/impl/Rk;

    if-eqz v7, :cond_8

    iget-object v8, v1, Lio/appmetrica/analytics/impl/Ck;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v8, v8, Lio/appmetrica/analytics/impl/Y4;->k:Lio/appmetrica/analytics/impl/Pg;

    invoke-virtual {v8}, Lio/appmetrica/analytics/impl/p5;->a()Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;

    move-result-object v8

    check-cast v8, Lio/appmetrica/analytics/impl/jh;

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getAnalyticsSdkVersionName()Ljava/lang/String;

    move-result-object v9

    iget-object v10, v7, Lio/appmetrica/analytics/impl/Rk;->a:Ljava/lang/String;

    invoke-static {v9, v10}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v9

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getAnalyticsSdkBuildNumber()Ljava/lang/String;

    move-result-object v10

    iget-object v11, v7, Lio/appmetrica/analytics/impl/Rk;->b:Ljava/lang/String;

    invoke-static {v10, v11}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getAppVersion()Ljava/lang/String;

    move-result-object v11

    iget-object v12, v7, Lio/appmetrica/analytics/impl/Rk;->c:Ljava/lang/String;

    invoke-static {v11, v12}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getAppBuildNumber()Ljava/lang/String;

    move-result-object v12

    iget-object v13, v7, Lio/appmetrica/analytics/impl/Rk;->d:Ljava/lang/String;

    invoke-static {v12, v13}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v12

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getOsVersion()Ljava/lang/String;

    move-result-object v13

    iget-object v14, v7, Lio/appmetrica/analytics/impl/Rk;->e:Ljava/lang/String;

    invoke-static {v13, v14}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v13

    iget v14, v7, Lio/appmetrica/analytics/impl/Rk;->f:I

    invoke-virtual {v8}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getOsApiLevel()I

    move-result v15

    if-ne v14, v15, :cond_4

    move v14, v0

    goto :goto_2

    :cond_4
    move v14, v2

    :goto_2
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v14

    iget v7, v7, Lio/appmetrica/analytics/impl/Rk;->g:I

    iget v8, v8, Lio/appmetrica/analytics/impl/jh;->r:I

    if-ne v7, v8, :cond_5

    move v7, v0

    goto :goto_3

    :cond_5
    move v7, v2

    :goto_3
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    const/4 v8, 0x7

    new-array v8, v8, [Ljava/lang/Boolean;

    aput-object v9, v8, v2

    aput-object v10, v8, v0

    const/4 v9, 0x2

    aput-object v11, v8, v9

    const/4 v9, 0x3

    aput-object v12, v8, v9

    const/4 v9, 0x4

    aput-object v13, v8, v9

    const/4 v9, 0x5

    aput-object v14, v8, v9

    const/4 v9, 0x6

    aput-object v7, v8, v9

    invoke-static {v8}, La7/r;->m([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    instance-of v8, v7, Ljava/util/Collection;

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_6

    goto :goto_4

    :cond_6
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-nez v8, :cond_7

    :cond_8
    move v7, v2

    goto :goto_5

    :cond_9
    :goto_4
    move v7, v0

    :goto_5
    iget-object v8, v1, Lio/appmetrica/analytics/impl/Ck;->k:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-virtual {v8}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;->elapsedRealtime()J

    move-result-wide v8

    iget-wide v10, v1, Lio/appmetrica/analytics/impl/Ck;->i:J

    cmp-long v8, v8, v10

    if-gez v8, :cond_a

    move v8, v0

    goto :goto_6

    :cond_a
    move v8, v2

    :goto_6
    sub-long v9, v4, v10

    iget-wide v11, v1, Lio/appmetrica/analytics/impl/Ck;->e:J

    sub-long/2addr v4, v11

    if-nez v8, :cond_d

    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v11, v1, Lio/appmetrica/analytics/impl/Ck;->c:Lio/appmetrica/analytics/impl/Fk;

    iget-object v12, v1, Lio/appmetrica/analytics/impl/Ck;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v12, v12, Lio/appmetrica/analytics/impl/Y4;->k:Lio/appmetrica/analytics/impl/Pg;

    invoke-virtual {v12}, Lio/appmetrica/analytics/impl/p5;->a()Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;

    move-result-object v12

    check-cast v12, Lio/appmetrica/analytics/impl/jh;

    iget v12, v12, Lio/appmetrica/analytics/impl/jh;->f:I

    iget-object v11, v11, Lio/appmetrica/analytics/impl/Fk;->d:Ljava/lang/Integer;

    if-nez v11, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v12

    :goto_7
    int-to-long v11, v12

    invoke-virtual {v8, v11, v12}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v11

    cmp-long v9, v9, v11

    if-gez v9, :cond_d

    sget-wide v9, Lio/appmetrica/analytics/impl/Gk;->a:J

    invoke-virtual {v8, v9, v10}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v8

    cmp-long v4, v4, v8

    if-ltz v4, :cond_c

    goto :goto_8

    :cond_c
    move v4, v2

    goto :goto_9

    :cond_d
    :goto_8
    move v4, v0

    :goto_9
    if-eqz v6, :cond_e

    if-eqz v7, :cond_e

    if-nez v4, :cond_e

    return v0

    :cond_e
    invoke-virtual/range {p0 .. p2}, Lio/appmetrica/analytics/impl/Qk;->b(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)V

    return v2
.end method

.method public final declared-synchronized b(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;
    .locals 6

    .prologue
    monitor-enter p0

    :try_start_0
    iget v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-nez v0, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->d:Lio/appmetrica/analytics/impl/g;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/g;->b()Lio/appmetrica/analytics/impl/Ck;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v4

    if-eqz v4, :cond_0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    const/4 v0, 0x3

    iput v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->e:Lio/appmetrica/analytics/impl/g;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/g;->b()Lio/appmetrica/analytics/impl/Ck;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v4

    if-eqz v4, :cond_1

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iput v3, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    goto :goto_0

    :cond_1
    iput-object v1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iput v2, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    :cond_2
    :goto_0
    iget v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    if-eq v0, v2, :cond_3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v0

    if-nez v0, :cond_3

    iput v2, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    iput-object v1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    :cond_3
    iget v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    invoke-static {v0}, Lio/appmetrica/analytics/impl/L7;->a(I)I

    move-result v0

    if-eq v0, v2, :cond_7

    if-eq v0, v3, :cond_6

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->m:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf93f"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iput v3, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    iget-wide v0, p1, Lio/appmetrica/analytics/impl/Q5;->i:J

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Qk;->e:Lio/appmetrica/analytics/impl/g;

    new-instance v3, Lio/appmetrica/analytics/impl/Dk;

    iget-wide v4, p1, Lio/appmetrica/analytics/impl/Q5;->j:J

    invoke-direct {v3, v0, v1, v4, v5}, Lio/appmetrica/analytics/impl/Dk;-><init>(JJ)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/g;->a(Lio/appmetrica/analytics/impl/Dk;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object v2

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/Y4;->t:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/wo;->c()Z

    move-result v3

    if-eqz v3, :cond_4

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->i()Lio/appmetrica/analytics/impl/N9;

    move-result-object v1

    invoke-static {p1, v1}, Lio/appmetrica/analytics/impl/Q5;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/N9;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    iget-wide v3, p1, Lio/appmetrica/analytics/impl/Q5;->i:J

    invoke-static {v2, v3, v4}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;J)Lio/appmetrica/analytics/impl/Sk;

    move-result-object p1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/X4;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    invoke-virtual {v0, v1, p1}, Lio/appmetrica/analytics/impl/l9;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Sk;)V

    goto :goto_1

    :cond_4
    iget v3, p1, Lio/appmetrica/analytics/impl/Q5;->d:I

    sget-object v4, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v4, 0x1801

    if-ne v3, v4, :cond_5

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    invoke-static {v2, v0, v1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;J)Lio/appmetrica/analytics/impl/Sk;

    move-result-object v4

    iget-object v3, v3, Lio/appmetrica/analytics/impl/X4;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    invoke-virtual {v3, p1, v4}, Lio/appmetrica/analytics/impl/l9;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Sk;)V

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    sget-object v4, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v4}, Lio/appmetrica/analytics/impl/oa;->i()Lio/appmetrica/analytics/impl/N9;

    move-result-object v4

    invoke-static {p1, v4}, Lio/appmetrica/analytics/impl/Q5;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/N9;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    invoke-static {v2, v0, v1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;J)Lio/appmetrica/analytics/impl/Sk;

    move-result-object v0

    iget-object v1, v3, Lio/appmetrica/analytics/impl/X4;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    invoke-virtual {v1, p1, v0}, Lio/appmetrica/analytics/impl/l9;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Sk;)V

    :cond_5
    :goto_1
    iput-object v2, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v2

    :cond_6
    :try_start_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_7
    :try_start_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/Q5;->i:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/Ck;->i:J

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "\uf940"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Tk;->b()V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final b(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)V
    .locals 8

    .prologue
    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/Ck;->g:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-wide v2, p1, Lio/appmetrica/analytics/impl/Ck;->d:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-lez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->c:Lio/appmetrica/analytics/impl/X4;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->g:Lio/appmetrica/analytics/impl/cb;

    invoke-static {p2, v2}, Lio/appmetrica/analytics/impl/Q5;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/cb;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p2

    new-instance v2, Lio/appmetrica/analytics/impl/Sk;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/Sk;-><init>()V

    iget-wide v3, p1, Lio/appmetrica/analytics/impl/Ck;->d:J

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/Sk;->a:J

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ck;->c:Lio/appmetrica/analytics/impl/Fk;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/Fk;->a:Lio/appmetrica/analytics/impl/Uk;

    iput-object v3, v2, Lio/appmetrica/analytics/impl/Sk;->d:Lio/appmetrica/analytics/impl/Uk;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ck;->f:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v3

    iget-object v5, p1, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    iget-object v6, p1, Lio/appmetrica/analytics/impl/Ck;->f:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    const-string v7, "\uf93b"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7, v6}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5}, Lio/appmetrica/analytics/impl/Tk;->b()V

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/Sk;->b:J

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v4, p1, Lio/appmetrica/analytics/impl/Ck;->i:J

    iget-wide v6, p1, Lio/appmetrica/analytics/impl/Ck;->e:J

    sub-long/2addr v4, v6

    iget-wide v6, p1, Lio/appmetrica/analytics/impl/Ck;->j:J

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide v3

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/Sk;->c:J

    iget-object v0, v0, Lio/appmetrica/analytics/impl/X4;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    invoke-virtual {v0, p2, v2}, Lio/appmetrica/analytics/impl/l9;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Sk;)V

    iget-boolean p2, p1, Lio/appmetrica/analytics/impl/Ck;->g:Z

    if-eqz p2, :cond_0

    iput-boolean v1, p1, Lio/appmetrica/analytics/impl/Ck;->g:Z

    iget-object p2, p1, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "\uf941"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2, v0}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Tk;->b()V

    :cond_0
    iget-object p2, p0, Lio/appmetrica/analytics/impl/Qk;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/Y4;->m:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/Ck;->c:Lio/appmetrica/analytics/impl/Fk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Fk;->a:Lio/appmetrica/analytics/impl/Uk;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    goto :goto_0

    :cond_1
    new-array v0, v1, [Ljava/lang/Object;

    const-string v1, "\uf942"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    new-array v0, v1, [Ljava/lang/Object;

    const-string v1, "\uf943"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    monitor-enter p1

    :try_start_0
    iget-object p2, p1, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/appmetrica/analytics/impl/gb;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/gb;-><init>()V

    iput-object v0, p2, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Tk;->b()V

    const/4 p2, 0x0

    iput-object p2, p1, Lio/appmetrica/analytics/impl/Ck;->h:Lio/appmetrica/analytics/impl/Rk;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2
.end method

.method public final declared-synchronized c(Lio/appmetrica/analytics/impl/Q5;)V
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-nez v0, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->d:Lio/appmetrica/analytics/impl/g;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/g;->b()Lio/appmetrica/analytics/impl/Ck;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v3

    if-eqz v3, :cond_0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    const/4 v0, 0x3

    iput v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->e:Lio/appmetrica/analytics/impl/g;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/g;->b()Lio/appmetrica/analytics/impl/Ck;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v3

    if-eqz v3, :cond_1

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iput v2, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iput v1, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    :cond_2
    :goto_0
    iget v0, p0, Lio/appmetrica/analytics/impl/Qk;->g:I

    invoke-static {v0}, Lio/appmetrica/analytics/impl/L7;->a(I)I

    move-result v0

    if-eqz v0, :cond_6

    if-eq v0, v1, :cond_5

    if-eq v0, v2, :cond_3

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/Q5;->i:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/Ck;->i:J

    iget-object p1, v0, Lio/appmetrica/analytics/impl/Ck;->b:Lio/appmetrica/analytics/impl/Tk;

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "\uf940"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Tk;->b()V

    goto :goto_1

    :cond_4
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    invoke-virtual {p0, v0, p1}, Lio/appmetrica/analytics/impl/Qk;->b(Lio/appmetrica/analytics/impl/Ck;Lio/appmetrica/analytics/impl/Q5;)V

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;

    goto :goto_1

    :cond_6
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Qk;->a(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Qk;->f:Lio/appmetrica/analytics/impl/Ck;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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
