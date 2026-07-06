.class public final Lio/appmetrica/analytics/impl/I6;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/I6;->a:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    return-void
.end method


# virtual methods
.method public final a(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;ILjava/lang/String;Z)Lio/appmetrica/analytics/impl/G6;
    .locals 15

    .prologue
    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-string v6, "\uf7b2"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    :try_start_0
    const-string v0, "\uf7b3"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v8, 0x5

    new-array v8, v8, [Ljava/lang/Object;

    const-string v9, "\uf7b4"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v8, v5

    const-string v9, "\uf7b5"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v8, v4

    const-string v9, "\uf7b6"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x2

    aput-object v9, v8, v10

    const-string v9, "\uf7b2"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x3

    aput-object v9, v8, v10

    const/4 v9, 0x4

    aput-object v2, v8, v9

    invoke-static {v0, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v8, :cond_0

    :try_start_1
    invoke-interface {v8}, Landroid/database/Cursor;->getCount()I

    move-result v0

    if-lez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {v8}, Landroid/database/Cursor;->getCount()I

    move-result v9

    invoke-direct {v0, v9}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    move-result v9

    if-eqz v9, :cond_1

    new-instance v9, Landroid/content/ContentValues;

    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v8, v9}, Landroid/database/DatabaseUtils;->cursorRowToContentValues(Landroid/database/Cursor;Landroid/content/ContentValues;)V

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    move-object v0, v7

    :cond_1
    invoke-static {v8}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    goto :goto_2

    :catchall_1
    move-exception v0

    move-object v8, v7

    :goto_1
    :try_start_2
    sget-object v9, Lio/appmetrica/analytics/impl/nj;->a:Lio/appmetrica/analytics/impl/Pj;

    const-string v10, "\uf7b7"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Lio/appmetrica/analytics/impl/oj;

    invoke-direct {v11, v10, v0}, Lio/appmetrica/analytics/impl/oj;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v9, v11}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    invoke-static {v8}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    move-object v0, v7

    :goto_2
    :try_start_3
    invoke-virtual {v1, v6, v2, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-eq v5, v1, :cond_3

    :cond_2
    move-object v2, p0

    goto/16 :goto_8

    :cond_3
    if-eqz p5, :cond_2

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/oa;->f:Lio/appmetrica/analytics/impl/lj;

    if-eqz v3, :cond_2

    if-eqz v1, :cond_2

    move-object v2, p0

    iget-object v6, v2, Lio/appmetrica/analytics/impl/I6;->a:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    monitor-enter v1

    :try_start_4
    iget-object v8, v1, Lio/appmetrica/analytics/impl/lj;->c:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/appmetrica/analytics/impl/jj;

    if-nez v8, :cond_4

    new-instance v8, Lio/appmetrica/analytics/impl/jj;

    iget-object v9, v1, Lio/appmetrica/analytics/impl/lj;->b:Landroid/content/Context;

    iget-object v10, v1, Lio/appmetrica/analytics/impl/lj;->a:Lio/appmetrica/analytics/impl/mj;

    invoke-direct {v8, v3, v9, v6, v10}, Lio/appmetrica/analytics/impl/jj;-><init>(Ljava/lang/String;Landroid/content/Context;Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;Lio/appmetrica/analytics/impl/mj;)V

    iget-object v6, v1, Lio/appmetrica/analytics/impl/lj;->c:Ljava/util/HashMap;

    invoke-virtual {v6, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    goto/16 :goto_7

    :cond_4
    :goto_3
    monitor-exit v1

    :try_start_5
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    new-instance v6, Lorg/json/JSONArray;

    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    new-instance v9, Lorg/json/JSONArray;

    invoke-direct {v9}, Lorg/json/JSONArray;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_5
    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/content/ContentValues;

    const-string v12, "\uf7b4"

    invoke-static {v12}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v12

    const-string v13, "\uf7b5"

    invoke-static {v13}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v11

    if-eqz v12, :cond_5

    if-eqz v11, :cond_5

    invoke-virtual {v6, v12}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    invoke-static {v11}, Lio/appmetrica/analytics/impl/cb;->a(I)Lio/appmetrica/analytics/impl/cb;

    move-result-object v11

    if-nez v11, :cond_6

    sget-object v11, Lio/appmetrica/analytics/impl/Of;->a:Ljava/util/Map;

    move-object v11, v7

    goto :goto_5

    :cond_6
    sget-object v12, Lio/appmetrica/analytics/impl/Of;->c:Ljava/util/Map;

    invoke-interface {v12, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    :goto_5
    invoke-virtual {v9, v11}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_4

    :cond_7
    const-string v10, "\uf7b4"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    const-string v10, "\uf7b8"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v6, v10, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    const-string v9, "\uf7b9"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static/range {p3 .. p3}, Lio/appmetrica/analytics/impl/H6;->a(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v6, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    const-string v9, "\uf7ba"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    const-string v6, "\uf7bb"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v1

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    const-string v9, "\uf7bc"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-static/range {p4 .. p4}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v14

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v10

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v1, Lio/appmetrica/analytics/impl/N3;

    const-string v11, ""

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/4 v13, 0x0

    const/16 v12, 0x3002

    move-object v9, v1

    invoke-direct/range {v9 .. v14}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_6

    :catchall_4
    move-object v1, v7

    :goto_6
    if-eqz v1, :cond_8

    iget-object v3, v8, Lio/appmetrica/analytics/impl/jj;->c:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    if-eqz v3, :cond_8

    :try_start_6
    new-instance v3, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v6, v8, Lio/appmetrica/analytics/impl/jj;->a:Ljava/lang/String;

    invoke-direct {v3, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Ljava/lang/String;)V

    iget-object v6, v8, Lio/appmetrica/analytics/impl/jj;->c:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    invoke-virtual {v3, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setReporterType(Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;)V

    iget-object v6, v8, Lio/appmetrica/analytics/impl/jj;->d:Lio/appmetrica/analytics/impl/mj;

    new-instance v9, Lio/appmetrica/analytics/impl/Eh;

    new-instance v10, Lio/appmetrica/analytics/impl/Af;

    iget-object v11, v8, Lio/appmetrica/analytics/impl/jj;->b:Landroid/content/Context;

    invoke-direct {v10, v11, v7}, Lio/appmetrica/analytics/impl/Af;-><init>(Landroid/content/Context;Landroid/os/ResultReceiver;)V

    new-instance v11, Lio/appmetrica/analytics/impl/E8;

    new-instance v12, Lio/appmetrica/analytics/impl/ql;

    iget-object v8, v8, Lio/appmetrica/analytics/impl/jj;->a:Ljava/lang/String;

    invoke-static {v8}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v8

    const-string v13, "\uf7bd"

    invoke-static {v13}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-direct {v12, v8, v13}, Lio/appmetrica/analytics/impl/ql;-><init>(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Ljava/lang/String;)V

    invoke-direct {v11, v12}, Lio/appmetrica/analytics/impl/E8;-><init>(Lio/appmetrica/analytics/impl/ql;)V

    invoke-direct {v9, v10, v3, v11, v7}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    invoke-virtual {v9}, Lio/appmetrica/analytics/impl/Eh;->c()Landroid/os/Bundle;

    move-result-object v3

    invoke-virtual {v1, v3}, Lio/appmetrica/analytics/impl/Q5;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v1

    iget-object v3, v6, Lio/appmetrica/analytics/impl/mj;->a:Lio/appmetrica/analytics/impl/B1;

    check-cast v3, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v3, v4, v1}, Lio/appmetrica/analytics/impl/C1;->reportData(ILandroid/os/Bundle;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto :goto_8

    :goto_7
    monitor-exit v1

    throw v0

    :catchall_5
    :cond_8
    :goto_8
    new-instance v1, Lio/appmetrica/analytics/impl/G6;

    invoke-direct {v1, v0, v5}, Lio/appmetrica/analytics/impl/G6;-><init>(Ljava/util/ArrayList;I)V

    return-object v1

    :catchall_6
    move-exception v0

    move-object v2, p0

    invoke-static {v8}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    throw v0
.end method
