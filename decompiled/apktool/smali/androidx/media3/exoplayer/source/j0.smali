.class final Landroidx/media3/exoplayer/source/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/q;
.implements Landroidx/media3/exoplayer/source/q$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/j0$a;
    }
.end annotation


# instance fields
.field private final b:Landroidx/media3/exoplayer/source/q;

.field private final c:J

.field private d:Landroidx/media3/exoplayer/source/q$a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/q;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iput-wide p2, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/source/q;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    return-object v0
.end method

.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 6

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/q1;->a()Landroidx/media3/exoplayer/q1$b;

    move-result-object v1

    iget-wide v2, p1, Landroidx/media3/exoplayer/q1;->a:J

    iget-wide v4, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Landroidx/media3/exoplayer/q1$b;->f(J)Landroidx/media3/exoplayer/q1$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/q1$b;->d()Landroidx/media3/exoplayer/q1;

    move-result-object p1

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/q;->b(Landroidx/media3/exoplayer/q1;)Z

    move-result p1

    return p1
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->c(JLandroidx/media3/exoplayer/v2;)J

    move-result-wide p1

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr p1, v0

    return-wide p1
.end method

.method public d(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/j0;->d:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/q$a;->d(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public discardBuffer(JZ)V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    return-void
.end method

.method public bridge synthetic e(Landroidx/media3/exoplayer/source/f0;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/j0;->f(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public f(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/j0;->d:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    return-void
.end method

.method public g([Lq1/y;[Z[Ln1/t;[ZJ)J
    .locals 12

    .prologue
    move-object v0, p0

    move-object v1, p3

    array-length v2, v1

    new-array v2, v2, [Ln1/t;

    const/4 v10, 0x0

    move v3, v10

    :goto_0
    array-length v4, v1

    const/4 v11, 0x0

    if-ge v3, v4, :cond_1

    aget-object v4, v1, v3

    check-cast v4, Landroidx/media3/exoplayer/source/j0$a;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/j0$a;->b()Ln1/t;

    move-result-object v11

    :cond_0
    aput-object v11, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v4, v0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long v8, p5, v4

    move-object v4, p1

    move-object v5, p2

    move-object v6, v2

    move-object/from16 v7, p4

    invoke-interface/range {v3 .. v9}, Landroidx/media3/exoplayer/source/q;->g([Lq1/y;[Z[Ln1/t;[ZJ)J

    move-result-wide v3

    :goto_1
    array-length v5, v1

    if-ge v10, v5, :cond_5

    aget-object v5, v2, v10

    if-nez v5, :cond_2

    aput-object v11, v1, v10

    goto :goto_2

    :cond_2
    aget-object v6, v1, v10

    if-eqz v6, :cond_3

    check-cast v6, Landroidx/media3/exoplayer/source/j0$a;

    invoke-virtual {v6}, Landroidx/media3/exoplayer/source/j0$a;->b()Ln1/t;

    move-result-object v6

    if-eq v6, v5, :cond_4

    :cond_3
    new-instance v6, Landroidx/media3/exoplayer/source/j0$a;

    iget-wide v7, v0, Landroidx/media3/exoplayer/source/j0;->c:J

    invoke-direct {v6, v5, v7, v8}, Landroidx/media3/exoplayer/source/j0$a;-><init>(Ln1/t;J)V

    aput-object v6, v1, v10

    :cond_4
    :goto_2
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_5
    iget-wide v1, v0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr v3, v1

    return-wide v3
.end method

.method public getBufferedPositionUs()J
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getBufferedPositionUs()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr v2, v0

    :goto_0
    return-wide v2
.end method

.method public getNextLoadPositionUs()J
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getNextLoadPositionUs()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr v2, v0

    :goto_0
    return-wide v2
.end method

.method public getTrackGroups()Ln1/y;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getTrackGroups()Ln1/y;

    move-result-object v0

    return-object v0
.end method

.method public isLoading()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->isLoading()Z

    move-result v0

    return v0
.end method

.method public j(Landroidx/media3/exoplayer/source/q$a;J)V
    .locals 2

    iput-object p1, p0, Landroidx/media3/exoplayer/source/j0;->d:Landroidx/media3/exoplayer/source/q$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr p2, v0

    invoke-interface {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/q;->j(Landroidx/media3/exoplayer/source/q$a;J)V

    return-void
.end method

.method public maybeThrowPrepareError()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->maybeThrowPrepareError()V

    return-void
.end method

.method public readDiscontinuity()J
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->readDiscontinuity()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr v2, v0

    :goto_0
    return-wide v2
.end method

.method public reevaluateBuffer(J)V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->reevaluateBuffer(J)V

    return-void
.end method

.method public seekToUs(J)J
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0;->b:Landroidx/media3/exoplayer/source/q;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->seekToUs(J)J

    move-result-wide p1

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j0;->c:J

    add-long/2addr p1, v0

    return-wide p1
.end method
