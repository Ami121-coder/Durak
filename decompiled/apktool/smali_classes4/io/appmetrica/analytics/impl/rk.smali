.class public final Lio/appmetrica/analytics/impl/rk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Jc;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Landroid/database/sqlite/SQLiteDatabase;)Z
    .locals 0

    const/4 p0, 0x1

    return p0
.end method

.method public static b(Landroid/content/Context;)V
    .locals 8

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/qk;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/qk;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/pk;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/pk;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/rq;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/rq;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/qa;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/qa;-><init>(Z)V

    new-instance v5, Lio/appmetrica/analytics/impl/hn;

    invoke-direct {v5, v1, v1, v3, v2}, Lio/appmetrica/analytics/impl/hn;-><init>(Lio/appmetrica/analytics/coreapi/internal/db/DatabaseScript;Lio/appmetrica/analytics/coreapi/internal/db/DatabaseScript;Lio/appmetrica/analytics/impl/qa;Lio/appmetrica/analytics/impl/in;)V

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->B()Lio/appmetrica/analytics/impl/xk;

    move-result-object v1

    monitor-enter v1

    :try_start_0
    new-instance v2, Lio/appmetrica/analytics/impl/Z6;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/xk;->a:Lio/appmetrica/analytics/impl/b7;

    new-instance v6, Lio/appmetrica/analytics/impl/a7;

    iget-object v7, v3, Lio/appmetrica/analytics/impl/b7;->a:Lio/appmetrica/analytics/impl/J6;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/b7;->b:Ljava/util/ArrayList;

    invoke-direct {v6, v7, v3, v4}, Lio/appmetrica/analytics/impl/a7;-><init>(Lio/appmetrica/analytics/impl/J6;Ljava/util/ArrayList;Z)V

    invoke-virtual {v6, p0, v0}, Lio/appmetrica/analytics/impl/a7;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/Y6;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v3

    invoke-direct {v2, p0, v0, v5, v3}, Lio/appmetrica/analytics/impl/Z6;-><init>(Landroid/content/Context;Ljava/lang/String;Lio/appmetrica/analytics/impl/hn;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    new-instance v0, Lio/appmetrica/analytics/impl/T2;

    new-instance v1, Lio/appmetrica/analytics/impl/pl;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/pl;-><init>(Lio/appmetrica/analytics/impl/Z6;)V

    const-string v2, "\ufcfc"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/T2;-><init>(Lio/appmetrica/analytics/impl/z6;Ljava/lang/String;)V

    const-string v1, "\ufcfd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/T2;->get(Ljava/lang/String;)[B

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->B()Lio/appmetrica/analytics/impl/xk;

    move-result-object v1

    invoke-virtual {v1, p0}, Lio/appmetrica/analytics/impl/xk;->c(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    move-result-object p0

    const-string v1, "\ufcfd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0, v1, v0}, Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;->insert(Ljava/lang/String;[B)V

    :cond_0
    return-void

    :catchall_0
    move-exception p0

    monitor-exit v1

    throw p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 4

    const-class v0, Lio/appmetrica/analytics/impl/im;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Om;->a(Ljava/lang/Class;)Lio/appmetrica/analytics/impl/Pm;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Qm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qm;->b(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/Qm;->a(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;)Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    move-result-object v0

    invoke-interface {v0}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->read()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/im;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/im;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;

    move-result-object v1

    const-wide/16 v2, 0x0

    iput-wide v2, v1, Lio/appmetrica/analytics/impl/hm;->o:J

    new-instance v2, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v2, v1}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-interface {v0, v2}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->save(Ljava/lang/Object;)V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/rk;->b(Landroid/content/Context;)V

    return-void
.end method
