.class public final Landroidx/media3/exoplayer/w2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/s1;


# instance fields
.field private final b:Ly0/d;

.field private c:Z

.field private d:J

.field private e:J

.field private f:Lv0/v;


# direct methods
.method public constructor <init>(Ly0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/w2;->b:Ly0/d;

    sget-object p1, Lv0/v;->d:Lv0/v;

    iput-object p1, p0, Landroidx/media3/exoplayer/w2;->f:Lv0/v;

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    .prologue
    iput-wide p1, p0, Landroidx/media3/exoplayer/w2;->d:J

    iget-boolean p1, p0, Landroidx/media3/exoplayer/w2;->c:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/w2;->b:Ly0/d;

    invoke-interface {p1}, Ly0/d;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/w2;->e:J

    :cond_0
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/w2;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/w2;->b:Ly0/d;

    invoke-interface {v0}, Ly0/d;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/media3/exoplayer/w2;->e:J

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/w2;->c:Z

    :cond_0
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/w2;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/w2;->u()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/w2;->a(J)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/w2;->c:Z

    :cond_0
    return-void
.end method

.method public d(Lv0/v;)V
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/w2;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/w2;->u()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/w2;->a(J)V

    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/w2;->f:Lv0/v;

    return-void
.end method

.method public getPlaybackParameters()Lv0/v;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/w2;->f:Lv0/v;

    return-object v0
.end method

.method public synthetic k()Z
    .locals 1

    invoke-static {p0}, Landroidx/media3/exoplayer/r1;->a(Landroidx/media3/exoplayer/s1;)Z

    move-result v0

    return v0
.end method

.method public u()J
    .locals 7

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/w2;->d:J

    iget-boolean v2, p0, Landroidx/media3/exoplayer/w2;->c:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/w2;->b:Ly0/d;

    invoke-interface {v2}, Ly0/d;->elapsedRealtime()J

    move-result-wide v2

    iget-wide v4, p0, Landroidx/media3/exoplayer/w2;->e:J

    sub-long/2addr v2, v4

    iget-object v4, p0, Landroidx/media3/exoplayer/w2;->f:Lv0/v;

    iget v5, v4, Lv0/v;->a:F

    const/high16 v6, 0x3f800000    # 1.0f

    cmpl-float v5, v5, v6

    if-nez v5, :cond_0

    invoke-static {v2, v3}, Ly0/n0;->G0(J)J

    move-result-wide v2

    :goto_0
    add-long/2addr v0, v2

    goto :goto_1

    :cond_0
    invoke-virtual {v4, v2, v3}, Lv0/v;->a(J)J

    move-result-wide v2

    goto :goto_0

    :cond_1
    :goto_1
    return-wide v0
.end method
