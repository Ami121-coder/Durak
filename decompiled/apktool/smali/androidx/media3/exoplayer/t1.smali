.class final Landroidx/media3/exoplayer/t1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/t1$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/q;

.field public final b:Ljava/lang/Object;

.field public final c:[Ln1/t;

.field public d:Z

.field public e:Z

.field public f:Landroidx/media3/exoplayer/u1;

.field public g:Z

.field private final h:[Z

.field private final i:[Landroidx/media3/exoplayer/s2;

.field private final j:Lq1/d0;

.field private final k:Landroidx/media3/exoplayer/l2;

.field private l:Landroidx/media3/exoplayer/t1;

.field private m:Ln1/y;

.field private n:Lq1/e0;

.field private o:J


# direct methods
.method public constructor <init>([Landroidx/media3/exoplayer/s2;JLq1/d0;Lr1/b;Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/u1;Lq1/e0;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    iput-wide p2, p0, Landroidx/media3/exoplayer/t1;->o:J

    iput-object p4, p0, Landroidx/media3/exoplayer/t1;->j:Lq1/d0;

    iput-object p6, p0, Landroidx/media3/exoplayer/t1;->k:Landroidx/media3/exoplayer/l2;

    iget-object v0, p7, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object p2, v0, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/exoplayer/t1;->b:Ljava/lang/Object;

    iput-object p7, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    sget-object p2, Ln1/y;->d:Ln1/y;

    iput-object p2, p0, Landroidx/media3/exoplayer/t1;->m:Ln1/y;

    iput-object p8, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    array-length p2, p1

    new-array p2, p2, [Ln1/t;

    iput-object p2, p0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    array-length p1, p1

    new-array p1, p1, [Z

    iput-object p1, p0, Landroidx/media3/exoplayer/t1;->h:[Z

    iget-wide v3, p7, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v5, p7, Landroidx/media3/exoplayer/u1;->d:J

    move-object v1, p6

    move-object v2, p5

    invoke-static/range {v0 .. v6}, Landroidx/media3/exoplayer/t1;->f(Landroidx/media3/exoplayer/source/r$b;Landroidx/media3/exoplayer/l2;Lr1/b;JJ)Landroidx/media3/exoplayer/source/q;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    return-void
.end method

.method private c([Ln1/t;)V
    .locals 3

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    array-length v2, v1

    if-ge v0, v2, :cond_1

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/s2;->c()I

    move-result v1

    const/4 v2, -0x2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    invoke-virtual {v1, v0}, Lq1/e0;->c(I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ln1/h;

    invoke-direct {v1}, Ln1/h;-><init>()V

    aput-object v1, p1, v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private static f(Landroidx/media3/exoplayer/source/r$b;Landroidx/media3/exoplayer/l2;Lr1/b;JJ)Landroidx/media3/exoplayer/source/q;
    .locals 7

    .prologue
    invoke-virtual {p1, p0, p2, p3, p4}, Landroidx/media3/exoplayer/l2;->h(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;

    move-result-object v1

    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p0, p5, p0

    if-eqz p0, :cond_0

    new-instance p0, Landroidx/media3/exoplayer/source/b;

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    move-object v0, p0

    move-wide v5, p5

    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/source/b;-><init>(Landroidx/media3/exoplayer/source/q;ZJJ)V

    move-object v1, p0

    :cond_0
    return-object v1
.end method

.method private g()V
    .locals 3

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->t()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    iget v2, v1, Lq1/e0;->a:I

    if-ge v0, v2, :cond_2

    invoke-virtual {v1, v0}, Lq1/e0;->c(I)Z

    move-result v1

    iget-object v2, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    iget-object v2, v2, Lq1/e0;->c:[Lq1/y;

    aget-object v2, v2, v0

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lq1/y;->disable()V

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method private h([Ln1/t;)V
    .locals 3

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    array-length v2, v1

    if-ge v0, v2, :cond_1

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/s2;->c()I

    move-result v1

    const/4 v2, -0x2

    if-ne v1, v2, :cond_0

    const/4 v1, 0x0

    aput-object v1, p1, v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private i()V
    .locals 3

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->t()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    iget v2, v1, Lq1/e0;->a:I

    if-ge v0, v2, :cond_2

    invoke-virtual {v1, v0}, Lq1/e0;->c(I)Z

    move-result v1

    iget-object v2, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    iget-object v2, v2, Lq1/e0;->c:[Lq1/y;

    aget-object v2, v2, v0

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lq1/y;->n()V

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method private t()Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->l:Landroidx/media3/exoplayer/t1;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private static w(Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/source/q;)V
    .locals 1

    .prologue
    :try_start_0
    instance-of v0, p1, Landroidx/media3/exoplayer/source/b;

    if-eqz v0, :cond_0

    check-cast p1, Landroidx/media3/exoplayer/source/b;

    iget-object p1, p1, Landroidx/media3/exoplayer/source/b;->b:Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/l2;->z(Landroidx/media3/exoplayer/source/q;)V

    goto :goto_1

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/l2;->z(Landroidx/media3/exoplayer/source/q;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    const-string p1, "MediaPeriodHolder"

    const-string v0, "Period release failed."

    invoke-static {p1, v0, p0}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method


# virtual methods
.method public A(J)J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v0

    sub-long/2addr p1, v0

    return-wide p1
.end method

.method public B(J)J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v0

    add-long/2addr p1, v0

    return-wide p1
.end method

.method public C()V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    instance-of v1, v0, Landroidx/media3/exoplayer/source/b;

    if-eqz v1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v1, v1, Landroidx/media3/exoplayer/u1;->d:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v1, v3

    if-nez v3, :cond_0

    const-wide/high16 v1, -0x8000000000000000L

    :cond_0
    check-cast v0, Landroidx/media3/exoplayer/source/b;

    const-wide/16 v3, 0x0

    invoke-virtual {v0, v3, v4, v1, v2}, Landroidx/media3/exoplayer/source/b;->l(JJ)V

    :cond_1
    return-void
.end method

.method public a(Lq1/e0;JZ)J
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    array-length v0, v0

    new-array v6, v0, [Z

    move-object v1, p0

    move-object v2, p1

    move-wide v3, p2

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/t1;->b(Lq1/e0;JZ[Z)J

    move-result-wide p1

    return-wide p1
.end method

.method public b(Lq1/e0;JZ[Z)J
    .locals 13

    .prologue
    move-object v0, p0

    move-object v1, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget v4, v1, Lq1/e0;->a:I

    const/4 v5, 0x1

    if-ge v3, v4, :cond_1

    iget-object v4, v0, Landroidx/media3/exoplayer/t1;->h:[Z

    if-nez p4, :cond_0

    iget-object v6, v0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    invoke-virtual {p1, v6, v3}, Lq1/e0;->b(Lq1/e0;I)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_1

    :cond_0
    move v5, v2

    :goto_1
    aput-boolean v5, v4, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/t1;->h([Ln1/t;)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->g()V

    iput-object v1, v0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->i()V

    iget-object v6, v0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-object v7, v1, Lq1/e0;->c:[Lq1/y;

    iget-object v8, v0, Landroidx/media3/exoplayer/t1;->h:[Z

    iget-object v9, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    move-object/from16 v10, p5

    move-wide v11, p2

    invoke-interface/range {v6 .. v12}, Landroidx/media3/exoplayer/source/q;->g([Lq1/y;[Z[Ln1/t;[ZJ)J

    move-result-wide v3

    iget-object v6, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    invoke-direct {p0, v6}, Landroidx/media3/exoplayer/t1;->c([Ln1/t;)V

    iput-boolean v2, v0, Landroidx/media3/exoplayer/t1;->e:Z

    move v6, v2

    :goto_2
    iget-object v7, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    array-length v8, v7

    if-ge v6, v8, :cond_5

    aget-object v7, v7, v6

    if-eqz v7, :cond_2

    invoke-virtual {p1, v6}, Lq1/e0;->c(I)Z

    move-result v7

    invoke-static {v7}, Ly0/a;->g(Z)V

    iget-object v7, v0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    aget-object v7, v7, v6

    invoke-interface {v7}, Landroidx/media3/exoplayer/s2;->c()I

    move-result v7

    const/4 v8, -0x2

    if-eq v7, v8, :cond_4

    iput-boolean v5, v0, Landroidx/media3/exoplayer/t1;->e:Z

    goto :goto_4

    :cond_2
    iget-object v7, v1, Lq1/e0;->c:[Lq1/y;

    aget-object v7, v7, v6

    if-nez v7, :cond_3

    move v7, v5

    goto :goto_3

    :cond_3
    move v7, v2

    :goto_3
    invoke-static {v7}, Ly0/a;->g(Z)V

    :cond_4
    :goto_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_5
    return-wide v3
.end method

.method public d(Landroidx/media3/exoplayer/u1;)Z
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v0, v0, Landroidx/media3/exoplayer/u1;->e:J

    iget-wide v2, p1, Landroidx/media3/exoplayer/u1;->e:J

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/w1;->d(JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v1, v0, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v3, p1, Landroidx/media3/exoplayer/u1;->b:J

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-object v0, v0, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object p1, p1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public e(JFJ)V
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->t()Z

    move-result v0

    invoke-static {v0}, Ly0/a;->g(Z)V

    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide p1

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    new-instance v1, Landroidx/media3/exoplayer/q1$b;

    invoke-direct {v1}, Landroidx/media3/exoplayer/q1$b;-><init>()V

    invoke-virtual {v1, p1, p2}, Landroidx/media3/exoplayer/q1$b;->f(J)Landroidx/media3/exoplayer/q1$b;

    move-result-object p1

    invoke-virtual {p1, p3}, Landroidx/media3/exoplayer/q1$b;->g(F)Landroidx/media3/exoplayer/q1$b;

    move-result-object p1

    invoke-virtual {p1, p4, p5}, Landroidx/media3/exoplayer/q1$b;->e(J)Landroidx/media3/exoplayer/q1$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/q1$b;->d()Landroidx/media3/exoplayer/q1;

    move-result-object p1

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/q;->b(Landroidx/media3/exoplayer/q1;)Z

    return-void
.end method

.method public j()J
    .locals 5

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v0, v0, Landroidx/media3/exoplayer/u1;->b:J

    return-wide v0

    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->e:Z

    const-wide/high16 v1, -0x8000000000000000L

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getBufferedPositionUs()J

    move-result-wide v3

    goto :goto_0

    :cond_1
    move-wide v3, v1

    :goto_0
    cmp-long v0, v3, v1

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v3, v0, Landroidx/media3/exoplayer/u1;->e:J

    :cond_2
    return-wide v3
.end method

.method public k()Landroidx/media3/exoplayer/t1;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->l:Landroidx/media3/exoplayer/t1;

    return-object v0
.end method

.method public l()J
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getNextLoadPositionUs()J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public m()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/t1;->o:J

    return-wide v0
.end method

.method public n()J
    .locals 4

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v0, v0, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v2, p0, Landroidx/media3/exoplayer/t1;->o:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public o()Ln1/y;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->m:Ln1/y;

    return-object v0
.end method

.method public p()Lq1/e0;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->n:Lq1/e0;

    return-object v0
.end method

.method public q(FLv0/b0;)V
    .locals 6

    .prologue
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getTrackGroups()Ln1/y;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/t1;->m:Ln1/y;

    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/t1;->x(FLv0/b0;)Lq1/e0;

    move-result-object p1

    iget-object p2, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v0, p2, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v2, p2, Landroidx/media3/exoplayer/u1;->e:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, v2, v4

    if-eqz p2, :cond_0

    cmp-long p2, v0, v2

    if-ltz p2, :cond_0

    const-wide/16 v0, 0x1

    sub-long/2addr v2, v0

    const-wide/16 v0, 0x0

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p1, v0, v1, p2}, Landroidx/media3/exoplayer/t1;->a(Lq1/e0;JZ)J

    move-result-wide p1

    iget-wide v0, p0, Landroidx/media3/exoplayer/t1;->o:J

    iget-object v2, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v3, v2, Landroidx/media3/exoplayer/u1;->b:J

    sub-long/2addr v3, p1

    add-long/2addr v0, v3

    iput-wide v0, p0, Landroidx/media3/exoplayer/t1;->o:J

    invoke-virtual {v2, p1, p2}, Landroidx/media3/exoplayer/u1;->b(J)Landroidx/media3/exoplayer/u1;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    return-void
.end method

.method public r()Z
    .locals 5

    .prologue
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->maybeThrowPrepareError()V

    goto :goto_1

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    array-length v2, v0

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v4, v0, v3

    if-eqz v4, :cond_1

    invoke-interface {v4}, Ln1/t;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return v1

    :catch_0
    const/4 v0, 0x1

    return v0
.end method

.method public s()Z
    .locals 4

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->getBufferedPositionUs()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public u(J)V
    .locals 1

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->t()Z

    move-result v0

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide p1

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q;->reevaluateBuffer(J)V

    :cond_0
    return-void
.end method

.method public v()V
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->g()V

    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->k:Landroidx/media3/exoplayer/l2;

    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/t1;->w(Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public x(FLv0/b0;)Lq1/e0;
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->j:Lq1/d0;

    iget-object v1, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/t1;->o()Ln1/y;

    move-result-object v2

    iget-object v3, p0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v3, v3, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0, v1, v2, v3, p2}, Lq1/d0;->j([Landroidx/media3/exoplayer/s2;Ln1/y;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;)Lq1/e0;

    move-result-object p2

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget v2, p2, Lq1/e0;->a:I

    if-ge v1, v2, :cond_4

    invoke-virtual {p2, v1}, Lq1/e0;->c(I)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    iget-object v2, p2, Lq1/e0;->c:[Lq1/y;

    aget-object v2, v2, v1

    if-nez v2, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/t1;->i:[Landroidx/media3/exoplayer/s2;

    aget-object v2, v2, v1

    invoke-interface {v2}, Landroidx/media3/exoplayer/s2;->c()I

    move-result v2

    const/4 v4, -0x2

    if-ne v2, v4, :cond_0

    goto :goto_1

    :cond_0
    move v3, v0

    :cond_1
    :goto_1
    invoke-static {v3}, Ly0/a;->g(Z)V

    goto :goto_3

    :cond_2
    iget-object v2, p2, Lq1/e0;->c:[Lq1/y;

    aget-object v2, v2, v1

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    move v3, v0

    :goto_2
    invoke-static {v3}, Ly0/a;->g(Z)V

    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    iget-object v1, p2, Lq1/e0;->c:[Lq1/y;

    array-length v2, v1

    :goto_4
    if-ge v0, v2, :cond_6

    aget-object v3, v1, v0

    if-eqz v3, :cond_5

    invoke-interface {v3, p1}, Lq1/y;->h(F)V

    :cond_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_6
    return-object p2
.end method

.method public y(Landroidx/media3/exoplayer/t1;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/t1;->l:Landroidx/media3/exoplayer/t1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->g()V

    iput-object p1, p0, Landroidx/media3/exoplayer/t1;->l:Landroidx/media3/exoplayer/t1;

    invoke-direct {p0}, Landroidx/media3/exoplayer/t1;->i()V

    return-void
.end method

.method public z(J)V
    .locals 0

    iput-wide p1, p0, Landroidx/media3/exoplayer/t1;->o:J

    return-void
.end method
