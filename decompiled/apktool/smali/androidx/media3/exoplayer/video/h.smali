.class final Landroidx/media3/exoplayer/video/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/h$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/video/h$a;

.field private final b:Landroidx/media3/exoplayer/video/g;

.field private final c:Landroidx/media3/exoplayer/video/g$a;

.field private final d:Ly0/f0;

.field private final e:Ly0/f0;

.field private final f:Ly0/p;

.field private g:Lv0/h0;

.field private h:Lv0/h0;

.field private i:J

.field private j:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/h$a;Landroidx/media3/exoplayer/video/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->a:Landroidx/media3/exoplayer/video/h$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    new-instance p1, Landroidx/media3/exoplayer/video/g$a;

    invoke-direct {p1}, Landroidx/media3/exoplayer/video/g$a;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->c:Landroidx/media3/exoplayer/video/g$a;

    new-instance p1, Ly0/f0;

    invoke-direct {p1}, Ly0/f0;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->d:Ly0/f0;

    new-instance p1, Ly0/f0;

    invoke-direct {p1}, Ly0/f0;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->e:Ly0/f0;

    new-instance p1, Ly0/p;

    invoke-direct {p1}, Ly0/p;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    sget-object p1, Lv0/h0;->e:Lv0/h0;

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->h:Lv0/h0;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Landroidx/media3/exoplayer/video/h;->j:J

    return-void
.end method

.method private a()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    invoke-virtual {v0}, Ly0/p;->d()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->a:Landroidx/media3/exoplayer/video/h$a;

    invoke-interface {v0}, Landroidx/media3/exoplayer/video/h$a;->a()V

    return-void
.end method

.method private static c(Ly0/f0;)Ljava/lang/Object;
    .locals 2

    .prologue
    invoke-virtual {p0}, Ly0/f0;->l()I

    move-result v0

    const/4 v1, 0x1

    if-lez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    :goto_1
    invoke-virtual {p0}, Ly0/f0;->l()I

    move-result v0

    if-le v0, v1, :cond_1

    invoke-virtual {p0}, Ly0/f0;->i()Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Ly0/f0;->i()Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private f(J)Z
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->e:Ly0/f0;

    invoke-virtual {v0, p1, p2}, Ly0/f0;->j(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-wide v2, p0, Landroidx/media3/exoplayer/video/h;->i:J

    cmp-long p2, v0, v2

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/video/h;->i:J

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private g(J)Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->d:Ly0/f0;

    invoke-virtual {v0, p1, p2}, Ly0/f0;->j(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv0/h0;

    const/4 p2, 0x0

    if-nez p1, :cond_0

    return p2

    :cond_0
    sget-object v0, Lv0/h0;->e:Lv0/h0;

    invoke-virtual {p1, v0}, Lv0/h0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->h:Lv0/h0;

    invoke-virtual {p1, v0}, Lv0/h0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p1, p0, Landroidx/media3/exoplayer/video/h;->h:Lv0/h0;

    const/4 p1, 0x1

    return p1

    :cond_1
    return p2
.end method

.method private i(Z)V
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    invoke-virtual {v0}, Ly0/p;->d()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-direct {p0, v4, v5}, Landroidx/media3/exoplayer/video/h;->g(J)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->a:Landroidx/media3/exoplayer/video/h$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/video/h;->h:Lv0/h0;

    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/video/h$a;->onVideoSizeChanged(Lv0/h0;)V

    :cond_0
    if-eqz p1, :cond_1

    const-wide/16 v0, -0x1

    :goto_0
    move-wide v2, v0

    goto :goto_1

    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/h;->c:Landroidx/media3/exoplayer/video/g$a;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/g$a;->g()J

    move-result-wide v0

    goto :goto_0

    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/video/h;->a:Landroidx/media3/exoplayer/video/h$a;

    iget-wide v6, p0, Landroidx/media3/exoplayer/video/h;->i:J

    iget-object p1, p0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/g;->i()Z

    move-result v8

    invoke-interface/range {v1 .. v8}, Landroidx/media3/exoplayer/video/h$a;->b(JJJZ)V

    return-void
.end method


# virtual methods
.method public b()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    invoke-virtual {v0}, Ly0/p;->a()V

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Landroidx/media3/exoplayer/video/h;->j:J

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->e:Ly0/f0;

    invoke-virtual {v0}, Ly0/f0;->l()I

    move-result v0

    if-lez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->e:Ly0/f0;

    invoke-static {v0}, Landroidx/media3/exoplayer/video/h;->c(Ly0/f0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    iget-object v1, p0, Landroidx/media3/exoplayer/video/h;->e:Ly0/f0;

    const-wide/16 v2, 0x0

    invoke-virtual {v1, v2, v3, v0}, Ly0/f0;->a(JLjava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->g:Lv0/h0;

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->d:Ly0/f0;

    invoke-virtual {v0}, Ly0/f0;->l()I

    move-result v0

    if-lez v0, :cond_2

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->d:Ly0/f0;

    invoke-static {v0}, Landroidx/media3/exoplayer/video/h;->c(Ly0/f0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/h0;

    iput-object v0, p0, Landroidx/media3/exoplayer/video/h;->g:Lv0/h0;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->d:Ly0/f0;

    invoke-virtual {v0}, Ly0/f0;->c()V

    :cond_2
    :goto_0
    return-void
.end method

.method public d(J)Z
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/h;->j:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    cmp-long p1, v0, p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public e()Z
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/g;->d(Z)Z

    move-result v0

    return v0
.end method

.method public h(JJ)V
    .locals 15

    .prologue
    move-object v0, p0

    :goto_0
    iget-object v1, v0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    invoke-virtual {v1}, Ly0/p;->c()Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, v0, Landroidx/media3/exoplayer/video/h;->f:Ly0/p;

    invoke-virtual {v1}, Ly0/p;->b()J

    move-result-wide v13

    invoke-direct {p0, v13, v14}, Landroidx/media3/exoplayer/video/h;->f(J)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/video/g;->j()V

    :cond_0
    iget-object v2, v0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    iget-wide v9, v0, Landroidx/media3/exoplayer/video/h;->i:J

    const/4 v11, 0x0

    iget-object v12, v0, Landroidx/media3/exoplayer/video/h;->c:Landroidx/media3/exoplayer/video/g$a;

    move-wide v3, v13

    move-wide/from16 v5, p1

    move-wide/from16 v7, p3

    invoke-virtual/range {v2 .. v12}, Landroidx/media3/exoplayer/video/g;->c(JJJJZLandroidx/media3/exoplayer/video/g$a;)I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x3

    if-eq v1, v2, :cond_2

    const/4 v2, 0x4

    if-eq v1, v2, :cond_2

    const/4 v2, 0x5

    if-ne v1, v2, :cond_1

    return-void

    :cond_1
    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_2
    iput-wide v13, v0, Landroidx/media3/exoplayer/video/h;->j:J

    invoke-direct {p0}, Landroidx/media3/exoplayer/video/h;->a()V

    goto :goto_0

    :cond_3
    iput-wide v13, v0, Landroidx/media3/exoplayer/video/h;->j:J

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    const/4 v2, 0x0

    :goto_1
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/video/h;->i(Z)V

    goto :goto_0

    :cond_5
    return-void
.end method

.method public j(F)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/video/h;->b:Landroidx/media3/exoplayer/video/g;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/g;->r(F)V

    return-void
.end method
