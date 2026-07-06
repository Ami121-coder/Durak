.class public final Lio/appmetrica/analytics/impl/ql;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Dc;

.field public final b:Lio/appmetrica/analytics/impl/Cc;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Dc;Lio/appmetrica/analytics/impl/Cc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ql;->a:Lio/appmetrica/analytics/impl/Dc;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/ql;->b:Lio/appmetrica/analytics/impl/Cc;

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Dc;

    invoke-direct {v0, p2, p1}, Lio/appmetrica/analytics/impl/Dc;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    new-instance v1, Lio/appmetrica/analytics/impl/Cc;

    invoke-direct {v1, p2, p1}, Lio/appmetrica/analytics/impl/Cc;-><init>(Ljava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/ql;-><init>(Lio/appmetrica/analytics/impl/Dc;Lio/appmetrica/analytics/impl/Cc;)V

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    .prologue
    const/4 v0, 0x2

    const/4 v1, 0x3

    const/4 v2, 0x1

    const/4 v3, 0x0

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Ljava/util/AbstractMap;->size()I

    move-result v4

    iget-object v5, p0, Lio/appmetrica/analytics/impl/ql;->a:Lio/appmetrica/analytics/impl/Dc;

    iget-object v5, v5, Lio/appmetrica/analytics/impl/Dc;->c:Lio/appmetrica/analytics/impl/n4;

    iget v5, v5, Lio/appmetrica/analytics/impl/n4;->a:I

    if-lt v4, v5, :cond_1

    invoke-virtual {p1}, Ljava/util/AbstractMap;->size()I

    move-result v4

    if-ne v5, v4, :cond_0

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/ql;->a:Lio/appmetrica/analytics/impl/Dc;

    iget-object p3, p1, Lio/appmetrica/analytics/impl/Dc;->d:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    const-string v4, "\ufcf1"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, p1, Lio/appmetrica/analytics/impl/Dc;->e:Ljava/lang/String;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Dc;->c:Lio/appmetrica/analytics/impl/n4;

    iget p1, p1, Lio/appmetrica/analytics/impl/n4;->a:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v5, v1, v3

    aput-object p1, v1, v2

    aput-object p2, v1, v0

    invoke-virtual {p3, v4, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    :goto_0
    iget-object v4, p0, Lio/appmetrica/analytics/impl/ql;->b:Lio/appmetrica/analytics/impl/Cc;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v4, p1, Lio/appmetrica/analytics/impl/Gc;->a:I

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v5

    add-int/2addr v4, v5

    :cond_2
    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v4, v5

    goto :goto_1

    :cond_3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v5

    add-int/2addr v4, v5

    :cond_4
    :goto_1
    const/16 v5, 0x1194

    if-le v4, v5, :cond_5

    iget-object p1, p0, Lio/appmetrica/analytics/impl/ql;->b:Lio/appmetrica/analytics/impl/Cc;

    iget-object p3, p1, Lio/appmetrica/analytics/impl/Cc;->b:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Cc;->a:Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v3

    aput-object v4, v1, v2

    aput-object p2, v1, v0

    const-string p1, "\ufcf2"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_2
    monitor-exit p0

    return v3

    :cond_5
    :try_start_1
    invoke-virtual {p1, p2, p3}, Lio/appmetrica/analytics/impl/Gc;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return v2

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final b(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .prologue
    if-eqz p1, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ql;->a:Lio/appmetrica/analytics/impl/Dc;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Dc;->a:Lio/appmetrica/analytics/impl/Wm;

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Wm;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ql;->a:Lio/appmetrica/analytics/impl/Dc;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Dc;->b:Lio/appmetrica/analytics/impl/Wm;

    invoke-virtual {v0, p3}, Lio/appmetrica/analytics/impl/Wm;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz p3, :cond_0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/ql;->a(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1
    if-eqz p3, :cond_2

    invoke-virtual {p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/ql;->a(Lio/appmetrica/analytics/impl/Gc;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method
