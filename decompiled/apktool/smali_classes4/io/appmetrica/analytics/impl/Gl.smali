.class public final Lio/appmetrica/analytics/impl/Gl;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/qa;

.field public final b:Ljava/util/HashMap;

.field public c:Lio/appmetrica/analytics/impl/em;

.field public final d:Lio/appmetrica/analytics/impl/El;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/qa;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/qa;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->a:Lio/appmetrica/analytics/impl/qa;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    const/4 v0, 0x0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->c:Lio/appmetrica/analytics/impl/em;

    new-instance v0, Lio/appmetrica/analytics/impl/El;

    invoke-direct {v0, p0}, Lio/appmetrica/analytics/impl/El;-><init>(Lio/appmetrica/analytics/impl/Gl;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->d:Lio/appmetrica/analytics/impl/El;

    return-void
.end method

.method public static final a()Lio/appmetrica/analytics/impl/Gl;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Fl;->a:Lio/appmetrica/analytics/impl/Gl;

    return-object v0
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Yl;)Lio/appmetrica/analytics/impl/zm;
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    iget-object v1, p2, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/zm;

    const/4 v1, 0x1

    if-nez v0, :cond_1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    iget-object v3, p2, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/zm;

    if-nez v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/zm;

    new-instance v1, Lio/appmetrica/analytics/impl/Am;

    iget-object v3, p2, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Gl;->d:Lio/appmetrica/analytics/impl/El;

    invoke-direct {v1, p1, v3, p3, v4}, Lio/appmetrica/analytics/impl/Am;-><init>(Landroid/content/Context;Ljava/lang/String;Lio/appmetrica/analytics/impl/Yl;Lio/appmetrica/analytics/impl/El;)V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/zm;-><init>(Lio/appmetrica/analytics/impl/Am;)V

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zm;->f()V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v2

    goto :goto_2

    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_2
    if-eqz v1, :cond_2

    invoke-virtual {v0, p3}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/Yl;)V

    :cond_2
    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Pl;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Gl;->b:Ljava/util/HashMap;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Gl;->a:Lio/appmetrica/analytics/impl/qa;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/R4;->a:Ljava/lang/String;

    invoke-virtual {v1, p1, p2}, Lio/appmetrica/analytics/impl/qa;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Gl;->c:Lio/appmetrica/analytics/impl/em;

    if-eqz p1, :cond_0

    invoke-interface {p2, p1}, Lio/appmetrica/analytics/impl/Pl;->a(Lio/appmetrica/analytics/impl/em;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
