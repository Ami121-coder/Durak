.class public final Landroidx/media3/exoplayer/source/l;
.super Landroidx/media3/exoplayer/source/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/l$b;
    }
.end annotation


# instance fields
.field private final h:J

.field private i:Lv0/r;


# direct methods
.method private constructor <init>(Lv0/r;JLandroidx/media3/exoplayer/source/j;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/l;->i:Lv0/r;

    iput-wide p2, p0, Landroidx/media3/exoplayer/source/l;->h:J

    return-void
.end method

.method synthetic constructor <init>(Lv0/r;JLandroidx/media3/exoplayer/source/j;Landroidx/media3/exoplayer/source/l$a;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/l;-><init>(Lv0/r;JLandroidx/media3/exoplayer/source/j;)V

    return-void
.end method


# virtual methods
.method protected A()V
    .locals 0

    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;
    .locals 0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/l;->e()Lv0/r;

    move-result-object p1

    iget-object p2, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p1, Lv0/r;->b:Lv0/r$h;

    iget-object p2, p2, Lv0/r$h;->b:Ljava/lang/String;

    const-string p3, "Externally loaded mediaItems require a MIME type."

    invoke-static {p2, p3}, Ly0/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Landroidx/media3/exoplayer/source/k;

    iget-object p1, p1, Lv0/r;->b:Lv0/r$h;

    iget-object p3, p1, Lv0/r$h;->a:Landroid/net/Uri;

    iget-object p1, p1, Lv0/r$h;->b:Ljava/lang/String;

    const/4 p4, 0x0

    invoke-direct {p2, p3, p1, p4}, Landroidx/media3/exoplayer/source/k;-><init>(Landroid/net/Uri;Ljava/lang/String;Landroidx/media3/exoplayer/source/j;)V

    return-object p2
.end method

.method public declared-synchronized e()Lv0/r;
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/l;->i:Lv0/r;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public h(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/k;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/k;->h()V

    return-void
.end method

.method public m()V
    .locals 0

    return-void
.end method

.method public declared-synchronized p(Lv0/r;)V
    .locals 0

    .prologue
    monitor-enter p0

    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/l;->i:Lv0/r;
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

.method protected y(Lb1/n;)V
    .locals 8

    new-instance p1, Ln1/v;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/l;->h:J

    const/4 v6, 0x0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/l;->e()Lv0/r;

    move-result-object v7

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v7}, Ln1/v;-><init>(JZZZLjava/lang/Object;Lv0/r;)V

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->z(Lv0/b0;)V

    return-void
.end method
