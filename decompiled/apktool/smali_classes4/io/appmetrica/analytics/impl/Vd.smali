.class public final Lio/appmetrica/analytics/impl/Vd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lio/appmetrica/analytics/impl/Vd;

.field public static final b:Ljava/util/LinkedHashMap;

.field public static final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/Vd;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Vd;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/Vd;->a:Lio/appmetrica/analytics/impl/Vd;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/Vd;->b:Ljava/util/LinkedHashMap;

    const-string v0, "\uf9f2"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\uf9f3"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\uf9f4"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0, v1}, Lio/appmetrica/analytics/coreutils/internal/network/UserAgent;->getFor(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/Vd;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/Y4;)Lio/appmetrica/analytics/networktasks/internal/NetworkTask;
    .locals 19

    move-object/from16 v1, p0

    new-instance v10, Lio/appmetrica/analytics/networktasks/internal/AESRSARequestBodyEncrypter;

    invoke-direct {v10}, Lio/appmetrica/analytics/networktasks/internal/AESRSARequestBodyEncrypter;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/Yg;

    invoke-direct {v2, v10}, Lio/appmetrica/analytics/impl/Yg;-><init>(Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V

    new-instance v3, Lio/appmetrica/analytics/impl/zb;

    invoke-direct {v3, v1}, Lio/appmetrica/analytics/impl/zb;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    new-instance v18, Lio/appmetrica/analytics/networktasks/internal/NetworkTask;

    new-instance v12, Lio/appmetrica/analytics/coreutils/internal/executors/BlockingExecutor;

    invoke-direct {v12}, Lio/appmetrica/analytics/coreutils/internal/executors/BlockingExecutor;-><init>()V

    new-instance v13, Lio/appmetrica/analytics/impl/q5;

    iget-object v0, v1, Lio/appmetrica/analytics/impl/Y4;->a:Landroid/content/Context;

    invoke-direct {v13, v0}, Lio/appmetrica/analytics/impl/q5;-><init>(Landroid/content/Context;)V

    new-instance v14, Lio/appmetrica/analytics/networktasks/internal/AllHostsExponentialBackoffPolicy;

    sget-object v0, Lio/appmetrica/analytics/impl/Vd;->a:Lio/appmetrica/analytics/impl/Vd;

    sget-object v4, Lio/appmetrica/analytics/impl/Td;->a:Lio/appmetrica/analytics/impl/Td;

    invoke-virtual {v0, v4}, Lio/appmetrica/analytics/impl/Vd;->a(Lio/appmetrica/analytics/impl/Td;)Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;

    move-result-object v0

    invoke-direct {v14, v0}, Lio/appmetrica/analytics/networktasks/internal/AllHostsExponentialBackoffPolicy;-><init>(Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;)V

    new-instance v15, Lio/appmetrica/analytics/impl/th;

    new-instance v4, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    invoke-direct {v4, v2, v3}, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;-><init>(Lio/appmetrica/analytics/networktasks/internal/IParamsAppender;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V

    new-instance v5, Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    invoke-direct {v5}, Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;-><init>()V

    new-instance v6, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    new-instance v0, Lio/appmetrica/analytics/networktasks/internal/DefaultResponseValidityChecker;

    invoke-direct {v0}, Lio/appmetrica/analytics/networktasks/internal/DefaultResponseValidityChecker;-><init>()V

    invoke-direct {v6, v0}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;-><init>(Lio/appmetrica/analytics/networktasks/internal/ResponseValidityChecker;)V

    invoke-virtual/range {p0 .. p0}, Lio/appmetrica/analytics/impl/Y4;->i()Lio/appmetrica/analytics/impl/M6;

    move-result-object v7

    invoke-virtual/range {p0 .. p0}, Lio/appmetrica/analytics/impl/Y4;->p()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v8

    invoke-virtual/range {p0 .. p0}, Lio/appmetrica/analytics/impl/Y4;->u()Lio/appmetrica/analytics/impl/wo;

    move-result-object v9

    move-object v0, v15

    invoke-direct/range {v0 .. v10}, Lio/appmetrica/analytics/impl/th;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/impl/M6;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V

    new-instance v0, Lio/appmetrica/analytics/impl/jo;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/jo;-><init>()V

    invoke-static {v0}, La7/r;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    sget-object v17, Lio/appmetrica/analytics/impl/Vd;->c:Ljava/lang/String;

    move-object/from16 v11, v18

    invoke-direct/range {v11 .. v17}, Lio/appmetrica/analytics/networktasks/internal/NetworkTask;-><init>(Ljava/util/concurrent/Executor;Lio/appmetrica/analytics/coreapi/internal/io/IExecutionPolicy;Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffPolicy;Lio/appmetrica/analytics/networktasks/internal/UnderlyingNetworkTask;Ljava/util/List;Ljava/lang/String;)V

    return-object v18
.end method


# virtual methods
.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/Td;)Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    sget-object v0, Lio/appmetrica/analytics/impl/Vd;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;

    new-instance v2, Lio/appmetrica/analytics/impl/xa;

    sget-object v3, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/oa;->y()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v3

    invoke-direct {v2, v3, p1}, Lio/appmetrica/analytics/impl/xa;-><init>(Lio/appmetrica/analytics/impl/Ye;Lio/appmetrica/analytics/impl/Td;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;-><init>(Lio/appmetrica/analytics/networktasks/internal/HostRetryInfoProvider;Ljava/lang/String;)V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    check-cast v1, Lio/appmetrica/analytics/networktasks/internal/ExponentialBackoffDataHolder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
