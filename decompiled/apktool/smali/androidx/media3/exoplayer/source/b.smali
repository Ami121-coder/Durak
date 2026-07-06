.class public final Landroidx/media3/exoplayer/source/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/q;
.implements Landroidx/media3/exoplayer/source/q$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/b$a;
    }
.end annotation


# instance fields
.field public final b:Landroidx/media3/exoplayer/source/q;

.field private c:Landroidx/media3/exoplayer/source/q$a;

.field private d:[Landroidx/media3/exoplayer/source/b$a;

.field private e:J

.field f:J

.field g:J

.field private h:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/q;ZJJ)V
    .locals 0

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    const/4 p1, 0x0

    new-array p1, p1, [Landroidx/media3/exoplayer/source/b$a;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    if-eqz p2, :cond_0

    move-wide p1, p3

    goto :goto_0

    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/b;->e:J

    iput-wide p3, p0, Landroidx/media3/exoplayer/source/b;->f:J

    iput-wide p5, p0, Landroidx/media3/exoplayer/source/b;->g:J

    return-void
.end method

.method private a(JLandroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/v2;
    .locals 8

    .prologue
    iget-wide v0, p3, Landroidx/media3/exoplayer/v2;->a:J

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/b;->f:J

    sub-long v4, p1, v2

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Ly0/n0;->p(JJJ)J

    move-result-wide v0

    iget-wide v2, p3, Landroidx/media3/exoplayer/v2;->b:J

    iget-wide v4, p0, Landroidx/media3/exoplayer/source/b;->g:J

    const-wide/high16 v6, -0x8000000000000000L

    cmp-long v6, v4, v6

    if-nez v6, :cond_0

    const-wide p1, 0x7fffffffffffffffL

    move-wide v6, p1

    goto :goto_0

    :cond_0
    sub-long/2addr v4, p1

    move-wide v6, v4

    :goto_0
    const-wide/16 v4, 0x0

    invoke-static/range {v2 .. v7}, Ly0/n0;->p(JJJ)J

    move-result-wide p1

    iget-wide v2, p3, Landroidx/media3/exoplayer/v2;->a:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_1

    iget-wide v2, p3, Landroidx/media3/exoplayer/v2;->b:J

    cmp-long v2, p1, v2

    if-nez v2, :cond_1

    return-object p3

    :cond_1
    new-instance p3, Landroidx/media3/exoplayer/v2;

    invoke-direct {p3, v0, v1, p1, p2}, Landroidx/media3/exoplayer/v2;-><init>(JJ)V

    return-object p3
.end method

.method private static k(J[Lq1/y;)Z
    .locals 3

    .prologue
    const-wide/16 v0, 0x0

    cmp-long p0, p0, v0

    const/4 p1, 0x0

    if-eqz p0, :cond_1

    array-length p0, p2

    move v0, p1

    :goto_0
    if-ge v0, p0, :cond_1

    aget-object v1, p2, v0

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lq1/y;->r()Landroidx/media3/common/a;

    move-result-object v1

    iget-object v2, v1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    iget-object v1, v1, Landroidx/media3/common/a;->j:Ljava/lang/String;

    invoke-static {v2, v1}, Lv0/u;->a(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return p1
.end method


# virtual methods
.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/q;->b(Landroidx/media3/exoplayer/q1;)Z

    move-result p1

    return p1
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 3

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/b;->f:J

    cmp-long v2, p1, v0

    if-nez v2, :cond_0

    return-wide v0

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/b;->a(JLandroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/v2;

    move-result-object p3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->c(JLandroidx/media3/exoplayer/v2;)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    .prologue
    iget-object p1, p0, Landroidx/media3/exoplayer/source/b;->h:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/b;->c:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/q$a;->d(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public discardBuffer(JZ)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    return-void
.end method

.method public bridge synthetic e(Landroidx/media3/exoplayer/source/f0;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/b;->h(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method f()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/b;->e:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public g([Lq1/y;[Z[Ln1/t;[ZJ)J
    .locals 12

    .prologue
    move-object v0, p0

    move-object v1, p3

    array-length v2, v1

    new-array v2, v2, [Landroidx/media3/exoplayer/source/b$a;

    iput-object v2, v0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    array-length v2, v1

    new-array v2, v2, [Ln1/t;

    const/4 v10, 0x0

    move v3, v10

    :goto_0
    array-length v4, v1

    const/4 v11, 0x0

    if-ge v3, v4, :cond_1

    iget-object v4, v0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    aget-object v5, v1, v3

    check-cast v5, Landroidx/media3/exoplayer/source/b$a;

    aput-object v5, v4, v3

    if-eqz v5, :cond_0

    iget-object v11, v5, Landroidx/media3/exoplayer/source/b$a;->b:Ln1/t;

    :cond_0
    aput-object v11, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    move-object v4, p1

    move-object v5, p2

    move-object v6, v2

    move-object/from16 v7, p4

    move-wide/from16 v8, p5

    invoke-interface/range {v3 .. v9}, Landroidx/media3/exoplayer/source/q;->g([Lq1/y;[Z[Ln1/t;[ZJ)J

    move-result-wide v3

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/b;->f()Z

    move-result v5

    if-eqz v5, :cond_2

    iget-wide v5, v0, Landroidx/media3/exoplayer/source/b;->f:J

    cmp-long v7, p5, v5

    if-nez v7, :cond_2

    move-object v7, p1

    invoke-static {v5, v6, p1}, Landroidx/media3/exoplayer/source/b;->k(J[Lq1/y;)Z

    move-result v5

    if-eqz v5, :cond_2

    move-wide v5, v3

    goto :goto_1

    :cond_2
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    :goto_1
    iput-wide v5, v0, Landroidx/media3/exoplayer/source/b;->e:J

    cmp-long v5, v3, p5

    if-eqz v5, :cond_4

    iget-wide v5, v0, Landroidx/media3/exoplayer/source/b;->f:J

    cmp-long v5, v3, v5

    if-ltz v5, :cond_3

    iget-wide v5, v0, Landroidx/media3/exoplayer/source/b;->g:J

    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v7, v5, v7

    if-eqz v7, :cond_4

    cmp-long v5, v3, v5

    if-gtz v5, :cond_3

    goto :goto_2

    :cond_3
    move v5, v10

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v5, 0x1

    :goto_3
    invoke-static {v5}, Ly0/a;->g(Z)V

    :goto_4
    array-length v5, v1

    if-ge v10, v5, :cond_8

    aget-object v5, v2, v10

    if-nez v5, :cond_5

    iget-object v5, v0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    aput-object v11, v5, v10

    goto :goto_5

    :cond_5
    iget-object v6, v0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    aget-object v7, v6, v10

    if-eqz v7, :cond_6

    iget-object v7, v7, Landroidx/media3/exoplayer/source/b$a;->b:Ln1/t;

    if-eq v7, v5, :cond_7

    :cond_6
    new-instance v7, Landroidx/media3/exoplayer/source/b$a;

    invoke-direct {v7, p0, v5}, Landroidx/media3/exoplayer/source/b$a;-><init>(Landroidx/media3/exoplayer/source/b;Ln1/t;)V

    aput-object v7, v6, v10

    :cond_7
    :goto_5
    iget-object v5, v0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    aget-object v5, v5, v10

    aput-object v5, v1, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_8
    return-wide v3
.end method

.method public getBufferedPositionUs()J
    .locals 7

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getBufferedPositionUs()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    iget-wide v4, p0, Landroidx/media3/exoplayer/source/b;->g:J

    cmp-long v6, v4, v2

    if-eqz v6, :cond_0

    cmp-long v4, v0, v4

    if-ltz v4, :cond_0

    goto :goto_0

    :cond_0
    return-wide v0

    :cond_1
    :goto_0
    return-wide v2
.end method

.method public getNextLoadPositionUs()J
    .locals 7

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getNextLoadPositionUs()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    iget-wide v4, p0, Landroidx/media3/exoplayer/source/b;->g:J

    cmp-long v6, v4, v2

    if-eqz v6, :cond_0

    cmp-long v4, v0, v4

    if-ltz v4, :cond_0

    goto :goto_0

    :cond_0
    return-wide v0

    :cond_1
    :goto_0
    return-wide v2
.end method

.method public getTrackGroups()Ln1/y;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getTrackGroups()Ln1/y;

    move-result-object v0

    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/b;->c:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    return-void
.end method

.method public i(Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b;->h:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    return-void
.end method

.method public isLoading()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->isLoading()Z

    move-result v0

    return v0
.end method

.method public j(Landroidx/media3/exoplayer/source/q$a;J)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b;->c:Landroidx/media3/exoplayer/source/q$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/q;->j(Landroidx/media3/exoplayer/source/q$a;J)V

    return-void
.end method

.method public l(JJ)V
    .locals 0

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/b;->f:J

    iput-wide p3, p0, Landroidx/media3/exoplayer/source/b;->g:J

    return-void
.end method

.method public maybeThrowPrepareError()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->h:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->maybeThrowPrepareError()V

    return-void

    :cond_0
    throw v0
.end method

.method public readDiscontinuity()J
    .locals 9

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/b;->f()Z

    move-result v0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v0, :cond_1

    iget-wide v3, p0, Landroidx/media3/exoplayer/source/b;->e:J

    iput-wide v1, p0, Landroidx/media3/exoplayer/source/b;->e:J

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/b;->readDiscontinuity()J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-eqz v0, :cond_0

    move-wide v3, v5

    :cond_0
    return-wide v3

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->readDiscontinuity()J

    move-result-wide v3

    cmp-long v0, v3, v1

    if-nez v0, :cond_2

    return-wide v1

    :cond_2
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/b;->f:J

    cmp-long v0, v3, v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ltz v0, :cond_3

    move v0, v2

    goto :goto_0

    :cond_3
    move v0, v1

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-wide v5, p0, Landroidx/media3/exoplayer/source/b;->g:J

    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v0, v5, v7

    if-eqz v0, :cond_4

    cmp-long v0, v3, v5

    if-gtz v0, :cond_5

    :cond_4
    move v1, v2

    :cond_5
    invoke-static {v1}, Ly0/a;->g(Z)V

    return-wide v3
.end method

.method public reevaluateBuffer(J)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->reevaluateBuffer(J)V

    return-void
.end method

.method public seekToUs(J)J
    .locals 5

    .prologue
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Landroidx/media3/exoplayer/source/b;->e:J

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->d:[Landroidx/media3/exoplayer/source/b$a;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/b$a;->b()V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->seekToUs(J)J

    move-result-wide v0

    cmp-long p1, v0, p1

    if-eqz p1, :cond_2

    iget-wide p1, p0, Landroidx/media3/exoplayer/source/b;->f:J

    cmp-long p1, v0, p1

    if-ltz p1, :cond_3

    iget-wide p1, p0, Landroidx/media3/exoplayer/source/b;->g:J

    const-wide/high16 v3, -0x8000000000000000L

    cmp-long v3, p1, v3

    if-eqz v3, :cond_2

    cmp-long p1, v0, p1

    if-gtz p1, :cond_3

    :cond_2
    const/4 v2, 0x1

    :cond_3
    invoke-static {v2}, Ly0/a;->g(Z)V

    return-wide v0
.end method
