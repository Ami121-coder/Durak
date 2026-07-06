.class public final Lio/appmetrica/analytics/impl/vi;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/G4;

.field public final b:Lio/appmetrica/analytics/impl/Rn;

.field public final c:Lio/appmetrica/analytics/impl/xi;

.field public final d:Lio/appmetrica/analytics/impl/p0;

.field public e:Lio/appmetrica/analytics/impl/Ol;

.field public final f:Lio/appmetrica/analytics/impl/Xj;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Rn;Lio/appmetrica/analytics/impl/G4;Lio/appmetrica/analytics/impl/Xj;)V
    .locals 6

    new-instance v5, Lio/appmetrica/analytics/impl/xi;

    invoke-direct {v5, p1, p4}, Lio/appmetrica/analytics/impl/xi;-><init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Xj;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/vi;-><init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Rn;Lio/appmetrica/analytics/impl/G4;Lio/appmetrica/analytics/impl/Xj;Lio/appmetrica/analytics/impl/xi;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Rn;Lio/appmetrica/analytics/impl/G4;Lio/appmetrica/analytics/impl/Xj;Lio/appmetrica/analytics/impl/xi;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/vi;->b:Lio/appmetrica/analytics/impl/Rn;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/vi;->f:Lio/appmetrica/analytics/impl/Xj;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/vi;->c:Lio/appmetrica/analytics/impl/xi;

    return-void
.end method

.method public static a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;
    .locals 2

    .prologue
    iget v0, p0, Lio/appmetrica/analytics/impl/Q5;->d:I

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Eh;->d()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Q5;->c:Ljava/lang/String;

    :cond_0
    return-object p0
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Pn;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/uh;
    .locals 9

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p0;->b()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->b:Lio/appmetrica/analytics/impl/Rn;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->a:Lio/appmetrica/analytics/impl/Fn;

    if-nez v1, :cond_0

    const-string v1, ""

    goto :goto_0

    :cond_0
    iget-object v1, v1, Lio/appmetrica/analytics/impl/Fn;->a:Ljava/lang/String;

    const-string v2, ""

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    :goto_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/Rn;->a:Lio/appmetrica/analytics/impl/mb;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/mb;->a(Lio/appmetrica/analytics/impl/Pn;)[B

    move-result-object p1

    iget-object v0, p2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v0}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v0

    sget-object v2, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    new-instance v4, Lio/appmetrica/analytics/impl/N3;

    const/16 v2, 0x1703

    invoke-direct {v4, p1, v1, v2, v0}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Eh;->d()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v4, Lio/appmetrica/analytics/impl/Q5;->c:Ljava/lang/String;

    iget-object v7, v4, Lio/appmetrica/analytics/impl/N3;->q:Ljava/util/HashMap;

    new-instance p1, Lio/appmetrica/analytics/impl/uh;

    new-instance v8, Lio/appmetrica/analytics/impl/Eh;

    new-instance v0, Lio/appmetrica/analytics/impl/Af;

    iget-object v1, p2, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v1, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v2, p2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v2, p2, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter p2

    :try_start_0
    iget-object v3, p2, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    invoke-direct {v8, v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v5, 0x1

    const/4 v6, 0x1

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Nl;)V
    .locals 1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/vi;->e:Lio/appmetrica/analytics/impl/Ol;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V
    .locals 6

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p0;->b()V

    invoke-static {p4}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p4}, Lio/appmetrica/analytics/impl/hb;->b(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Lio/appmetrica/analytics/impl/Q5;->setValue(Ljava/lang/String;)V

    invoke-static {p1, p2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    :cond_0
    new-instance p4, Lio/appmetrica/analytics/impl/uh;

    new-instance v5, Lio/appmetrica/analytics/impl/Eh;

    new-instance v0, Lio/appmetrica/analytics/impl/Af;

    iget-object v1, p2, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v1, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v2, p2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v2, p2, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter p2

    :try_start_0
    iget-object v3, p2, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    invoke-direct {v5, v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v0, p4

    move-object v1, p1

    move v3, p3

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {p0, p4}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/uh;)V
    .locals 2

    .prologue
    iget-object v0, p1, Lio/appmetrica/analytics/impl/uh;->e:Lio/appmetrica/analytics/impl/Eh;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/vi;->e:Lio/appmetrica/analytics/impl/Ol;

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    check-cast v1, Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->c:Lio/appmetrica/analytics/impl/xi;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/xi;->a(Lio/appmetrica/analytics/impl/uh;)V

    return-void
.end method

.method public final a(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 1

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setLocationTracking(Z)V

    :cond_0
    invoke-static {p2}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setDataSendingEnabled(Z)V

    :cond_1
    invoke-static {p3}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    invoke-virtual {p1, p2, p3}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setAdvIdentifiersTracking(ZZ)V

    :cond_2
    invoke-static {}, Lio/appmetrica/analytics/impl/Q5;->a()Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    iget-object p2, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    invoke-static {p1, p2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    const/4 p3, 0x0

    const/4 p4, 0x1

    invoke-virtual {p0, p1, p2, p4, p3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Af;->a:Landroid/content/ContentValues;

    const-string v2, "\ufd83"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final a(Ljava/util/HashMap;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Af;->a:Landroid/content/ContentValues;

    const-string v2, "\ufd84"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hb;->b(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final a(Ljava/util/List;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Af;->a:Landroid/content/ContentValues;

    const-string v2, "\ufd85"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3, p1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v3}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Af;->a:Landroid/content/ContentValues;

    const-string v2, "\ufd86"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
