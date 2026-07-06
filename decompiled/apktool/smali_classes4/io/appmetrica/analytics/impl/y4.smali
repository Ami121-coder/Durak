.class public final Lio/appmetrica/analytics/impl/y4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Fa;
.implements Lio/appmetrica/analytics/impl/Pl;
.implements Lio/appmetrica/analytics/impl/Ha;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/R4;

.field public final c:Lio/appmetrica/analytics/impl/zm;

.field public final d:Lio/appmetrica/analytics/impl/yh;

.field public final e:Lio/appmetrica/analytics/impl/F4;

.field public final f:Lio/appmetrica/analytics/impl/kn;

.field public g:Ljava/util/ArrayList;

.field public final h:Lio/appmetrica/analytics/impl/S4;

.field public final i:Lio/appmetrica/analytics/impl/kg;

.field public final j:Lio/appmetrica/analytics/impl/U3;

.field public final k:Lio/appmetrica/analytics/impl/pg;

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Gl;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/kg;)V
    .locals 10

    new-instance v5, Lio/appmetrica/analytics/impl/yh;

    iget-object v0, p4, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    invoke-direct {v5, v0}, Lio/appmetrica/analytics/impl/yh;-><init>(Lio/appmetrica/analytics/impl/p4;)V

    new-instance v7, Lio/appmetrica/analytics/impl/S4;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/S4;-><init>()V

    new-instance v8, Lio/appmetrica/analytics/impl/A4;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/A4;-><init>()V

    new-instance v9, Lio/appmetrica/analytics/impl/pg;

    invoke-direct {v9}, Lio/appmetrica/analytics/impl/pg;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v9}, Lio/appmetrica/analytics/impl/y4;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Gl;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/yh;Lio/appmetrica/analytics/impl/kg;Lio/appmetrica/analytics/impl/S4;Lio/appmetrica/analytics/impl/A4;Lio/appmetrica/analytics/impl/pg;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Gl;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/yh;Lio/appmetrica/analytics/impl/kg;Lio/appmetrica/analytics/impl/S4;Lio/appmetrica/analytics/impl/A4;Lio/appmetrica/analytics/impl/pg;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/y4;->l:Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/y4;->a:Landroid/content/Context;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/y4;->b:Lio/appmetrica/analytics/impl/R4;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/y4;->d:Lio/appmetrica/analytics/impl/yh;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/y4;->h:Lio/appmetrica/analytics/impl/S4;

    invoke-static {p0}, Lio/appmetrica/analytics/impl/A4;->a(Lio/appmetrica/analytics/impl/y4;)Lio/appmetrica/analytics/impl/F4;

    move-result-object p5

    iput-object p5, p0, Lio/appmetrica/analytics/impl/y4;->e:Lio/appmetrica/analytics/impl/F4;

    invoke-static {p4}, Lio/appmetrica/analytics/impl/y4;->b(Lio/appmetrica/analytics/impl/q4;)V

    iget-object p4, p4, Lio/appmetrica/analytics/impl/q4;->a:Lio/appmetrica/analytics/impl/Yl;

    invoke-virtual {p2, p1, p3, p4}, Lio/appmetrica/analytics/impl/Gl;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Yl;)Lio/appmetrica/analytics/impl/zm;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/y4;->c:Lio/appmetrica/analytics/impl/zm;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object p4

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/oa;->c()Lio/appmetrica/analytics/impl/U;

    move-result-object p4

    invoke-static {p1, p4}, Lio/appmetrica/analytics/impl/V3;->a(Lio/appmetrica/analytics/impl/zm;Lio/appmetrica/analytics/impl/U;)Lio/appmetrica/analytics/impl/U3;

    move-result-object p4

    iput-object p4, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {p8, p0, p1}, Lio/appmetrica/analytics/impl/A4;->a(Lio/appmetrica/analytics/impl/y4;Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/kn;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/y4;->f:Lio/appmetrica/analytics/impl/kn;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/y4;->i:Lio/appmetrica/analytics/impl/kg;

    iput-object p9, p0, Lio/appmetrica/analytics/impl/y4;->k:Lio/appmetrica/analytics/impl/pg;

    invoke-virtual {p2, p3, p0}, Lio/appmetrica/analytics/impl/Gl;->a(Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Pl;)V

    return-void
.end method

.method public static b(Lio/appmetrica/analytics/impl/q4;)V
    .locals 1

    iget-object p0, p0, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/p4;->n:Ljava/lang/Boolean;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, p0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->c()Lio/appmetrica/analytics/impl/U;

    move-result-object v0

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/U;->b(Z)V

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/U3;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    return-object v0
.end method

.method public final a(Landroid/os/ResultReceiver;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->k:Lio/appmetrica/analytics/impl/pg;

    new-instance v1, Lio/appmetrica/analytics/impl/x4;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/x4;-><init>(Landroid/os/ResultReceiver;)V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/pg;->a(Lio/appmetrica/analytics/impl/eg;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Il;Lio/appmetrica/analytics/impl/em;)V
    .locals 4

    .prologue
    iget-object p2, p0, Lio/appmetrica/analytics/impl/y4;->l:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/Ya;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Ya;->a:Landroid/os/ResultReceiver;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Ya;->c:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object v1

    invoke-static {v2, p1, v1}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/Il;Lio/appmetrica/analytics/impl/T3;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    monitor-exit p2

    return-void

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/v4;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->e:Lio/appmetrica/analytics/impl/F4;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/E4;

    invoke-direct {v1, p2}, Lio/appmetrica/analytics/impl/E4;-><init>(Lio/appmetrica/analytics/impl/v4;)V

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/G2;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/F2;)Z

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ya;)V
    .locals 4

    .prologue
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    if-eqz p1, :cond_0

    iget-object v0, p1, Lio/appmetrica/analytics/impl/Ya;->b:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Ya;->a:Landroid/os/ResultReceiver;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/Ya;->c:Ljava/util/HashMap;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    move-object v2, v0

    move-object v0, v1

    :goto_0
    iget-object v3, p0, Lio/appmetrica/analytics/impl/y4;->c:Lio/appmetrica/analytics/impl/zm;

    invoke-virtual {v3, v0, v2}, Lio/appmetrica/analytics/impl/zm;->a(Ljava/util/List;Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {v3, v2}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object v3

    invoke-static {v1, v3}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/T3;)V

    :cond_1
    iget-object v3, p0, Lio/appmetrica/analytics/impl/y4;->c:Lio/appmetrica/analytics/impl/zm;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/zm;->g()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, p0, Lio/appmetrica/analytics/impl/y4;->l:Ljava/lang/Object;

    monitor-enter v3

    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lio/appmetrica/analytics/impl/y4;->f:Lio/appmetrica/analytics/impl/kn;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/kn;->c()V

    goto :goto_3

    :goto_2
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_3
    if-eqz v0, :cond_4

    iget-object p1, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {p1, v2}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object p1

    invoke-static {v1, p1}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/T3;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/em;)V
    .locals 7

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/y4;->h:Lio/appmetrica/analytics/impl/S4;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/S4;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/impl/v4;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/em;->l:Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v3

    iget-object v4, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {v4, v3}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object v3

    iget-object v2, v2, Lio/appmetrica/analytics/impl/v4;->c:Landroid/os/ResultReceiver;

    invoke-static {v2, v3}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/T3;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/appmetrica/analytics/impl/Ya;

    iget-object v4, v3, Lio/appmetrica/analytics/impl/Ya;->b:Ljava/util/List;

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Ya;->c:Ljava/util/HashMap;

    new-instance v6, Lio/appmetrica/analytics/impl/Wa;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/Wa;-><init>()V

    invoke-static {p1, v4, v5, v6}, Lio/appmetrica/analytics/impl/bm;->a(Lio/appmetrica/analytics/impl/em;Ljava/util/Collection;Ljava/util/Map;Ll7/a;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, v3, Lio/appmetrica/analytics/impl/Ya;->a:Landroid/os/ResultReceiver;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/Ya;->c:Ljava/util/HashMap;

    iget-object v5, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {v5, v3}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object v3

    invoke-static {v4, v3}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/T3;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/y4;->g:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Lio/appmetrica/analytics/impl/y4;->f:Lio/appmetrica/analytics/impl/kn;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/kn;->c()V

    :cond_3
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/p4;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->d:Lio/appmetrica/analytics/impl/yh;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/yh;->a:Lio/appmetrica/analytics/impl/p4;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/p4;->b(Lio/appmetrica/analytics/impl/p4;)Lio/appmetrica/analytics/impl/p4;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/yh;->a:Lio/appmetrica/analytics/impl/p4;

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/q4;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->c:Lio/appmetrica/analytics/impl/zm;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/q4;->a:Lio/appmetrica/analytics/impl/Yl;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/Yl;)V

    iget-object p1, p1, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/y4;->a(Lio/appmetrica/analytics/impl/p4;)V

    return-void
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/v4;)V
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->h:Lio/appmetrica/analytics/impl/S4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/S4;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->c:Lio/appmetrica/analytics/impl/zm;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/em;->l:Ljava/lang/String;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Em;->a(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/y4;->j:Lio/appmetrica/analytics/impl/U3;

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/impl/U3;->a(Ljava/util/HashMap;)Lio/appmetrica/analytics/impl/T3;

    move-result-object v0

    iget-object p1, p1, Lio/appmetrica/analytics/impl/v4;->c:Landroid/os/ResultReceiver;

    invoke-static {p1, v0}, Lio/appmetrica/analytics/impl/C6;->a(Landroid/os/ResultReceiver;Lio/appmetrica/analytics/impl/T3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b()Lio/appmetrica/analytics/impl/R4;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->b:Lio/appmetrica/analytics/impl/R4;

    return-object v0
.end method

.method public final declared-synchronized b(Lio/appmetrica/analytics/impl/v4;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->h:Lio/appmetrica/analytics/impl/S4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/S4;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c()Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->COMMUTATION:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    return-object v0
.end method

.method public final d()Lio/appmetrica/analytics/impl/p4;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->d:Lio/appmetrica/analytics/impl/yh;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/yh;->a:Lio/appmetrica/analytics/impl/p4;

    return-object v0
.end method

.method public final e()Lio/appmetrica/analytics/impl/kg;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->i:Lio/appmetrica/analytics/impl/kg;

    return-object v0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y4;->a:Landroid/content/Context;

    return-object v0
.end method
