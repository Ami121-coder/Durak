.class public abstract Lio/appmetrica/analytics/impl/J2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ea;


# static fields
.field public static final n:Ljava/util/HashSet;

.field public static final o:Lio/appmetrica/analytics/impl/H2;


# instance fields
.field protected final a:Landroid/content/Context;

.field protected final b:Lio/appmetrica/analytics/impl/Eh;

.field protected final c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

.field protected final d:Lio/appmetrica/analytics/impl/Qn;

.field protected final e:Lio/appmetrica/analytics/impl/Dg;

.field protected final f:Lio/appmetrica/analytics/impl/w6;

.field public final g:Lio/appmetrica/analytics/impl/d0;

.field protected final h:Lio/appmetrica/analytics/impl/vi;

.field public i:Lio/appmetrica/analytics/impl/pb;

.field public final j:Lio/appmetrica/analytics/impl/Bf;

.field public final k:Lio/appmetrica/analytics/impl/N9;

.field public final l:Lio/appmetrica/analytics/impl/Je;

.field public final m:Lio/appmetrica/analytics/impl/en;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0xd

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Integer;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    aput-object v3, v4, v1

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    sput-object v0, Lio/appmetrica/analytics/impl/J2;->n:Ljava/util/HashSet;

    new-instance v0, Lio/appmetrica/analytics/impl/H2;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/H2;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/J2;->o:Lio/appmetrica/analytics/impl/H2;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Eh;Lio/appmetrica/analytics/impl/N9;Lio/appmetrica/analytics/impl/s6;Lio/appmetrica/analytics/impl/Qn;Lio/appmetrica/analytics/impl/Dg;Lio/appmetrica/analytics/impl/w6;Lio/appmetrica/analytics/impl/d0;Lio/appmetrica/analytics/impl/Je;)V
    .locals 0

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/J2;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/J2;->d:Lio/appmetrica/analytics/impl/Qn;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/J2;->e:Lio/appmetrica/analytics/impl/Dg;

    iput-object p8, p0, Lio/appmetrica/analytics/impl/J2;->f:Lio/appmetrica/analytics/impl/w6;

    iput-object p9, p0, Lio/appmetrica/analytics/impl/J2;->g:Lio/appmetrica/analytics/impl/d0;

    iput-object p10, p0, Lio/appmetrica/analytics/impl/J2;->l:Lio/appmetrica/analytics/impl/Je;

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/I3;->b()Lio/appmetrica/analytics/internal/CounterConfiguration;

    move-result-object p2

    invoke-virtual {p2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object p2

    iput-object p2, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/I3;->b()Lio/appmetrica/analytics/internal/CounterConfiguration;

    move-result-object p3

    invoke-virtual {p3}, Lio/appmetrica/analytics/internal/CounterConfiguration;->isLogEnabled()Ljava/lang/Boolean;

    move-result-object p3

    invoke-static {p3}, Lio/appmetrica/analytics/impl/Z2;->a(Ljava/lang/Boolean;)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x1

    invoke-virtual {p2, p3}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->setEnabled(Z)V

    :cond_0
    iput-object p5, p0, Lio/appmetrica/analytics/impl/J2;->j:Lio/appmetrica/analytics/impl/Bf;

    new-instance p2, Lio/appmetrica/analytics/impl/en;

    invoke-direct {p2, p1}, Lio/appmetrica/analytics/impl/en;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/J2;->m:Lio/appmetrica/analytics/impl/en;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)Lio/appmetrica/analytics/impl/Pn;
    .locals 4

    .prologue
    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    move-object v1, p1

    goto :goto_0

    :cond_0
    instance-of v1, p1, Lio/appmetrica/analytics/impl/O1;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    move-object v1, v0

    goto :goto_0

    :cond_1
    move-object v1, p1

    move-object p1, v0

    :goto_0
    new-instance v2, Lio/appmetrica/analytics/impl/V;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->j:Lio/appmetrica/analytics/impl/Bf;

    invoke-interface {v3}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v0, v0, v3}, Lio/appmetrica/analytics/impl/V;-><init>(Lio/appmetrica/analytics/impl/vn;Ljava/util/ArrayList;Ljava/lang/String;)V

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/N9;->b:Lio/appmetrica/analytics/impl/Um;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/N9;->c:Lio/appmetrica/analytics/impl/X2;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-static {v1, v2, v0, p1, v3}, Lio/appmetrica/analytics/impl/Sn;->a(Ljava/lang/Throwable;Lio/appmetrica/analytics/impl/V;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p1

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Pn;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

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

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7ce"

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

.method public final a(Lio/appmetrica/analytics/impl/V;)V
    .locals 13

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/c0;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/N9;->b:Lio/appmetrica/analytics/impl/Um;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/N9;->c:Lio/appmetrica/analytics/impl/X2;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-direct {v0, p1, v1, v2}, Lio/appmetrica/analytics/impl/c0;-><init>(Lio/appmetrica/analytics/impl/V;Ljava/lang/String;Ljava/lang/Boolean;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->g:Lio/appmetrica/analytics/impl/d0;

    invoke-virtual {v2, v0}, Lio/appmetrica/analytics/impl/d0;->a(Lio/appmetrica/analytics/impl/c0;)Lio/appmetrica/analytics/impl/T5;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v3, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v3, Lio/appmetrica/analytics/impl/N3;

    sget-object v4, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v4, 0x1750

    const-string v5, ""

    invoke-direct {v3, v0, v5, v4, v2}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v0}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v0, v3, v4}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7cf"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lio/appmetrica/analytics/impl/V;->a:Lio/appmetrica/analytics/impl/vn;

    if-eqz p1, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\uf7d0"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p1, Lio/appmetrica/analytics/impl/vn;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf7d1"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, Lio/appmetrica/analytics/impl/vn;->c:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "\uf7d2"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, p1, Lio/appmetrica/analytics/impl/vn;->b:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "\uf7d3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/vn;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf7d4"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p1, Lio/appmetrica/analytics/impl/vn;->f:Ljava/util/List;

    const/16 v11, 0x3e

    const/4 v12, 0x0

    const-string v5, "\uf7d5"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v12}, La7/r;->j0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Ll7/l;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :cond_0
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    aput-object p2, v2, v0

    const-string p1, "\uf7d6"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    aput-object p2, v2, v0

    const-string v0, "\uf7d7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/E8;->b:Lio/appmetrica/analytics/impl/ql;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/E8;->a:Lio/appmetrica/analytics/impl/Gc;

    invoke-virtual {v2, v1, p1, p2}, Lio/appmetrica/analytics/impl/ql;->b(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final a(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_0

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

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v1, v0}, Lio/appmetrica/analytics/impl/J2;->putAppEnvironmentValue(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Q5;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v0, p1, v1, v3, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7d8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7d9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v1, v7

    move-object v2, p2

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    sget-object p1, Lio/appmetrica/analytics/impl/n9;->c:Lio/appmetrica/analytics/impl/n9;

    iput-object p1, v7, Lio/appmetrica/analytics/impl/Q5;->l:Lio/appmetrica/analytics/impl/n9;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p2

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, p2, p1, v2, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final b(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_0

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

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v1, v0}, Lio/appmetrica/analytics/impl/J2;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b()Z
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Eh;->f()Z

    move-result v0

    return v0
.end method

.method public final clearAppEnvironment()V
    .locals 9

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf7da"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/N3;->n()Lio/appmetrica/analytics/impl/Q5;

    move-result-object v3

    new-instance v8, Lio/appmetrica/analytics/impl/uh;

    new-instance v7, Lio/appmetrica/analytics/impl/Eh;

    new-instance v2, Lio/appmetrica/analytics/impl/Af;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v2, v4}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v4, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v5, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v4, v5}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v5, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v1

    :try_start_0
    iget-object v6, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-direct {v7, v2, v4, v5, v6}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, v8}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final d(Ljava/lang/String;)V
    .locals 9

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Eh;->f()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p0;->c()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->i:Lio/appmetrica/analytics/impl/pb;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/pb;->a:Landroid/os/Handler;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/pb;->b:Lio/appmetrica/analytics/impl/J2;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/pb;->c:Lio/appmetrica/analytics/impl/qb;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/Eh;->e:Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v7, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v2, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v8, Lio/appmetrica/analytics/impl/N3;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const-string v3, ""

    const/4 v6, 0x0

    const/4 v5, 0x3

    move-object v2, v8

    move-object v4, p1

    invoke-direct/range {v2 .. v7}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v2, p1, v1, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    :cond_0
    return-void
.end method

.method public final e(Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/vi;->d:Lio/appmetrica/analytics/impl/p0;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/p0;->b()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->i:Lio/appmetrica/analytics/impl/pb;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/pb;->a:Landroid/os/Handler;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/pb;->b:Lio/appmetrica/analytics/impl/J2;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/pb;->c:Lio/appmetrica/analytics/impl/qb;

    invoke-static {v1, v2, v0}, Lio/appmetrica/analytics/impl/pb;->a(Landroid/os/Handler;Lio/appmetrica/analytics/impl/J2;Ljava/lang/Runnable;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const-string v2, ""

    const/4 v5, 0x0

    const/16 v4, 0x1900

    move-object v1, v7

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v0, v1, p1, v3, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    const/4 v0, 0x0

    iput-boolean v0, p1, Lio/appmetrica/analytics/impl/Eh;->e:Z

    return-void
.end method

.method public final getPluginExtension()Lio/appmetrica/analytics/plugins/IPluginReporter;
    .locals 0

    return-object p0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    const-string v0, "\uf7db"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public k()V
    .locals 11

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Eh;->d:Lio/appmetrica/analytics/impl/tf;

    monitor-enter v1

    :try_start_0
    iget-object v3, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v1

    iget-object v4, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v4}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v10

    sget-object v4, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    if-eqz v2, :cond_0

    iget-object v2, v2, Lio/appmetrica/analytics/impl/tf;->a:Lio/appmetrica/analytics/impl/pf;

    if-eqz v2, :cond_0

    :try_start_1
    const-string v5, "\uf7dc"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/pf;->c()Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v4, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_0
    new-instance v2, Lio/appmetrica/analytics/impl/N3;

    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, ""

    sget-object v4, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v8, 0x1800

    const/4 v9, 0x0

    move-object v5, v2

    invoke-direct/range {v5 .. v10}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/N3;->c(Ljava/lang/String;)V

    invoke-static {v2, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v1, v4, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void

    :catchall_1
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final pauseSession()V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf7dd"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/J2;->d(Ljava/lang/String;)V

    return-void
.end method

.method public final putAppEnvironmentValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    aput-object p2, v2, v0

    const-string p1, "\uf7de"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    aput-object p2, v2, v0

    const-string v0, "\uf7df"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, Lio/appmetrica/analytics/impl/N3;->b(Ljava/lang/String;Ljava/lang/String;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v3

    new-instance p1, Lio/appmetrica/analytics/impl/uh;

    new-instance v7, Lio/appmetrica/analytics/impl/Eh;

    new-instance p2, Lio/appmetrica/analytics/impl/Af;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {p2, v2}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v2, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v2, v4}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v4, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v1

    :try_start_0
    iget-object v5, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-direct {v7, p2, v2, v4, v5}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final reportAdRevenue(Lio/appmetrica/analytics/AdRevenue;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/J2;->reportAdRevenue(Lio/appmetrica/analytics/AdRevenue;Z)V

    return-void
.end method

.method public final reportAdRevenue(Lio/appmetrica/analytics/AdRevenue;Z)V
    .locals 10

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    new-instance v1, Lio/appmetrica/analytics/impl/E;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->m:Lio/appmetrica/analytics/impl/en;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-direct {v1, p1, p2, v2, v3}, Lio/appmetrica/analytics/impl/E;-><init>(Lio/appmetrica/analytics/AdRevenue;ZLio/appmetrica/analytics/impl/en;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v3}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v3

    invoke-static {v3, v1}, Lio/appmetrica/analytics/impl/N3;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/E;)Lio/appmetrica/analytics/impl/N3;

    move-result-object v5

    new-instance v1, Lio/appmetrica/analytics/impl/uh;

    new-instance v9, Lio/appmetrica/analytics/impl/Eh;

    new-instance v3, Lio/appmetrica/analytics/impl/Af;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v4, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v6, v2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v4, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v6, v2, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v2

    :try_start_0
    iget-object v7, v2, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-direct {v9, v3, v4, v6, v7}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    move-object v4, v1

    invoke-direct/range {v4 .. v9}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7e0"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adRevenue:Ljava/math/BigDecimal;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e1"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->currency:Ljava/util/Currency;

    invoke-virtual {v2}, Ljava/util/Currency;->getCurrencyCode()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e2"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adType:Lio/appmetrica/analytics/AdType;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e3"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adNetwork:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e4"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adUnitId:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e5"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adUnitName:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e6"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adPlacementId:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e7"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->adPlacementName:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lio/appmetrica/analytics/AdRevenue;->precision:Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7e9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lio/appmetrica/analytics/AdRevenue;->payload:Ljava/util/Map;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hb;->b(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\uf7ea"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, "\uf7eb"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1
.end method

.method public final reportAnr(Ljava/util/Map;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Thread;",
            "[",
            "Ljava/lang/StackTraceElement;",
            ">;)V"
        }
    .end annotation

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/f0;

    invoke-direct {v0, p0, p1}, Lio/appmetrica/analytics/impl/f0;-><init>(Lio/appmetrica/analytics/impl/g0;Ljava/util/Map;)V

    new-instance p1, Lio/appmetrica/analytics/impl/e0;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/e0;-><init>(Lio/appmetrica/analytics/impl/f0;)V

    new-instance v0, Lio/appmetrica/analytics/impl/ma;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/ma;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v1

    iget-object v1, v1, Lio/appmetrica/analytics/impl/c4;->a:Lio/appmetrica/analytics/impl/s6;

    invoke-interface {p1}, Lio/appmetrica/analytics/impl/Bn;->a()Ljava/lang/Thread;

    move-result-object v2

    new-instance v3, Lio/appmetrica/analytics/impl/V;

    const/4 v4, 0x0

    :try_start_0
    invoke-interface {p1}, Lio/appmetrica/analytics/impl/Bn;->b()[Ljava/lang/StackTraceElement;

    move-result-object v5
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v5, :cond_0

    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v5
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-object v5, v4

    :catch_1
    :cond_0
    :goto_0
    invoke-interface {v0, v2, v5}, Lio/appmetrica/analytics/coreapi/internal/backport/BiFunction;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/appmetrica/analytics/impl/vn;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Lio/appmetrica/analytics/impl/An;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/An;-><init>()V

    new-instance v8, Ljava/util/TreeMap;

    invoke-direct {v8, v7}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    :try_start_2
    invoke-interface {p1}, Lio/appmetrica/analytics/impl/Bn;->c()Ljava/util/Map;

    move-result-object v4
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    if-eqz v4, :cond_1

    invoke-virtual {v8, v4}, Ljava/util/TreeMap;->putAll(Ljava/util/Map;)V

    :cond_1
    invoke-virtual {v8}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Thread;

    if-eq v7, v2, :cond_2

    if-nez v7, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/StackTraceElement;

    invoke-interface {v0, v7, v4}, Lio/appmetrica/analytics/coreapi/internal/backport/BiFunction;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/appmetrica/analytics/impl/vn;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, v5, v6, p1}, Lio/appmetrica/analytics/impl/V;-><init>(Lio/appmetrica/analytics/impl/vn;Ljava/util/ArrayList;Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Lio/appmetrica/analytics/impl/J2;->a(Lio/appmetrica/analytics/impl/V;)V

    return-void
.end method

.method public final reportECommerce(Lio/appmetrica/analytics/ecommerce/ECommerceEvent;)V
    .locals 10

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7ec"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/ecommerce/ECommerceEvent;->getPublicDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, Lio/appmetrica/analytics/impl/Jf;->toProto()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/impl/Ci;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v3}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v3

    new-instance v5, Lio/appmetrica/analytics/impl/N3;

    invoke-direct {v5, v3}, Lio/appmetrica/analytics/impl/N3;-><init>(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const v3, 0xa028

    iput v3, v5, Lio/appmetrica/analytics/impl/Q5;->d:I

    iget-object v3, v2, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/protobuf/nano/MessageNano;

    invoke-static {v3}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/io/Base64Utils;->compressBase64([B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Lio/appmetrica/analytics/impl/N3;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v5, Lio/appmetrica/analytics/impl/Q5;->b:Ljava/lang/String;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/Ci;->b:Lio/appmetrica/analytics/impl/c3;

    invoke-interface {v2}, Lio/appmetrica/analytics/impl/c3;->getBytesTruncated()I

    move-result v2

    iput v2, v5, Lio/appmetrica/analytics/impl/Q5;->g:I

    new-instance v2, Lio/appmetrica/analytics/impl/uh;

    new-instance v9, Lio/appmetrica/analytics/impl/Eh;

    new-instance v3, Lio/appmetrica/analytics/impl/Af;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v4, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v6, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v4, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v6, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v1

    :try_start_0
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-direct {v9, v3, v4, v6, v7}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    move-object v4, v2

    invoke-direct/range {v4 .. v9}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_0
    return-void
.end method

.method public final reportError(Lio/appmetrica/analytics/plugins/PluginErrorDetails;Ljava/lang/String;)V
    .locals 6

    .prologue
    const/4 v0, 0x1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->l:Lio/appmetrica/analytics/impl/Je;

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Je;->a(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object p1, v2

    :goto_0
    new-instance v1, Lio/appmetrica/analytics/impl/Cg;

    invoke-direct {v1, p2, p1}, Lio/appmetrica/analytics/impl/Cg;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/impl/Pn;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->e:Lio/appmetrica/analytics/impl/Dg;

    invoke-virtual {v3, v1}, Lio/appmetrica/analytics/impl/Dg;->a(Lio/appmetrica/analytics/impl/Cg;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object v1

    invoke-static {v1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v4, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v4, Lio/appmetrica/analytics/impl/N3;

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v5, 0x1708

    invoke-direct {v4, v1, p2, v5, v3}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v3

    invoke-virtual {p1, v3, v1, v0, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p2, v0, v1

    const-string p2, "\uf7ed"

    invoke-static {p2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportError(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lio/appmetrica/analytics/impl/J2;->reportError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reportError(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 6

    .prologue
    const/4 v0, 0x1

    new-instance v1, Lio/appmetrica/analytics/impl/v6;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->l:Lio/appmetrica/analytics/impl/Je;

    const/4 v3, 0x0

    if-eqz p3, :cond_0

    invoke-virtual {v2, p3}, Lio/appmetrica/analytics/impl/Je;->a(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object p3, v3

    :goto_0
    new-instance v2, Lio/appmetrica/analytics/impl/Cg;

    invoke-direct {v2, p2, p3}, Lio/appmetrica/analytics/impl/Cg;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/impl/Pn;)V

    invoke-direct {v1, v2, p1}, Lio/appmetrica/analytics/impl/v6;-><init>(Lio/appmetrica/analytics/impl/Cg;Ljava/lang/String;)V

    iget-object p3, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->f:Lio/appmetrica/analytics/impl/w6;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/w6;->a(Lio/appmetrica/analytics/impl/v6;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object v1

    invoke-static {v1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v4, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v4, Lio/appmetrica/analytics/impl/N3;

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v5, 0x1708

    invoke-direct {v4, v1, p2, v5, v2}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v2

    invoke-virtual {p3, v2, v1, v0, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object p3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    aput-object p2, v1, v0

    const-string p1, "\uf7ee"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/v6;

    new-instance v1, Lio/appmetrica/analytics/impl/Cg;

    invoke-virtual {p0, p3}, Lio/appmetrica/analytics/impl/J2;->a(Ljava/lang/Throwable;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p3

    invoke-direct {v1, p2, p3}, Lio/appmetrica/analytics/impl/Cg;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/impl/Pn;)V

    invoke-direct {v0, v1, p1}, Lio/appmetrica/analytics/impl/v6;-><init>(Lio/appmetrica/analytics/impl/Cg;Ljava/lang/String;)V

    iget-object p3, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->f:Lio/appmetrica/analytics/impl/w6;

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/impl/w6;->a(Lio/appmetrica/analytics/impl/v6;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v2, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v2, Lio/appmetrica/analytics/impl/N3;

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v3, 0x1708

    invoke-direct {v2, v0, p2, v3, v1}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v0}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {p3, v1, v0, v3, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object p3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    aput-object p2, v0, v3

    const-string p1, "\uf7ef"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportError(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/Cg;

    invoke-virtual {p0, p2}, Lio/appmetrica/analytics/impl/J2;->a(Ljava/lang/Throwable;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p2

    invoke-direct {v0, p1, p2}, Lio/appmetrica/analytics/impl/Cg;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/impl/Pn;)V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->e:Lio/appmetrica/analytics/impl/Dg;

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/impl/Dg;->a(Lio/appmetrica/analytics/impl/Cg;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object v0

    invoke-static {v0}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v2, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v2, Lio/appmetrica/analytics/impl/N3;

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v3, 0x1704

    invoke-direct {v2, v0, p1, v3, v1}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v0}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {p2, v1, v0, v3, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-array v0, v3, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const-string p1, "\uf7f0"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportEvent(Lio/appmetrica/analytics/ModuleEvent;)V
    .locals 7

    .prologue
    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getType()I

    move-result v0

    sget-object v1, Lio/appmetrica/analytics/impl/J2;->n:Ljava/util/HashSet;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v0, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v0, Lio/appmetrica/analytics/impl/N3;

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getValue()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getName()Ljava/lang/String;

    move-result-object v3

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v4, 0x2000

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getType()I

    move-result v5

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getCategory()Lio/appmetrica/analytics/ModuleEvent$Category;

    move-result-object v1

    sget-object v2, Lio/appmetrica/analytics/impl/F8;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    sget-object v1, Lio/appmetrica/analytics/impl/n9;->d:Lio/appmetrica/analytics/impl/n9;

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    sget-object v1, Lio/appmetrica/analytics/impl/n9;->b:Lio/appmetrica/analytics/impl/n9;

    :goto_0
    iput-object v1, v0, Lio/appmetrica/analytics/impl/Q5;->l:Lio/appmetrica/analytics/impl/n9;

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getEnvironment()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lio/appmetrica/analytics/impl/hb;->b(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Q5;->c:Ljava/lang/String;

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getExtras()Ljava/util/Map;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getExtras()Ljava/util/Map;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Q5;->p:Ljava/util/Map;

    :cond_3
    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getServiceDataReporterType()I

    move-result v3

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent;->getAttributes()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v1, v0, v2, v3, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    :goto_1
    return-void
.end method

.method public final reportEvent(Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7d8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const-string v2, ""

    const/4 v5, 0x0

    const/4 v4, 0x1

    move-object v1, v7

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v0, v1, p1, v3, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final reportEvent(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7d8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\uf7d9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v1, v7

    move-object v2, p2

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p2

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, p2, p1, v2, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final reportEvent(Ljava/lang/String;Ljava/util/Map;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const-string v2, ""

    const/4 v5, 0x0

    const/4 v4, 0x1

    move-object v1, v7

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    const/4 v2, 0x1

    invoke-virtual {v0, v7, v1, v2, p2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7d8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\uf7d9"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportRevenue(Lio/appmetrica/analytics/Revenue;)V
    .locals 11

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/I2;->a:Lio/appmetrica/analytics/impl/Mi;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Mi;->a(Lio/appmetrica/analytics/Revenue;)Lio/appmetrica/analytics/impl/po;

    move-result-object v0

    iget-boolean v1, v0, Lio/appmetrica/analytics/impl/po;->a:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    new-instance v1, Lio/appmetrica/analytics/impl/Ni;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-direct {v1, p1, v3}, Lio/appmetrica/analytics/impl/Ni;-><init>(Lio/appmetrica/analytics/Revenue;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v3, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v4}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v4

    invoke-static {v4, v1}, Lio/appmetrica/analytics/impl/N3;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/Ni;)Lio/appmetrica/analytics/impl/N3;

    move-result-object v6

    new-instance v1, Lio/appmetrica/analytics/impl/uh;

    new-instance v10, Lio/appmetrica/analytics/impl/Eh;

    new-instance v4, Lio/appmetrica/analytics/impl/Af;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v4, v5}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v5, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v7, v3, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v5, v7}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v7, v3, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v3

    :try_start_0
    iget-object v8, v3, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    invoke-direct {v10, v4, v5, v7, v8}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    move-object v5, v1

    invoke-direct/range {v5 .. v10}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "\uf7f1"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p1, Lio/appmetrica/analytics/Revenue;->productID:Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf7f2"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p1, Lio/appmetrica/analytics/Revenue;->quantity:Ljava/lang/Integer;

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf7f3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, Lio/appmetrica/analytics/Revenue;->priceMicros:J

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "\uf7f4"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lio/appmetrica/analytics/Revenue;->currency:Ljava/util/Currency;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v3

    throw p1

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "\uf7f5"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/po;->b:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final reportUnhandledException(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 7

    .prologue
    const/4 v0, 0x1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->l:Lio/appmetrica/analytics/impl/Je;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Je;->a(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/Pn;->a:Lio/appmetrica/analytics/impl/Fn;

    const-string v4, ""

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object v3, v3, Lio/appmetrica/analytics/impl/Fn;->a:Ljava/lang/String;

    invoke-static {v3, v4}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    :goto_0
    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->d:Lio/appmetrica/analytics/impl/Qn;

    invoke-virtual {v3, v1}, Lio/appmetrica/analytics/impl/Qn;->a(Lio/appmetrica/analytics/impl/Pn;)Lio/appmetrica/analytics/impl/W5;

    move-result-object v1

    invoke-static {v1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v5, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    new-instance v5, Lio/appmetrica/analytics/impl/N3;

    const/16 v6, 0x1703

    invoke-direct {v5, v1, v4, v6, v3}, Lio/appmetrica/analytics/impl/N3;-><init>([BLjava/lang/String;ILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v1, v0, v4}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-virtual {p1}, Lio/appmetrica/analytics/plugins/PluginErrorDetails;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v0, v2

    const-string p1, "\uf7f6"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final reportUnhandledException(Ljava/lang/Throwable;)V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/V;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->j:Lio/appmetrica/analytics/impl/Bf;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v2, v1}, Lio/appmetrica/analytics/impl/V;-><init>(Lio/appmetrica/analytics/impl/vn;Ljava/util/ArrayList;Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/N9;->b:Lio/appmetrica/analytics/impl/Um;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/J2;->k:Lio/appmetrica/analytics/impl/N9;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/N9;->c:Lio/appmetrica/analytics/impl/X2;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-static {p1, v0, v2, v1, v3}, Lio/appmetrica/analytics/impl/Sn;->a(Ljava/lang/Throwable;Lio/appmetrica/analytics/impl/V;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Pn;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/uh;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7ce"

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

.method public final reportUserProfile(Lio/appmetrica/analytics/profile/UserProfile;)V
    .locals 9

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/co;

    sget-object v1, Lio/appmetrica/analytics/impl/co;->c:[I

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/co;-><init>([I)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/profile/UserProfile;->getUserProfileUpdates()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/profile/UserProfileUpdate;

    invoke-virtual {v1}, Lio/appmetrica/analytics/profile/UserProfileUpdate;->getUserProfileUpdatePatcher()Lio/appmetrica/analytics/impl/do;

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-interface {v1, v2}, Lio/appmetrica/analytics/impl/do;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-interface {v1, v0}, Lio/appmetrica/analytics/impl/do;->a(Lio/appmetrica/analytics/impl/co;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lio/appmetrica/analytics/impl/ho;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/ho;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    iget-object v4, v0, Lio/appmetrica/analytics/impl/co;->a:Landroid/util/SparseArray;

    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v3, v4, :cond_2

    iget-object v4, v0, Lio/appmetrica/analytics/impl/co;->a:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/HashMap;

    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/appmetrica/analytics/impl/eo;

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Lio/appmetrica/analytics/impl/eo;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/eo;

    iput-object v0, p1, Lio/appmetrica/analytics/impl/ho;->a:[Lio/appmetrica/analytics/impl/eo;

    sget-object v0, Lio/appmetrica/analytics/impl/J2;->o:Lio/appmetrica/analytics/impl/H2;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/H2;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v0

    iget-boolean v1, v0, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/N3;->a(Lio/appmetrica/analytics/impl/ho;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v4

    new-instance p1, Lio/appmetrica/analytics/impl/uh;

    new-instance v8, Lio/appmetrica/analytics/impl/Eh;

    new-instance v3, Lio/appmetrica/analytics/impl/Af;

    iget-object v5, v1, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v3, v5}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v5, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v6, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v5, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v6, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v1

    :try_start_0
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-direct {v8, v3, v5, v6, v7}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-array v0, v2, [Ljava/lang/Object;

    const-string v1, "\uf7f7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_3

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_3
    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "\uf7f8"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/po;->b:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_3
    return-void
.end method

.method public final resumeSession()V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/J2;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf7f9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final sendEventsBuffer()V
    .locals 8

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "\uf7fa"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    iget-object v7, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v1, Lio/appmetrica/analytics/impl/N3;

    const-string v3, ""

    const/4 v6, 0x0

    const-string v4, ""

    const/16 v5, 0x100

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v0, v1, v2, v4, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final setDataSendingEnabled(Z)V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setDataSendingEnabled(Z)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const-string p1, "\uf7fb"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final setSessionExtra(Ljava/lang/String;[B)V
    .locals 8

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v6, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v7, Lio/appmetrica/analytics/impl/N3;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const-string v2, ""

    const/4 v5, 0x0

    const/4 v3, 0x0

    const/16 v4, 0x2001

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    if-nez p2, :cond_0

    const/4 p2, 0x0

    new-array p2, p2, [B

    :cond_0
    invoke-static {p1, p2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, v7, Lio/appmetrica/analytics/impl/Q5;->p:Ljava/util/Map;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, p1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p2

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, p2, p1, v2, v1}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    return-void
.end method

.method public final setUserProfileID(Ljava/lang/String;)V
    .locals 9

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->getApiKey()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v2

    new-instance v4, Lio/appmetrica/analytics/impl/N3;

    invoke-direct {v4, v2}, Lio/appmetrica/analytics/impl/N3;-><init>(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const v2, 0xa002

    iput v2, v4, Lio/appmetrica/analytics/impl/Q5;->d:I

    invoke-virtual {v4, p1}, Lio/appmetrica/analytics/impl/N3;->c(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Lio/appmetrica/analytics/impl/N3;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v4, Lio/appmetrica/analytics/impl/Q5;->b:Ljava/lang/String;

    new-instance v2, Lio/appmetrica/analytics/impl/uh;

    new-instance v8, Lio/appmetrica/analytics/impl/Eh;

    new-instance v3, Lio/appmetrica/analytics/impl/Af;

    iget-object v5, v1, Lio/appmetrica/analytics/impl/I3;->a:Lio/appmetrica/analytics/impl/Af;

    invoke-direct {v3, v5}, Lio/appmetrica/analytics/impl/Af;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    new-instance v5, Lio/appmetrica/analytics/internal/CounterConfiguration;

    iget-object v6, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-direct {v5, v6}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfiguration;)V

    iget-object v6, v1, Lio/appmetrica/analytics/impl/Eh;->c:Lio/appmetrica/analytics/impl/E8;

    monitor-enter v1

    :try_start_0
    iget-object v7, v1, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-direct {v8, v3, v5, v6, v7}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;Ljava/lang/String;)V

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v3, v2

    invoke-direct/range {v3 .. v8}, Lio/appmetrica/analytics/impl/uh;-><init>(Lio/appmetrica/analytics/impl/Q5;ZILjava/util/HashMap;Lio/appmetrica/analytics/impl/Eh;)V

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/uh;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/J2;->c:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\uf7fc"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->wrapToTag(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method
