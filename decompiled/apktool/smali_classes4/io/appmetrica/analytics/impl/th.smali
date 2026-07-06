.class public final Lio/appmetrica/analytics/impl/th;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/networktasks/internal/UnderlyingNetworkTask;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Y4;

.field public final b:Ljava/util/LinkedHashMap;

.field public c:Lio/appmetrica/analytics/impl/m7;

.field public d:Lio/appmetrica/analytics/impl/k9;

.field public final e:Lio/appmetrica/analytics/impl/M6;

.field public f:Ljava/util/List;

.field public g:I

.field public h:I

.field public i:I

.field public j:Lio/appmetrica/analytics/impl/sh;

.field public final k:Lio/appmetrica/analytics/impl/a3;

.field public final l:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

.field public final m:Lio/appmetrica/analytics/impl/wo;

.field public final n:Lio/appmetrica/analytics/impl/Sa;

.field public final o:Lio/appmetrica/analytics/impl/Yg;

.field public final p:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

.field public final q:Lio/appmetrica/analytics/impl/zb;

.field public final r:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

.field public final s:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

.field public final t:Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

.field public u:I

.field public v:Z


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/impl/M6;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V
    .locals 13

    new-instance v7, Lio/appmetrica/analytics/impl/a3;

    const v0, 0xfa000

    const-string v1, "\ufd2d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, p8

    invoke-direct {v7, v0, v1, v2}, Lio/appmetrica/analytics/impl/a3;-><init>(ILjava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/y1;->a()Lio/appmetrica/analytics/impl/Pj;

    move-result-object v8

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v3, p7

    move-object v4, p2

    move-object/from16 v5, p9

    move-object/from16 v6, p3

    move-object/from16 v9, p4

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    move-object/from16 v12, p10

    invoke-direct/range {v0 .. v12}, Lio/appmetrica/analytics/impl/th;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/M6;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/impl/a3;Lio/appmetrica/analytics/impl/Pj;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Y4;",
            "Lio/appmetrica/analytics/impl/Yg;",
            "Lio/appmetrica/analytics/impl/zb;",
            "Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer<",
            "Lio/appmetrica/analytics/impl/jh;",
            ">;",
            "Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;",
            "Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;",
            "Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Y4;->i()Lio/appmetrica/analytics/impl/M6;

    move-result-object v7

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Y4;->p()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v8

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Y4;->u()Lio/appmetrica/analytics/impl/wo;

    move-result-object v9

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v10, p7

    invoke-direct/range {v0 .. v10}, Lio/appmetrica/analytics/impl/th;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/impl/M6;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/M6;Lio/appmetrica/analytics/impl/Yg;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/impl/zb;Lio/appmetrica/analytics/impl/a3;Lio/appmetrica/analytics/impl/Pj;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;)V
    .locals 9

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->b:Ljava/util/LinkedHashMap;

    const/4 v1, 0x0

    iput v1, v0, Lio/appmetrica/analytics/impl/th;->g:I

    iput v1, v0, Lio/appmetrica/analytics/impl/th;->h:I

    const/4 v2, -0x1

    iput v2, v0, Lio/appmetrica/analytics/impl/th;->i:I

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/th;->v:Z

    new-instance v1, Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

    new-instance v5, Lio/appmetrica/analytics/coreutils/internal/io/GZIPCompressor;

    invoke-direct {v5}, Lio/appmetrica/analytics/coreutils/internal/io/GZIPCompressor;-><init>()V

    new-instance v8, Lio/appmetrica/analytics/networktasks/internal/DefaultNetworkResponseHandler;

    invoke-direct {v8}, Lio/appmetrica/analytics/networktasks/internal/DefaultNetworkResponseHandler;-><init>()V

    move-object v3, v1

    move-object/from16 v4, p12

    move-object/from16 v6, p10

    move-object/from16 v7, p11

    invoke-direct/range {v3 .. v8}, Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;-><init>(Lio/appmetrica/analytics/networktasks/internal/RequestBodyEncrypter;Lio/appmetrica/analytics/coreapi/internal/io/Compressor;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/NetworkResponseHandler;)V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->t:Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

    move-object v1, p4

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->o:Lio/appmetrica/analytics/impl/Yg;

    move-object v1, p1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    move-object v1, p3

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->e:Lio/appmetrica/analytics/impl/M6;

    move-object v1, p2

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->l:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-object/from16 v1, p7

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->k:Lio/appmetrica/analytics/impl/a3;

    move-object v1, p5

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->m:Lio/appmetrica/analytics/impl/wo;

    move-object v1, p6

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->q:Lio/appmetrica/analytics/impl/zb;

    move-object/from16 v1, p8

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->n:Lio/appmetrica/analytics/impl/Sa;

    move-object/from16 v1, p10

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->r:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    move-object/from16 v1, p11

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->s:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    move-object/from16 v1, p9

    iput-object v1, v0, Lio/appmetrica/analytics/impl/th;->p:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    return-void
.end method

.method public static a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/i0;
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/g7;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v1}, Lio/appmetrica/analytics/impl/g7;-><init>(Lio/appmetrica/analytics/impl/d7;ILkotlin/jvm/internal/i;)V

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/g7;->a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/f7;

    move-result-object p0

    new-instance v0, Lio/appmetrica/analytics/impl/i0;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/f7;->g:Lio/appmetrica/analytics/impl/e7;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/e7;->g:Ljava/lang/String;

    const-string v2, ""

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/f7;->g:Lio/appmetrica/analytics/impl/e7;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/e7;->h:Ljava/lang/Long;

    const-wide/16 v2, 0x0

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {p0, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Long;

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-direct {v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/i0;-><init>(Ljava/lang/String;J)V

    return-object v0
.end method

.method public static a(Lorg/json/JSONObject;)[Lio/appmetrica/analytics/impl/Z8;
    .locals 5

    .prologue
    invoke-virtual {p0}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_1

    new-array v0, v0, [Lio/appmetrica/analytics/impl/Z8;

    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    :try_start_0
    new-instance v4, Lio/appmetrica/analytics/impl/Z8;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Z8;-><init>()V

    iput-object v3, v4, Lio/appmetrica/analytics/impl/Z8;->a:Ljava/lang/String;

    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v4, Lio/appmetrica/analytics/impl/Z8;->b:Ljava/lang/String;

    aput-object v4, v0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a()Landroid/database/Cursor;
    .locals 12

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->e:Lio/appmetrica/analytics/impl/M6;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->b:Ljava/util/LinkedHashMap;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget-object v2, v0, Lio/appmetrica/analytics/impl/M6;->c:Lio/appmetrica/analytics/impl/Z6;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/Z6;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    if-eqz v3, :cond_0

    const-string v4, "\ufd2e"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1}, Lio/appmetrica/analytics/impl/M6;->a(Ljava/util/LinkedHashMap;)Ljava/lang/String;

    move-result-object v6

    const-wide/16 v7, 0x0

    invoke-static {v7, v8}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Lio/appmetrica/analytics/impl/M6;->a([Ljava/lang/String;Ljava/util/LinkedHashMap;)[Ljava/lang/String;

    move-result-object v7

    const-string v10, "\ufd2f"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-virtual/range {v3 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-object v1
.end method

.method public final a(JLio/appmetrica/analytics/impl/Uk;)Landroid/database/Cursor;
    .locals 11

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->e:Lio/appmetrica/analytics/impl/M6;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/M6;->c:Lio/appmetrica/analytics/impl/Z6;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Z6;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "\ufd30"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "\ufd31"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    iget p2, p3, Lio/appmetrica/analytics/impl/Uk;->a:I

    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p2

    filled-new-array {p1, p2}, [Ljava/lang/String;

    move-result-object v6

    const-string v9, "\ufd32"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v2 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object p2, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {p2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/sh;Ljava/util/List;Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/k9;
    .locals 4

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/k9;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/k9;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/c9;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/c9;-><init>()V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/th;->c:Lio/appmetrica/analytics/impl/m7;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/m7;->b:Ljava/lang/String;

    invoke-virtual {p3}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getUuid()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefaultIfEmpty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lio/appmetrica/analytics/impl/c9;->a:Ljava/lang/String;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/th;->c:Lio/appmetrica/analytics/impl/m7;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/m7;->a:Ljava/lang/String;

    invoke-virtual {p3}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getDeviceId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefaultIfEmpty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lio/appmetrica/analytics/impl/c9;->b:Ljava/lang/String;

    iget v2, p0, Lio/appmetrica/analytics/impl/th;->g:I

    const/4 v3, 0x4

    invoke-static {v3, v1}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v3

    add-int/2addr v3, v2

    iput v3, p0, Lio/appmetrica/analytics/impl/th;->g:I

    iput-object v1, v0, Lio/appmetrica/analytics/impl/k9;->b:Lio/appmetrica/analytics/impl/c9;

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->C()Lio/appmetrica/analytics/impl/nn;

    move-result-object v1

    new-instance v2, Lio/appmetrica/analytics/impl/qh;

    invoke-direct {v2, p0, v0}, Lio/appmetrica/analytics/impl/qh;-><init>(Lio/appmetrica/analytics/impl/th;Lio/appmetrica/analytics/impl/k9;)V

    monitor-enter v1

    :try_start_0
    iget-object v3, v1, Lio/appmetrica/analytics/impl/nn;->a:Lio/appmetrica/analytics/impl/pn;

    invoke-interface {v3, v2}, Lio/appmetrica/analytics/impl/pn;->a(Lio/appmetrica/analytics/impl/on;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object v1, p1, Lio/appmetrica/analytics/impl/sh;->a:Ljava/util/List;

    const/4 v2, 0x0

    new-array v3, v2, [Lio/appmetrica/analytics/impl/h9;

    invoke-interface {v1, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lio/appmetrica/analytics/impl/h9;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/k9;->a:[Lio/appmetrica/analytics/impl/h9;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/sh;->c:Lorg/json/JSONObject;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/th;->a(Lorg/json/JSONObject;)[Lio/appmetrica/analytics/impl/Z8;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/k9;->c:[Lio/appmetrica/analytics/impl/Z8;

    new-array p1, v2, [Ljava/lang/String;

    invoke-interface {p2, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/k9;->e:[Ljava/lang/String;

    iget-object p1, p3, Lio/appmetrica/analytics/impl/jh;->x:Ljava/util/Set;

    new-array p2, v2, [Ljava/lang/String;

    invoke-interface {p1, p2}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    array-length p3, p2

    new-array p3, p3, [[B

    iput-object p3, v0, Lio/appmetrica/analytics/impl/k9;->f:[[B

    :goto_0
    invoke-interface {p1}, Ljava/util/Set;->size()I

    move-result p3

    if-ge v2, p3, :cond_0

    iget-object p3, v0, Lio/appmetrica/analytics/impl/k9;->f:[[B

    aget-object v1, p2, v2

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v1

    aput-object v1, p3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final a(JLio/appmetrica/analytics/impl/g9;Lio/appmetrica/analytics/impl/jh;Ljava/util/ArrayList;I)Lio/appmetrica/analytics/impl/rh;
    .locals 16

    .prologue
    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-object/from16 v0, p3

    move-object/from16 v4, p5

    const/4 v5, 0x1

    new-instance v6, Lio/appmetrica/analytics/impl/h9;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/h9;-><init>()V

    iput-wide v2, v6, Lio/appmetrica/analytics/impl/h9;->a:J

    iput-object v0, v6, Lio/appmetrica/analytics/impl/h9;->b:Lio/appmetrica/analytics/impl/g9;

    iget v0, v0, Lio/appmetrica/analytics/impl/g9;->c:I

    sget-object v7, Lio/appmetrica/analytics/impl/Of;->b:Landroid/util/SparseArray;

    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Uk;

    if-nez v0, :cond_0

    sget-object v0, Lio/appmetrica/analytics/impl/Uk;->b:Lio/appmetrica/analytics/impl/Uk;

    :cond_0
    :try_start_0
    invoke-virtual {v1, v2, v3, v0}, Lio/appmetrica/analytics/impl/th;->a(JLio/appmetrica/analytics/impl/Uk;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    if-eqz v2, :cond_e

    :try_start_1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v8, 0x0

    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0

    const/4 v9, 0x0

    if-eqz v0, :cond_c

    iget v0, v1, Lio/appmetrica/analytics/impl/th;->h:I

    const/16 v10, 0x64

    if-ge v0, v10, :cond_c

    new-instance v10, Landroid/content/ContentValues;

    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v2, v10}, Lio/appmetrica/analytics/coreutils/internal/db/DBUtils;->cursorRowToContentValues(Landroid/database/Cursor;Landroid/content/ContentValues;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    new-instance v0, Lio/appmetrica/analytics/impl/O8;

    invoke-direct {v0, v10}, Lio/appmetrica/analytics/impl/O8;-><init>(Landroid/content/ContentValues;)V

    iget-object v11, v0, Lio/appmetrica/analytics/impl/O8;->h:Lio/appmetrica/analytics/impl/cb;

    if-eqz v11, :cond_1

    sget-object v12, Lio/appmetrica/analytics/impl/Of;->d:Ljava/util/Map;

    invoke-interface {v12, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lio/appmetrica/analytics/impl/V8;

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object/from16 v12, p4

    goto :goto_2

    :cond_1
    sget-object v11, Lio/appmetrica/analytics/impl/Of;->a:Ljava/util/Map;

    const/4 v11, 0x0

    :goto_1
    if-nez v11, :cond_2

    sget-object v11, Lio/appmetrica/analytics/impl/V8;->i:Lio/appmetrica/analytics/impl/V8;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_2
    move-object/from16 v12, p4

    :try_start_3
    invoke-virtual {v11, v0, v12}, Lio/appmetrica/analytics/impl/V8;->a(Lio/appmetrica/analytics/impl/O8;Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/f9;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    :goto_2
    :try_start_4
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    :goto_3
    if-eqz v0, :cond_d

    invoke-static {v10}, Lio/appmetrica/analytics/impl/th;->a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/i0;

    move-result-object v10

    if-nez v8, :cond_6

    iget v8, v1, Lio/appmetrica/analytics/impl/th;->i:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-gez v8, :cond_5

    :try_start_5
    new-instance v8, Lorg/json/JSONObject;

    iget-object v11, v10, Lio/appmetrica/analytics/impl/i0;->a:Ljava/lang/String;

    invoke-direct {v8, v11}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-static {v8}, Lio/appmetrica/analytics/impl/th;->a(Lorg/json/JSONObject;)[Lio/appmetrica/analytics/impl/Z8;

    move-result-object v8

    if-eqz v8, :cond_3

    array-length v11, v8

    move v13, v9

    move v14, v13

    :goto_4
    if-ge v13, v11, :cond_4

    aget-object v15, v8, v13

    const/4 v7, 0x7

    invoke-static {v7, v15}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v7
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    add-int/2addr v14, v7

    add-int/2addr v13, v5

    goto :goto_4

    :catchall_2
    :cond_3
    move v14, v9

    :cond_4
    :try_start_6
    iput v14, v1, Lio/appmetrica/analytics/impl/th;->i:I

    iget v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    add-int/2addr v7, v14

    iput v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    goto :goto_5

    :catchall_3
    move-exception v0

    goto/16 :goto_c

    :cond_5
    :goto_5
    move-object v8, v10

    goto :goto_6

    :cond_6
    invoke-virtual {v8, v10}, Lio/appmetrica/analytics/impl/i0;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    goto :goto_a

    :cond_7
    :goto_6
    iget-object v7, v1, Lio/appmetrica/analytics/impl/th;->k:Lio/appmetrica/analytics/impl/a3;

    iget-object v10, v0, Lio/appmetrica/analytics/impl/f9;->e:[B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7, v10}, Lio/appmetrica/analytics/impl/a3;->a([B)[B

    move-result-object v7

    iget-object v10, v0, Lio/appmetrica/analytics/impl/f9;->e:[B

    if-eq v10, v7, :cond_a

    iget v11, v0, Lio/appmetrica/analytics/impl/f9;->i:I

    if-nez v10, :cond_8

    move v10, v9

    goto :goto_7

    :cond_8
    array-length v10, v10

    :goto_7
    if-nez v7, :cond_9

    move v13, v9

    goto :goto_8

    :cond_9
    array-length v13, v7

    :goto_8
    sub-int/2addr v10, v13

    add-int/2addr v10, v11

    iput v10, v0, Lio/appmetrica/analytics/impl/f9;->i:I

    iput-object v7, v0, Lio/appmetrica/analytics/impl/f9;->e:[B

    :cond_a
    iget v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    const/4 v10, 0x3

    invoke-static {v10, v0}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v10

    add-int/2addr v7, v10

    iput v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_b

    if-nez p6, :cond_b

    iget v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    const/high16 v10, 0x100000

    if-lt v7, v10, :cond_d

    goto :goto_9

    :cond_b
    iget v7, v1, Lio/appmetrica/analytics/impl/th;->g:I

    const v10, 0x3d400

    if-lt v7, v10, :cond_d

    :cond_c
    :goto_9
    move v5, v9

    goto :goto_a

    :cond_d
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v0, v1, Lio/appmetrica/analytics/impl/th;->h:I

    add-int/2addr v0, v5

    iput v0, v1, Lio/appmetrica/analytics/impl/th;->h:I

    goto/16 :goto_0

    :goto_a
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_e

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Lio/appmetrica/analytics/impl/f9;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/f9;

    iput-object v0, v6, Lio/appmetrica/analytics/impl/h9;->c:[Lio/appmetrica/analytics/impl/f9;

    new-instance v0, Lio/appmetrica/analytics/impl/rh;

    invoke-direct {v0, v6, v8, v5}, Lio/appmetrica/analytics/impl/rh;-><init>(Lio/appmetrica/analytics/impl/h9;Lio/appmetrica/analytics/impl/i0;Z)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    move-object v7, v0

    goto :goto_b

    :cond_e
    const/4 v7, 0x0

    :goto_b
    invoke-static {v2}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    goto :goto_d

    :catchall_4
    move-exception v0

    const/4 v2, 0x0

    :goto_c
    :try_start_7
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    invoke-static {v2}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    const/4 v7, 0x0

    :goto_d
    return-object v7

    :catchall_5
    move-exception v0

    move-object v3, v0

    invoke-static {v2}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    throw v3
.end method

.method public final a(Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/sh;
    .locals 16

    .prologue
    move-object/from16 v8, p0

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    const/4 v12, 0x0

    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lio/appmetrica/analytics/impl/th;->a()Landroid/database/Cursor;

    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v13, :cond_9

    move-object v14, v1

    move-object v0, v12

    :cond_0
    :goto_0
    :try_start_1
    invoke-interface {v13}, Landroid/database/Cursor;->moveToNext()Z

    move-result v1

    if-eqz v1, :cond_8

    iget v1, v8, Lio/appmetrica/analytics/impl/th;->h:I

    const/16 v2, 0x64

    if-ge v1, v2, :cond_8

    new-instance v1, Landroid/content/ContentValues;

    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v13, v1}, Lio/appmetrica/analytics/coreutils/internal/db/DBUtils;->cursorRowToContentValues(Landroid/database/Cursor;Landroid/content/ContentValues;)V

    new-instance v2, Lio/appmetrica/analytics/impl/u7;

    const/4 v3, 0x1

    invoke-direct {v2, v12, v3, v12}, Lio/appmetrica/analytics/impl/u7;-><init>(Lio/appmetrica/analytics/impl/r7;ILkotlin/jvm/internal/i;)V

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/u7;->a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/t7;

    move-result-object v1

    iget-object v15, v1, Lio/appmetrica/analytics/impl/t7;->a:Ljava/lang/Long;

    if-nez v15, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v1, Lio/appmetrica/analytics/impl/t7;->d:Lio/appmetrica/analytics/impl/s7;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/s7;->a:Ljava/lang/Long;

    iget-object v5, v2, Lio/appmetrica/analytics/impl/s7;->b:Ljava/lang/Long;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/s7;->c:Ljava/lang/Boolean;

    invoke-static {v4, v5, v2}, Lio/appmetrica/analytics/impl/Of;->a(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lio/appmetrica/analytics/impl/j9;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getLocale()Ljava/lang/String;

    move-result-object v4

    iget-object v1, v1, Lio/appmetrica/analytics/impl/t7;->b:Lio/appmetrica/analytics/impl/Uk;

    new-instance v5, Lio/appmetrica/analytics/impl/g9;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/g9;-><init>()V

    iput-object v2, v5, Lio/appmetrica/analytics/impl/g9;->a:Lio/appmetrica/analytics/impl/j9;

    iput-object v4, v5, Lio/appmetrica/analytics/impl/g9;->b:Ljava/lang/String;

    if-eqz v1, :cond_3

    sget-object v2, Lio/appmetrica/analytics/impl/Of;->a:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v12, v13

    move-object v1, v14

    goto/16 :goto_4

    :cond_2
    const/4 v1, 0x0

    :goto_1
    iput v1, v5, Lio/appmetrica/analytics/impl/g9;->c:I

    :cond_3
    iget v1, v8, Lio/appmetrica/analytics/impl/th;->g:I

    const-wide v6, 0x7fffffffffffffffL

    invoke-static {v3, v6, v7}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeUInt64Size(IJ)I

    move-result v2

    add-int/2addr v1, v2

    iput v1, v8, Lio/appmetrica/analytics/impl/th;->g:I

    const/4 v2, 0x2

    invoke-static {v2, v5}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v2

    add-int/2addr v1, v2

    iput v1, v8, Lio/appmetrica/analytics/impl/th;->g:I

    const v2, 0x3d400

    if-lt v1, v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v7

    move-object/from16 v1, p0

    move-object v4, v5

    move-object/from16 v5, p1

    move-object v6, v11

    invoke-virtual/range {v1 .. v7}, Lio/appmetrica/analytics/impl/th;->a(JLio/appmetrica/analytics/impl/g9;Lio/appmetrica/analytics/impl/jh;Ljava/util/ArrayList;I)Lio/appmetrica/analytics/impl/rh;

    move-result-object v1

    if-eqz v1, :cond_0

    if-nez v0, :cond_5

    iget-object v0, v1, Lio/appmetrica/analytics/impl/rh;->b:Lio/appmetrica/analytics/impl/i0;

    goto :goto_2

    :cond_5
    iget-object v2, v1, Lio/appmetrica/analytics/impl/rh;->b:Lio/appmetrica/analytics/impl/i0;

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/i0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, Lio/appmetrica/analytics/impl/rh;->a:Lio/appmetrica/analytics/impl/h9;

    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, Lio/appmetrica/analytics/impl/rh;->b:Lio/appmetrica/analytics/impl/i0;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/i0;->a:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v2, :cond_7

    :try_start_2
    new-instance v2, Lorg/json/JSONObject;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/rh;->b:Lio/appmetrica/analytics/impl/i0;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/i0;->a:Ljava/lang/String;

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object v14, v2

    :catchall_1
    :cond_7
    :try_start_3
    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/rh;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v1, :cond_0

    :cond_8
    :goto_3
    move-object v1, v14

    :cond_9
    invoke-static {v13}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    goto :goto_5

    :catchall_2
    move-exception v0

    :goto_4
    :try_start_4
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    invoke-static {v12}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    :goto_5
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Throwable;

    iget-object v3, v8, Lio/appmetrica/analytics/impl/th;->n:Lio/appmetrica/analytics/impl/Sa;

    const-string v4, "\ufd33"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Lio/appmetrica/analytics/IReporter;->reportError(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_a
    new-instance v0, Lio/appmetrica/analytics/impl/sh;

    invoke-direct {v0, v9, v10, v1}, Lio/appmetrica/analytics/impl/sh;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;Lorg/json/JSONObject;)V

    return-object v0

    :catchall_3
    move-exception v0

    move-object v1, v0

    invoke-static {v12}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    throw v1
.end method

.method public final a(Z)V
    .locals 10

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->m:Lio/appmetrica/analytics/impl/wo;

    iget v1, p0, Lio/appmetrica/analytics/impl/th;->u:I

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lio/appmetrica/analytics/impl/wo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "\ufd34"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/xo;->a(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->d:Lio/appmetrica/analytics/impl/k9;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/k9;->a:[Lio/appmetrica/analytics/impl/h9;

    const/4 v1, 0x0

    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_1

    :try_start_1
    aget-object v2, v0, v1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/th;->f:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    iget-object v3, v2, Lio/appmetrica/analytics/impl/h9;->b:Lio/appmetrica/analytics/impl/g9;

    iget v3, v3, Lio/appmetrica/analytics/impl/g9;->c:I

    sget-object v4, Lio/appmetrica/analytics/impl/Of;->b:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/appmetrica/analytics/impl/Uk;

    if-nez v3, :cond_0

    sget-object v3, Lio/appmetrica/analytics/impl/Uk;->b:Lio/appmetrica/analytics/impl/Uk;

    :cond_0
    iget-object v4, p0, Lio/appmetrica/analytics/impl/th;->e:Lio/appmetrica/analytics/impl/M6;

    iget v7, v3, Lio/appmetrica/analytics/impl/Uk;->a:I

    iget-object v3, v2, Lio/appmetrica/analytics/impl/h9;->c:[Lio/appmetrica/analytics/impl/f9;

    array-length v8, v3

    move v9, p1

    invoke-virtual/range {v4 .. v9}, Lio/appmetrica/analytics/impl/M6;->a(JIIZ)V

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Of;->a(Lio/appmetrica/analytics/impl/h9;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/th;->e:Lio/appmetrica/analytics/impl/M6;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->j:Lio/appmetrica/analytics/impl/Qk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Qk;->a()J

    move-result-wide v0

    iget-object v2, p1, Lio/appmetrica/analytics/impl/M6;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_2
    sget-object v2, Lio/appmetrica/analytics/impl/x5;->a:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/M6;->c()V

    :cond_2
    iget-object v2, p1, Lio/appmetrica/analytics/impl/M6;->c:Lio/appmetrica/analytics/impl/Z6;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/Z6;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    if-eqz v2, :cond_3

    const-string v3, "\ufd2e"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lio/appmetrica/analytics/impl/v5;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    :cond_3
    iget-object p1, p1, Lio/appmetrica/analytics/impl/M6;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :catchall_2
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final description()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufd35"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Y4;->b:Lio/appmetrica/analytics/impl/R4;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/R4;->b:Ljava/lang/String;

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getFullUrlFormer()Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->p:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    return-object v0
.end method

.method public final getRequestDataHolder()Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->r:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    return-object v0
.end method

.method public final getResponseDataHolder()Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->s:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    return-object v0
.end method

.method public final getRetryPolicyConfig()Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->k:Lio/appmetrica/analytics/impl/Pg;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p5;->a()Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/jh;

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getRetryPolicyConfig()Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    move-result-object v0

    return-object v0
.end method

.method public final getSslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->z()Lio/appmetrica/analytics/impl/L2;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/zl;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return-object v0
.end method

.method public final onCreateTask()Z
    .locals 7

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->e:Lio/appmetrica/analytics/impl/M6;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v2, 0x0

    :try_start_0
    iget-object v3, v0, Lio/appmetrica/analytics/impl/M6;->c:Lio/appmetrica/analytics/impl/Z6;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Z6;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    if-eqz v3, :cond_0

    sget-object v4, Lio/appmetrica/analytics/impl/v5;->b:Ljava/lang/String;

    invoke-virtual {v3, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    :try_start_1
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_1

    new-instance v4, Landroid/content/ContentValues;

    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v3, v4}, Landroid/database/DatabaseUtils;->cursorRowToContentValues(Landroid/database/Cursor;Landroid/content/ContentValues;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :cond_0
    move-object v3, v2

    :cond_1
    invoke-static {v3}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto :goto_1

    :catchall_0
    move-object v3, v2

    :catchall_1
    :try_start_2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    invoke-static {v3}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    :goto_1
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    return v3

    :cond_2
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ContentValues;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    invoke-virtual {v0}, Landroid/content/ContentValues;->valueSet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    iget-object v5, p0, Lio/appmetrica/analytics/impl/th;->b:Ljava/util/LinkedHashMap;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_3
    const-string v1, "\ufd36"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    :try_start_3
    new-instance v1, Lio/appmetrica/analytics/impl/gb;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/gb;-><init>(Ljava/lang/String;)V

    new-instance v0, Lio/appmetrica/analytics/impl/m7;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/m7;-><init>(Lio/appmetrica/analytics/impl/gb;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/th;->c:Lio/appmetrica/analytics/impl/m7;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->o:Lio/appmetrica/analytics/impl/Yg;

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Yg;->c:Lio/appmetrica/analytics/impl/m7;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_3

    :catchall_2
    new-instance v0, Lio/appmetrica/analytics/impl/m7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/m7;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/th;->c:Lio/appmetrica/analytics/impl/m7;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->o:Lio/appmetrica/analytics/impl/Yg;

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Yg;->c:Lio/appmetrica/analytics/impl/m7;

    goto :goto_3

    :cond_4
    new-instance v0, Lio/appmetrica/analytics/impl/m7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/m7;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/th;->c:Lio/appmetrica/analytics/impl/m7;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->o:Lio/appmetrica/analytics/impl/Yg;

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Yg;->c:Lio/appmetrica/analytics/impl/m7;

    :goto_3
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->q:Lio/appmetrica/analytics/impl/zb;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zb;->a()Lio/appmetrica/analytics/impl/jh;

    move-result-object v0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/jh;->w:Ljava/util/List;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v4

    if-eqz v4, :cond_5

    return v3

    :cond_5
    iget-object v4, p0, Lio/appmetrica/analytics/impl/th;->p:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    iget-object v5, v0, Lio/appmetrica/analytics/impl/jh;->q:Ljava/util/List;

    invoke-virtual {v4, v5}, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;->setHosts(Ljava/util/List;)V

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/jh;->u()Z

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_8

    iget-object v4, p0, Lio/appmetrica/analytics/impl/th;->p:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    invoke-virtual {v4}, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;->getAllHosts()Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_4

    :cond_6
    iput-object v2, p0, Lio/appmetrica/analytics/impl/th;->f:Ljava/util/List;

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/th;->a(Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/sh;

    move-result-object v2

    iput-object v2, p0, Lio/appmetrica/analytics/impl/th;->j:Lio/appmetrica/analytics/impl/sh;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/sh;->a:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_7

    return v3

    :cond_7
    iget-object v2, p0, Lio/appmetrica/analytics/impl/th;->m:Lio/appmetrica/analytics/impl/wo;

    monitor-enter v2

    :try_start_4
    iget-object v3, v2, Lio/appmetrica/analytics/impl/wo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "\ufd34"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v6, -0x1

    invoke-virtual {v3, v4, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    monitor-exit v2

    add-int/2addr v3, v5

    iput v3, p0, Lio/appmetrica/analytics/impl/th;->u:I

    iget-object v2, p0, Lio/appmetrica/analytics/impl/th;->o:Lio/appmetrica/analytics/impl/Yg;

    int-to-long v3, v3

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/Yg;->e:J

    iget-object v2, p0, Lio/appmetrica/analytics/impl/th;->j:Lio/appmetrica/analytics/impl/sh;

    invoke-virtual {p0, v2, v1, v0}, Lio/appmetrica/analytics/impl/th;->a(Lio/appmetrica/analytics/impl/sh;Ljava/util/List;Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/k9;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/th;->d:Lio/appmetrica/analytics/impl/k9;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->j:Lio/appmetrica/analytics/impl/sh;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/sh;->b:Ljava/util/List;

    iput-object v1, p0, Lio/appmetrica/analytics/impl/th;->f:Ljava/util/List;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->t:Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

    invoke-static {v0}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;->prepareAndSetPostData([B)Z

    return v5

    :catchall_3
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_8
    :goto_4
    iput-boolean v5, p0, Lio/appmetrica/analytics/impl/th;->v:Z

    return v3

    :catchall_4
    move-exception v1

    invoke-static {v3}, Lio/appmetrica/analytics/impl/ko;->a(Landroid/database/Cursor;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/M6;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v1
.end method

.method public final onPerformRequest()V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->t:Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;->onPerformRequest()V

    return-void
.end method

.method public final onPostRequestComplete(Z)V
    .locals 7

    .prologue
    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/th;->a(Z)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->s:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    invoke-virtual {v1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseCode()I

    move-result v1

    const/16 v2, 0x190

    if-ne v1, v2, :cond_1

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Lio/appmetrica/analytics/impl/th;->a(Z)V

    :cond_1
    :goto_0
    if-eqz p1, :cond_4

    move p1, v0

    :goto_1
    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->j:Lio/appmetrica/analytics/impl/sh;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/sh;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge p1, v1, :cond_4

    iget-object v1, p0, Lio/appmetrica/analytics/impl/th;->j:Lio/appmetrica/analytics/impl/sh;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/sh;->a:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/h9;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/h9;->c:[Lio/appmetrica/analytics/impl/f9;

    array-length v2, v1

    move v3, v0

    :goto_2
    if-ge v3, v2, :cond_3

    aget-object v4, v1, v3

    if-eqz v4, :cond_2

    invoke-static {v4}, Lio/appmetrica/analytics/impl/Pf;->a(Lio/appmetrica/analytics/impl/f9;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    iget-object v5, p0, Lio/appmetrica/analytics/impl/th;->l:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v6, v0, [Ljava/lang/Object;

    invoke-virtual {v5, v4, v6}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_4
    return-void
.end method

.method public final onRequestComplete()Z
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->t:Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/SendingDataTaskHelper;->isResponseValid()Z

    move-result v0

    return v0
.end method

.method public final onRequestError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final onShouldNotExecute()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/th;->v:Z

    return-void
.end method

.method public final onSuccessfulTaskFinished()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/th;->v:Z

    return-void
.end method

.method public final onTaskAdded()V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->p:Lio/appmetrica/analytics/impl/r9;

    check-cast v0, Lio/appmetrica/analytics/impl/l5;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/l5;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method

.method public final onTaskFinished()V
    .locals 0

    return-void
.end method

.method public final onTaskRemoved()V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->p:Lio/appmetrica/analytics/impl/r9;

    check-cast v0, Lio/appmetrica/analytics/impl/l5;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/l5;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/th;->v:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/th;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->p:Lio/appmetrica/analytics/impl/r9;

    check-cast v0, Lio/appmetrica/analytics/impl/l5;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/l5;->f()V

    :cond_0
    return-void
.end method

.method public final onUnsuccessfulTaskFinished()V
    .locals 0

    return-void
.end method
