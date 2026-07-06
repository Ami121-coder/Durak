.class public final Lio/appmetrica/analytics/impl/Xl;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/ya;

.field public final b:Lio/appmetrica/analytics/impl/X9;

.field public final c:Lio/appmetrica/analytics/impl/Ei;

.field public final d:Lio/appmetrica/analytics/impl/ze;

.field public final e:Lio/appmetrica/analytics/impl/Gm;

.field public final f:Lio/appmetrica/analytics/impl/h3;

.field public final g:Lio/appmetrica/analytics/impl/p2;

.field public final h:Lio/appmetrica/analytics/impl/ib;

.field public final i:Lio/appmetrica/analytics/impl/Dm;

.field public final j:Lio/appmetrica/analytics/impl/rd;

.field public final k:Lio/appmetrica/analytics/impl/E9;


# direct methods
.method public constructor <init>()V
    .locals 12

    new-instance v1, Lio/appmetrica/analytics/impl/ib;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/ib;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/ya;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/ya;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/X9;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/X9;-><init>()V

    new-instance v4, Lio/appmetrica/analytics/impl/Ei;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Ei;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/ze;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/ze;-><init>()V

    new-instance v6, Lio/appmetrica/analytics/impl/Gm;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/Gm;-><init>()V

    new-instance v7, Lio/appmetrica/analytics/impl/h3;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/h3;-><init>()V

    new-instance v8, Lio/appmetrica/analytics/impl/p2;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/p2;-><init>()V

    new-instance v9, Lio/appmetrica/analytics/impl/Dm;

    invoke-direct {v9}, Lio/appmetrica/analytics/impl/Dm;-><init>()V

    new-instance v10, Lio/appmetrica/analytics/impl/rd;

    invoke-direct {v10}, Lio/appmetrica/analytics/impl/rd;-><init>()V

    new-instance v11, Lio/appmetrica/analytics/impl/E9;

    invoke-direct {v11}, Lio/appmetrica/analytics/impl/E9;-><init>()V

    move-object v0, p0

    invoke-direct/range {v0 .. v11}, Lio/appmetrica/analytics/impl/Xl;-><init>(Lio/appmetrica/analytics/impl/ib;Lio/appmetrica/analytics/impl/ya;Lio/appmetrica/analytics/impl/X9;Lio/appmetrica/analytics/impl/Ei;Lio/appmetrica/analytics/impl/ze;Lio/appmetrica/analytics/impl/Gm;Lio/appmetrica/analytics/impl/h3;Lio/appmetrica/analytics/impl/p2;Lio/appmetrica/analytics/impl/Dm;Lio/appmetrica/analytics/impl/rd;Lio/appmetrica/analytics/impl/E9;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/ib;Lio/appmetrica/analytics/impl/ya;Lio/appmetrica/analytics/impl/X9;Lio/appmetrica/analytics/impl/Ei;Lio/appmetrica/analytics/impl/ze;Lio/appmetrica/analytics/impl/Gm;Lio/appmetrica/analytics/impl/h3;Lio/appmetrica/analytics/impl/p2;Lio/appmetrica/analytics/impl/Dm;Lio/appmetrica/analytics/impl/rd;Lio/appmetrica/analytics/impl/E9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Xl;->a:Lio/appmetrica/analytics/impl/ya;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Xl;->b:Lio/appmetrica/analytics/impl/X9;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Xl;->c:Lio/appmetrica/analytics/impl/Ei;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Xl;->d:Lio/appmetrica/analytics/impl/ze;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/Xl;->e:Lio/appmetrica/analytics/impl/Gm;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/Xl;->f:Lio/appmetrica/analytics/impl/h3;

    iput-object p8, p0, Lio/appmetrica/analytics/impl/Xl;->g:Lio/appmetrica/analytics/impl/p2;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Xl;->h:Lio/appmetrica/analytics/impl/ib;

    iput-object p9, p0, Lio/appmetrica/analytics/impl/Xl;->i:Lio/appmetrica/analytics/impl/Dm;

    iput-object p10, p0, Lio/appmetrica/analytics/impl/Xl;->j:Lio/appmetrica/analytics/impl/rd;

    iput-object p11, p0, Lio/appmetrica/analytics/impl/Xl;->k:Lio/appmetrica/analytics/impl/E9;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/gb;)V
    .locals 11

    .prologue
    const-string v0, "\ufa5b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\ufa5c"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufa5d"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const/4 v3, 0x0

    const-string v4, "\ufa5e"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v2, :cond_0

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v5, "\ufa5f"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v5, "\ufa60"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->g:Ljava/lang/String;

    :cond_0
    const-string v2, "\ufa61"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    check-cast v5, Lorg/json/JSONObject;

    const-string v2, "\ufa62"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v5, "\ufa63"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v2, :cond_3

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v7

    :cond_1
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    if-eqz v9, :cond_1

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-static {v6}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->j:Ljava/lang/String;

    :cond_3
    const-string v2, "\ufa64"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const/4 v6, 0x0

    const-string v7, ""

    if-eqz v2, :cond_4

    const-string v8, "\ufa65"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_4

    const-string v8, "\ufa66"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-virtual {v2, v5, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_4
    move-object v2, v7

    :goto_1
    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->m:Ljava/lang/String;

    const-string v2, "\ufa67"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_5

    :try_start_1
    const-string v5, "\ufa68"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->l:Ljava/lang/Long;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    :cond_5
    new-instance v2, Lio/appmetrica/analytics/impl/um;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/um;-><init>()V

    const-string v5, "\ufa69"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    if-eqz v5, :cond_6

    iget-wide v8, v2, Lio/appmetrica/analytics/impl/um;->a:J

    const-string v10, "\ufa6a"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v5, v10, v8, v9}, Lio/appmetrica/analytics/coreutils/internal/parsing/RemoteConfigJsonUtils;->extractMillisFromSecondsOrDefault(Lorg/json/JSONObject;Ljava/lang/String;J)J

    move-result-wide v8

    iput-wide v8, v2, Lio/appmetrica/analytics/impl/um;->a:J

    :cond_6
    iget-object v5, p0, Lio/appmetrica/analytics/impl/Xl;->e:Lio/appmetrica/analytics/impl/Gm;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Lio/appmetrica/analytics/impl/Fm;

    iget-wide v8, v2, Lio/appmetrica/analytics/impl/um;->a:J

    invoke-direct {v5, v8, v9}, Lio/appmetrica/analytics/impl/Fm;-><init>(J)V

    iput-object v5, p1, Lio/appmetrica/analytics/impl/cm;->p:Lio/appmetrica/analytics/impl/Fm;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Xl;->b:Lio/appmetrica/analytics/impl/X9;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/qm;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/qm;-><init>()V

    :try_start_2
    const-string v5, "\ufa6b"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    invoke-virtual {p2, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    :try_start_4
    check-cast v8, Lorg/json/JSONObject;

    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    if-eqz v5, :cond_8

    new-instance v8, Lio/appmetrica/analytics/impl/k4;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/k4;-><init>()V

    iget-boolean v9, v2, Lio/appmetrica/analytics/impl/qm;->a:Z

    invoke-static {v5, v1, v9}, Lio/appmetrica/analytics/impl/X9;->a(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v9

    iput-boolean v9, v8, Lio/appmetrica/analytics/impl/k4;->a:Z

    const-string v9, "\ufa6c"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-boolean v10, v2, Lio/appmetrica/analytics/impl/qm;->b:Z

    invoke-static {v5, v9, v10}, Lio/appmetrica/analytics/impl/X9;->a(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v9

    iput-boolean v9, v8, Lio/appmetrica/analytics/impl/k4;->b:Z

    const-string v9, "\ufa6d"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-boolean v10, v2, Lio/appmetrica/analytics/impl/qm;->c:Z

    invoke-static {v5, v9, v10}, Lio/appmetrica/analytics/impl/X9;->a(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v9

    iput-boolean v9, v8, Lio/appmetrica/analytics/impl/k4;->c:Z

    const-string v9, "\ufa6e"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-boolean v10, v2, Lio/appmetrica/analytics/impl/qm;->d:Z

    invoke-static {v5, v9, v10}, Lio/appmetrica/analytics/impl/X9;->a(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v9

    iput-boolean v9, v8, Lio/appmetrica/analytics/impl/k4;->d:Z

    const-string v9, "\ufa6f"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-boolean v2, v2, Lio/appmetrica/analytics/impl/qm;->e:Z

    invoke-static {v5, v9, v2}, Lio/appmetrica/analytics/impl/X9;->a(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, v8, Lio/appmetrica/analytics/impl/k4;->e:Z

    const-string v2, "\ufa70"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v5, "\ufa71"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    goto :goto_2

    :cond_7
    move-object v2, v3

    :goto_2
    iput-object v2, v8, Lio/appmetrica/analytics/impl/k4;->f:Ljava/lang/Boolean;

    new-instance v2, Lio/appmetrica/analytics/impl/m4;

    invoke-direct {v2, v8}, Lio/appmetrica/analytics/impl/m4;-><init>(Lio/appmetrica/analytics/impl/k4;)V

    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->b:Lio/appmetrica/analytics/impl/m4;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    :cond_8
    iget-object v2, p0, Lio/appmetrica/analytics/impl/Xl;->a:Lio/appmetrica/analytics/impl/ya;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_5
    const-string v2, "\ufa72"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    :try_start_6
    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :catchall_4
    :try_start_7
    check-cast v5, Lorg/json/JSONObject;

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_10

    const-string v4, "\ufa73"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    :try_start_8
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v4

    invoke-virtual {v4, v6}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_3

    :catchall_5
    move-object v4, v7

    :goto_3
    :try_start_9
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_9

    iput-object v4, p1, Lio/appmetrica/analytics/impl/cm;->d:Ljava/lang/String;

    :cond_9
    const-string v4, "\ufa74"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lio/appmetrica/analytics/impl/ya;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-static {v4}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v5

    if-nez v5, :cond_a

    iput-object v4, p1, Lio/appmetrica/analytics/impl/cm;->e:Ljava/util/List;

    :cond_a
    const-string v4, "\ufa75"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    :try_start_a
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-virtual {v0, v6}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v7
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    :catchall_6
    :try_start_b
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_b

    iput-object v7, p1, Lio/appmetrica/analytics/impl/cm;->f:Ljava/lang/String;

    :cond_b
    const-string v0, "\ufa76"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lio/appmetrica/analytics/impl/ya;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v4

    if-nez v4, :cond_c

    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->c:Ljava/util/List;

    :cond_c
    const-string v0, "\ufa77"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lio/appmetrica/analytics/impl/ya;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v4

    if-nez v4, :cond_d

    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->n:Ljava/util/List;

    :cond_d
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v4

    :cond_e
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v6, Lio/appmetrica/analytics/impl/ya;->a:Ljava/util/HashSet;

    invoke-virtual {v6, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_e

    invoke-static {v2, v5}, Lio/appmetrica/analytics/impl/ya;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v6

    if-eqz v6, :cond_e

    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_f
    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->o:Ljava/util/Map;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    :catchall_7
    :cond_10
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->c:Lio/appmetrica/analytics/impl/Ei;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/appmetrica/analytics/impl/vm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vm;-><init>()V

    const-string v2, "\ufa78"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    iget v4, v0, Lio/appmetrica/analytics/impl/vm;->w:I

    iget v5, v0, Lio/appmetrica/analytics/impl/vm;->x:I

    if-eqz v2, :cond_11

    const-string v5, "\ufa79"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v4

    iget v0, v0, Lio/appmetrica/analytics/impl/vm;->x:I

    const-string v5, "\ufa7a"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    :cond_11
    new-instance v0, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    invoke-direct {v0, v4, v5}, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;-><init>(II)V

    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->q:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->d:Lio/appmetrica/analytics/impl/ze;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/cm;->b:Lio/appmetrica/analytics/impl/m4;

    iget-boolean v0, v0, Lio/appmetrica/analytics/impl/m4;->a:Z

    if-eqz v0, :cond_13

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/sm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/sm;-><init>()V

    if-eqz v0, :cond_12

    iget-wide v4, v1, Lio/appmetrica/analytics/impl/sm;->a:J

    const-string v2, "\ufa7b"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v4

    iget-wide v1, v1, Lio/appmetrica/analytics/impl/sm;->b:J

    const-string v6, "\ufa7c"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6, v1, v2}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v0

    goto :goto_5

    :cond_12
    iget-wide v4, v1, Lio/appmetrica/analytics/impl/sm;->a:J

    iget-wide v0, v1, Lio/appmetrica/analytics/impl/sm;->b:J

    :goto_5
    new-instance v2, Lio/appmetrica/analytics/impl/xe;

    invoke-direct {v2, v4, v5, v0, v1}, Lio/appmetrica/analytics/impl/xe;-><init>(JJ)V

    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->k:Lio/appmetrica/analytics/impl/xe;

    :cond_13
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->f:Lio/appmetrica/analytics/impl/h3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/nm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/nm;-><init>()V

    const-string v2, "\ufa7d"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_14

    iget-wide v4, v1, Lio/appmetrica/analytics/impl/nm;->a:J

    const-string v6, "\ufa7e"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6, v4, v5}, Lio/appmetrica/analytics/coreutils/internal/parsing/RemoteConfigJsonUtils;->extractMillisFromSecondsOrDefault(Lorg/json/JSONObject;Ljava/lang/String;J)J

    move-result-wide v4

    iput-wide v4, v1, Lio/appmetrica/analytics/impl/nm;->a:J

    :cond_14
    iget-object v0, v0, Lio/appmetrica/analytics/impl/h3;->a:Lio/appmetrica/analytics/impl/g3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/appmetrica/analytics/impl/e3;

    iget-wide v1, v1, Lio/appmetrica/analytics/impl/nm;->a:J

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/e3;-><init>(J)V

    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->r:Lio/appmetrica/analytics/impl/e3;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->g:Lio/appmetrica/analytics/impl/p2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, Lio/appmetrica/analytics/impl/p2;->a(Lio/appmetrica/analytics/impl/cm;Lorg/json/JSONObject;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->i:Lio/appmetrica/analytics/impl/Dm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "\ufa7f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    new-instance v2, Lio/appmetrica/analytics/impl/tm;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/tm;-><init>()V

    const-string v4, "\ufa80"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4, v3}, Lio/appmetrica/analytics/impl/hb;->a(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v2, Lio/appmetrica/analytics/impl/tm;->a:I

    :cond_15
    iget-object v0, v0, Lio/appmetrica/analytics/impl/Dm;->a:Lio/appmetrica/analytics/impl/Cm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/appmetrica/analytics/impl/Bm;

    iget v1, v2, Lio/appmetrica/analytics/impl/tm;->a:I

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Bm;-><init>(I)V

    iput-object v0, p1, Lio/appmetrica/analytics/impl/cm;->t:Lio/appmetrica/analytics/impl/Bm;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->j:Lio/appmetrica/analytics/impl/rd;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/rd;->a:Lio/appmetrica/analytics/impl/wk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/wk;->c()Ljava/util/Map;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/qd;

    invoke-direct {v1, p2}, Lio/appmetrica/analytics/impl/qd;-><init>(Lio/appmetrica/analytics/impl/gb;)V

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_16
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-virtual {v1, v3}, Lio/appmetrica/analytics/impl/qd;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_16

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_17
    iput-object v2, p1, Lio/appmetrica/analytics/impl/cm;->u:Ljava/util/Map;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Xl;->k:Lio/appmetrica/analytics/impl/E9;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/E9;->a:Lio/appmetrica/analytics/impl/D9;

    new-instance v1, Lio/appmetrica/analytics/impl/pm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/pm;-><init>()V

    const-string v2, "\ufa81"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_18

    iget-wide v2, v1, Lio/appmetrica/analytics/impl/pm;->a:J

    const-string v4, "\ufa82"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {p2, v4, v2, v3}, Lio/appmetrica/analytics/coreutils/internal/parsing/RemoteConfigJsonUtils;->extractMillisFromSecondsOrDefault(Lorg/json/JSONObject;Ljava/lang/String;J)J

    move-result-wide v2

    iput-wide v2, v1, Lio/appmetrica/analytics/impl/pm;->a:J

    :cond_18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lio/appmetrica/analytics/impl/C9;

    iget-wide v0, v1, Lio/appmetrica/analytics/impl/pm;->a:J

    invoke-direct {p2, v0, v1}, Lio/appmetrica/analytics/impl/C9;-><init>(J)V

    iput-object p2, p1, Lio/appmetrica/analytics/impl/cm;->v:Lio/appmetrica/analytics/impl/C9;

    return-void
.end method
