.class public final Lio/appmetrica/analytics/impl/m6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Va;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/n6;

.field public final b:Lio/appmetrica/analytics/impl/Eh;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/n6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/m6;->a:Lio/appmetrica/analytics/impl/n6;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/n6;->a()Lio/appmetrica/analytics/impl/Eh;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/m6;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/AppMetricaConfig;)V
    .locals 5

    .prologue
    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->errorEnvironment:Ljava/util/Map;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/m6;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    monitor-enter v1

    :try_start_0
    iget-object v3, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    iget-object v4, v3, Lio/appmetrica/analytics/impl/E8;->b:Lio/appmetrica/analytics/impl/ql;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/E8;->a:Lio/appmetrica/analytics/impl/Gc;

    invoke-virtual {v4, v3, v2, v0}, Lio/appmetrica/analytics/impl/ql;->b(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_0
    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Pn;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/m6;->a:Lio/appmetrica/analytics/impl/n6;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/n6;->a:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/m6;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Pn;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/uh;

    move-result-object v1

    iget-object v2, v1, Lio/appmetrica/analytics/impl/uh;->e:Lio/appmetrica/analytics/impl/Eh;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/vi;->e:Lio/appmetrica/analytics/impl/Ol;

    if-eqz v3, :cond_0

    iget-object v2, v2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    check-cast v3, Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    iget-object v0, v0, Lio/appmetrica/analytics/impl/vi;->c:Lio/appmetrica/analytics/impl/xi;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/xi;->b(Lio/appmetrica/analytics/impl/uh;)V

    invoke-static {}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getMainPublicOrAnonymousLogger()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\ufc64"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
