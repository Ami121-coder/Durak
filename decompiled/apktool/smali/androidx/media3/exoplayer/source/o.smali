.class public final Landroidx/media3/exoplayer/source/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/q;
.implements Landroidx/media3/exoplayer/source/q$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/o$a;
    }
.end annotation


# instance fields
.field public final b:Landroidx/media3/exoplayer/source/r$b;

.field private final c:J

.field private final d:Lr1/b;

.field private e:Landroidx/media3/exoplayer/source/r;

.field private f:Landroidx/media3/exoplayer/source/q;

.field private g:Landroidx/media3/exoplayer/source/q$a;

.field private h:Landroidx/media3/exoplayer/source/o$a;

.field private i:Z

.field private j:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/o;->d:Lr1/b;

    iput-wide p3, p0, Landroidx/media3/exoplayer/source/o;->c:J

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->j:J

    return-void
.end method

.method private i(J)J
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/o;->j:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    move-wide p1, v0

    :cond_0
    return-wide p1
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/r$b;)V
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/o;->c:J

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/o;->i(J)J

    move-result-wide v0

    iget-object v2, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/exoplayer/source/r;

    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/exoplayer/source/r;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/o;->d:Lr1/b;

    invoke-interface {v2, p1, v3, v0, v1}, Landroidx/media3/exoplayer/source/r;->d(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/q$a;

    if-eqz v2, :cond_0

    invoke-interface {p1, p0, v0, v1}, Landroidx/media3/exoplayer/source/q;->j(Landroidx/media3/exoplayer/source/q$a;J)V

    :cond_0
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/q;->b(Landroidx/media3/exoplayer/q1;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->c(JLandroidx/media3/exoplayer/v2;)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(Landroidx/media3/exoplayer/source/q;)V
    .locals 1

    .prologue
    iget-object p1, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/q$a;->d(Landroidx/media3/exoplayer/source/q;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/o$a;

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/o$a;->b(Landroidx/media3/exoplayer/source/r$b;)V

    :cond_0
    return-void
.end method

.method public discardBuffer(JZ)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    return-void
.end method

.method public bridge synthetic e(Landroidx/media3/exoplayer/source/f0;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->k(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public f()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/o;->j:J

    return-wide v0
.end method

.method public g([Lq1/y;[Z[Ln1/t;[ZJ)J
    .locals 13

    .prologue
    move-object v0, p0

    iget-wide v1, v0, Landroidx/media3/exoplayer/source/o;->j:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v5, v1, v3

    if-eqz v5, :cond_0

    iget-wide v5, v0, Landroidx/media3/exoplayer/source/o;->c:J

    cmp-long v5, p5, v5

    if-nez v5, :cond_0

    move-wide v11, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v11, p5

    :goto_0
    iput-wide v3, v0, Landroidx/media3/exoplayer/source/o;->j:J

    iget-object v1, v0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroidx/media3/exoplayer/source/q;

    move-object v7, p1

    move-object v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    invoke-interface/range {v6 .. v12}, Landroidx/media3/exoplayer/source/q;->g([Lq1/y;[Z[Ln1/t;[ZJ)J

    move-result-wide v1

    return-wide v1
.end method

.method public getBufferedPositionUs()J
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getBufferedPositionUs()J

    move-result-wide v0

    return-wide v0
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getNextLoadPositionUs()J

    move-result-wide v0

    return-wide v0
.end method

.method public getTrackGroups()Ln1/y;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getTrackGroups()Ln1/y;

    move-result-object v0

    return-object v0
.end method

.method public h()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/o;->c:J

    return-wide v0
.end method

.method public isLoading()Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->isLoading()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public j(Landroidx/media3/exoplayer/source/q$a;J)V
    .locals 0

    .prologue
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/q$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    if-eqz p1, :cond_0

    iget-wide p2, p0, Landroidx/media3/exoplayer/source/o;->c:J

    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/source/o;->i(J)J

    move-result-wide p2

    invoke-interface {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/q;->j(Landroidx/media3/exoplayer/source/q$a;J)V

    :cond_0
    return-void
.end method

.method public k(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    return-void
.end method

.method public l(J)V
    .locals 0

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->j:J

    return-void
.end method

.method public m()V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/exoplayer/source/r;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/r;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/source/r;->h(Landroidx/media3/exoplayer/source/q;)V

    :cond_0
    return-void
.end method

.method public maybeThrowPrepareError()V
    .locals 3

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->maybeThrowPrepareError()V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/exoplayer/source/r;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r;->m()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/o$a;

    if-eqz v1, :cond_2

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/o;->i:Z

    if-nez v2, :cond_1

    const/4 v2, 0x1

    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/o;->i:Z

    iget-object v2, p0, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v1, v2, v0}, Landroidx/media3/exoplayer/source/o$a;->a(Landroidx/media3/exoplayer/source/r$b;Ljava/io/IOException;)V

    :cond_1
    :goto_1
    return-void

    :cond_2
    throw v0
.end method

.method public n(Landroidx/media3/exoplayer/source/r;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/exoplayer/source/r;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/exoplayer/source/r;

    return-void
.end method

.method public readDiscontinuity()J
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->readDiscontinuity()J

    move-result-wide v0

    return-wide v0
.end method

.method public reevaluateBuffer(J)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->reevaluateBuffer(J)V

    return-void
.end method

.method public seekToUs(J)J
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->seekToUs(J)J

    move-result-wide p1

    return-wide p1
.end method
