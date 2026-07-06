.class public final Lio/appmetrica/analytics/impl/vd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/La;

.field public final c:Lio/appmetrica/analytics/impl/y9;

.field public final d:Lio/appmetrica/analytics/impl/Ae;

.field public final e:Lio/appmetrica/analytics/impl/oo;

.field public volatile f:Lio/appmetrica/analytics/internal/IdentifiersResult;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/La;)V
    .locals 6

    invoke-static {p1}, Lio/appmetrica/analytics/impl/wd;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/y9;

    move-result-object v3

    new-instance v4, Lio/appmetrica/analytics/impl/Ae;

    invoke-direct {v4, p1}, Lio/appmetrica/analytics/impl/Ae;-><init>(Landroid/content/Context;)V

    new-instance v5, Lio/appmetrica/analytics/impl/oo;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/oo;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/vd;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/La;Lio/appmetrica/analytics/impl/y9;Lio/appmetrica/analytics/impl/Ae;Lio/appmetrica/analytics/impl/oo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/La;Lio/appmetrica/analytics/impl/y9;Lio/appmetrica/analytics/impl/Ae;Lio/appmetrica/analytics/impl/oo;)V
    .locals 0

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/vd;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/vd;->b:Lio/appmetrica/analytics/impl/La;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/vd;->c:Lio/appmetrica/analytics/impl/y9;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/vd;->d:Lio/appmetrica/analytics/impl/Ae;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/vd;->e:Lio/appmetrica/analytics/impl/oo;

    :try_start_0
    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/y9;->a()V

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/Ae;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/y9;->b()V

    goto :goto_0

    :catchall_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/vd;->c:Lio/appmetrica/analytics/impl/y9;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/y9;->b()V

    :goto_0
    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/internal/IdentifiersResult;
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vd;->f:Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->status:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    sget-object v2, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->OK:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/vd;->e:Lio/appmetrica/analytics/impl/oo;

    iget-object v2, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, Lio/appmetrica/analytics/impl/vd;->c:Lio/appmetrica/analytics/impl/y9;

    iget-object v3, v2, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    iget-object v2, v2, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/Z9;->a()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/vd;->f:Lio/appmetrica/analytics/internal/IdentifiersResult;

    if-eqz v0, :cond_1

    iget-object v2, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->status:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    sget-object v3, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->OK:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    if-ne v2, v3, :cond_1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/vd;->e:Lio/appmetrica/analytics/impl/oo;

    iget-object v3, v0, Lio/appmetrica/analytics/internal/IdentifiersResult;->id:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lio/appmetrica/analytics/impl/vd;->d:Lio/appmetrica/analytics/impl/Ae;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/Ae;->a:Landroid/content/Context;

    const-string v3, "\ufd77"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lio/appmetrica/analytics/coreutils/internal/io/FileUtils;->getFileFromSdkStorage(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/impl/Ka;->a(Ljava/io/File;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lio/appmetrica/analytics/impl/vd;->e:Lio/appmetrica/analytics/impl/oo;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    iget-object v2, p0, Lio/appmetrica/analytics/impl/vd;->b:Lio/appmetrica/analytics/impl/La;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/vd;->a:Landroid/content/Context;

    invoke-interface {v2, v3}, Lio/appmetrica/analytics/impl/La;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lio/appmetrica/analytics/impl/vd;->d:Lio/appmetrica/analytics/impl/Ae;

    invoke-virtual {v3, v2}, Lio/appmetrica/analytics/impl/Ae;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_2
    iget-object v3, p0, Lio/appmetrica/analytics/impl/vd;->e:Lio/appmetrica/analytics/impl/oo;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/oo;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v3, Lio/appmetrica/analytics/internal/IdentifiersResult;

    sget-object v4, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->OK:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    invoke-direct {v3, v2, v4, v1}, Lio/appmetrica/analytics/internal/IdentifiersResult;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iput-object v3, p0, Lio/appmetrica/analytics/impl/vd;->f:Lio/appmetrica/analytics/internal/IdentifiersResult;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-object v0, v3

    :catchall_1
    :cond_3
    :goto_0
    iget-object v2, p0, Lio/appmetrica/analytics/impl/vd;->c:Lio/appmetrica/analytics/impl/y9;

    iget-object v3, v2, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Z9;->b()V

    iget-object v2, v2, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    new-instance v0, Lio/appmetrica/analytics/internal/IdentifiersResult;

    sget-object v2, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->UNKNOWN:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    const-string v3, "\ufd78"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Lio/appmetrica/analytics/internal/IdentifiersResult;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    :goto_1
    return-object v0
.end method
