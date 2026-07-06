.class public final Lio/appmetrica/analytics/impl/Jd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashHandler;


# instance fields
.field public final a:Ll7/l;

.field public final b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

.field public final c:Lio/appmetrica/analytics/impl/Md;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;Ll7/l;Lio/appmetrica/analytics/impl/Rd;Lio/appmetrica/analytics/impl/cb;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lio/appmetrica/analytics/impl/Rg;",
            "Ll7/l;",
            "Lio/appmetrica/analytics/impl/Rd;",
            "Lio/appmetrica/analytics/impl/cb;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Jd;->a:Ll7/l;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object p3

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/oa;->w()Lio/appmetrica/analytics/impl/jk;

    move-result-object p3

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/jk;->d()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object p3

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Jd;->b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance p3, Lio/appmetrica/analytics/impl/Md;

    invoke-direct {p3, p1, p2, p4, p5}, Lio/appmetrica/analytics/impl/Md;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;Lio/appmetrica/analytics/impl/Rd;Lio/appmetrica/analytics/impl/cb;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Jd;->c:Lio/appmetrica/analytics/impl/Md;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/Jd;Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;Ljava/io/File;)V
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/Jd;->a:Ll7/l;

    invoke-virtual {p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getUuid()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Ll7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final newCrash(Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;)V
    .locals 18

    .prologue
    move-object/from16 v1, p0

    const/4 v0, 0x0

    :try_start_0
    new-instance v10, Lio/appmetrica/analytics/impl/G0;

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getSource()Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getHandlerVersion()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getUuid()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getDumpFile()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getCreationTime()J

    move-result-wide v7

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getMetadata()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/impl/I0;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/H0;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    move-object v2, v10

    invoke-direct/range {v2 .. v9}, Lio/appmetrica/analytics/impl/G0;-><init>(Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLio/appmetrica/analytics/impl/H0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-object v10, v0

    :goto_0
    if-eqz v10, :cond_3

    iget-object v2, v10, Lio/appmetrica/analytics/impl/G0;->f:Lio/appmetrica/analytics/impl/H0;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/H0;->a:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "\uf81e"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, v10, Lio/appmetrica/analytics/impl/G0;->c:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v4}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Jd;->b:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/Jd;->c:Lio/appmetrica/analytics/impl/Md;

    new-instance v14, Lio/appmetrica/analytics/impl/gp;

    move-object/from16 v4, p1

    invoke-direct {v14, v1, v4}, Lio/appmetrica/analytics/impl/gp;-><init>(Lio/appmetrica/analytics/impl/Jd;Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lio/appmetrica/analytics/impl/Hd;

    iget-object v5, v10, Lio/appmetrica/analytics/impl/G0;->a:Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;

    iget-object v6, v10, Lio/appmetrica/analytics/impl/G0;->b:Ljava/lang/String;

    invoke-direct {v4, v5, v6}, Lio/appmetrica/analytics/impl/Hd;-><init>(Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;Ljava/lang/String;)V

    new-instance v13, Lio/appmetrica/analytics/impl/Fd;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Md;->f:Lio/appmetrica/analytics/impl/Ed;

    invoke-direct {v13, v4, v5}, Lio/appmetrica/analytics/impl/Fd;-><init>(Lio/appmetrica/analytics/impl/Hd;Lio/appmetrica/analytics/impl/Ed;)V

    new-instance v4, Lio/appmetrica/analytics/impl/Ld;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Md;->d:Lio/appmetrica/analytics/impl/cb;

    invoke-direct {v4, v10, v5}, Lio/appmetrica/analytics/impl/Ld;-><init>(Lio/appmetrica/analytics/impl/G0;Lio/appmetrica/analytics/impl/cb;)V

    new-instance v15, Lio/appmetrica/analytics/impl/Cd;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Md;->b:Lio/appmetrica/analytics/impl/Rg;

    iget-object v6, v10, Lio/appmetrica/analytics/impl/G0;->f:Lio/appmetrica/analytics/impl/H0;

    invoke-direct {v15, v5, v6, v4}, Lio/appmetrica/analytics/impl/Cd;-><init>(Lio/appmetrica/analytics/impl/Rg;Lio/appmetrica/analytics/impl/H0;Lio/appmetrica/analytics/impl/Ld;)V

    new-instance v4, Lio/appmetrica/analytics/impl/Sf;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Md;->e:Lio/appmetrica/analytics/impl/ba;

    iget-object v6, v10, Lio/appmetrica/analytics/impl/G0;->d:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v12, Ljava/io/File;

    invoke-direct {v12, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Md;->a:Landroid/content/Context;

    sget-object v6, Lio/appmetrica/analytics/impl/aa;->c:Lio/appmetrica/analytics/impl/aa;

    if-nez v6, :cond_1

    const-class v6, Lio/appmetrica/analytics/impl/aa;

    invoke-static {v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Class;)Ls7/c;

    move-result-object v6

    monitor-enter v6

    :try_start_1
    sget-object v7, Lio/appmetrica/analytics/impl/aa;->c:Lio/appmetrica/analytics/impl/aa;

    if-nez v7, :cond_0

    new-instance v7, Lio/appmetrica/analytics/impl/aa;

    invoke-direct {v7, v5}, Lio/appmetrica/analytics/impl/aa;-><init>(Landroid/content/Context;)V

    sput-object v7, Lio/appmetrica/analytics/impl/aa;->c:Lio/appmetrica/analytics/impl/aa;

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_1
    sget-object v5, Lz6/q;->a:Lz6/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v6

    goto :goto_3

    :goto_2
    monitor-exit v6

    throw v0

    :cond_1
    :goto_3
    sget-object v5, Lio/appmetrica/analytics/impl/aa;->c:Lio/appmetrica/analytics/impl/aa;

    if-nez v5, :cond_2

    const-string v5, "\uf81f"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    move-object/from16 v16, v0

    goto :goto_4

    :cond_2
    move-object/from16 v16, v5

    :goto_4
    iget-object v0, v3, Lio/appmetrica/analytics/impl/Md;->c:Lio/appmetrica/analytics/impl/Rd;

    invoke-interface {v0, v10}, Lio/appmetrica/analytics/impl/Rd;->a(Lio/appmetrica/analytics/impl/G0;)Lio/appmetrica/analytics/impl/Zk;

    move-result-object v17

    move-object v11, v4

    invoke-direct/range {v11 .. v17}, Lio/appmetrica/analytics/impl/Sf;-><init>(Ljava/io/File;Lio/appmetrica/analytics/coreapi/internal/backport/Function;Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;Lio/appmetrica/analytics/coreapi/internal/backport/Consumer;Lio/appmetrica/analytics/impl/aa;Lio/appmetrica/analytics/impl/Zk;)V

    invoke-interface {v2, v4}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    goto :goto_5

    :cond_3
    move-object/from16 v4, p1

    iget-object v0, v1, Lio/appmetrica/analytics/impl/Jd;->a:Ll7/l;

    invoke-virtual/range {p1 .. p1}, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrash;->getUuid()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ll7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_5
    return-void
.end method
