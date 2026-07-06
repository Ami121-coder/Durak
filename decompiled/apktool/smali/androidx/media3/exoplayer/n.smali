.class public abstract Landroidx/media3/exoplayer/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/q2;
.implements Landroidx/media3/exoplayer/s2;


# instance fields
.field private final b:Ljava/lang/Object;

.field private final c:I

.field private final d:Landroidx/media3/exoplayer/n1;

.field private e:Landroidx/media3/exoplayer/t2;

.field private f:I

.field private g:Le1/s3;

.field private h:Ly0/d;

.field private i:I

.field private j:Ln1/t;

.field private k:[Landroidx/media3/common/a;

.field private l:J

.field private m:J

.field private n:J

.field private o:Z

.field private p:Z

.field private q:Lv0/b0;

.field private r:Landroidx/media3/exoplayer/s2$a;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->b:Ljava/lang/Object;

    iput p1, p0, Landroidx/media3/exoplayer/n;->c:I

    new-instance p1, Landroidx/media3/exoplayer/n1;

    invoke-direct {p1}, Landroidx/media3/exoplayer/n1;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/exoplayer/n1;

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, Landroidx/media3/exoplayer/n;->n:J

    sget-object p1, Lv0/b0;->a:Lv0/b0;

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->q:Lv0/b0;

    return-void
.end method

.method private Y(JZ)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->o:Z

    iput-wide p1, p0, Landroidx/media3/exoplayer/n;->m:J

    iput-wide p1, p0, Landroidx/media3/exoplayer/n;->n:J

    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/n;->P(JZ)V

    return-void
.end method


# virtual methods
.method public final A(J)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/n;->Y(JZ)V

    return-void
.end method

.method public B()Landroidx/media3/exoplayer/s1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected final C(Ljava/lang/Throwable;Landroidx/media3/common/a;I)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/n;->D(Ljava/lang/Throwable;Landroidx/media3/common/a;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    return-object p1
.end method

.method protected final D(Ljava/lang/Throwable;Landroidx/media3/common/a;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 9

    .prologue
    if-eqz p2, :cond_0

    iget-boolean v0, p0, Landroidx/media3/exoplayer/n;->p:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->p:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-interface {p0, p2}, Landroidx/media3/exoplayer/s2;->a(Landroidx/media3/common/a;)I

    move-result v1

    invoke-static {v1}, Landroidx/media3/exoplayer/r2;->h(I)I

    move-result v1
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->p:Z

    :goto_0
    move v6, v1

    goto :goto_1

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->p:Z

    throw p1

    :catch_0
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->p:Z

    :cond_0
    const/4 v1, 0x4

    goto :goto_0

    :goto_1
    invoke-interface {p0}, Landroidx/media3/exoplayer/q2;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->H()I

    move-result v4

    move-object v2, p1

    move-object v5, p2

    move v7, p3

    move v8, p4

    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/ExoPlaybackException;->c(Ljava/lang/Throwable;Ljava/lang/String;ILandroidx/media3/common/a;IZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    return-object p1
.end method

.method protected final E()Ly0/d;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->h:Ly0/d;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly0/d;

    return-object v0
.end method

.method protected final F()Landroidx/media3/exoplayer/t2;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->e:Landroidx/media3/exoplayer/t2;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/t2;

    return-object v0
.end method

.method protected final G()Landroidx/media3/exoplayer/n1;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/exoplayer/n1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/n1;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/exoplayer/n1;

    return-object v0
.end method

.method protected final H()I
    .locals 1

    iget v0, p0, Landroidx/media3/exoplayer/n;->f:I

    return v0
.end method

.method protected final I()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/n;->m:J

    return-wide v0
.end method

.method protected final J()Le1/s3;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->g:Le1/s3;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le1/s3;

    return-object v0
.end method

.method protected final K()[Landroidx/media3/common/a;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->k:[Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/media3/common/a;

    return-object v0
.end method

.method protected final L()Z
    .locals 1

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Landroidx/media3/exoplayer/n;->o:Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ln1/t;

    invoke-interface {v0}, Ln1/t;->isReady()Z

    move-result v0

    :goto_0
    return v0
.end method

.method protected abstract M()V
.end method

.method protected N(ZZ)V
    .locals 0

    return-void
.end method

.method protected O()V
    .locals 0

    return-void
.end method

.method protected abstract P(JZ)V
.end method

.method protected Q()V
    .locals 0

    return-void
.end method

.method protected final R()V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->r:Landroidx/media3/exoplayer/s2$a;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    invoke-interface {v1, p0}, Landroidx/media3/exoplayer/s2$a;->a(Landroidx/media3/exoplayer/q2;)V

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method protected S()V
    .locals 0

    return-void
.end method

.method protected T()V
    .locals 0

    return-void
.end method

.method protected U()V
    .locals 0

    return-void
.end method

.method protected V([Landroidx/media3/common/a;JJLandroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    return-void
.end method

.method protected W(Lv0/b0;)V
    .locals 0

    return-void
.end method

.method protected final X(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ln1/t;

    invoke-interface {v0, p1, p2, p3}, Ln1/t;->e(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    move-result p3

    const/4 v0, -0x4

    if-ne p3, v0, :cond_2

    invoke-virtual {p2}, Ld1/a;->j()Z

    move-result p1

    if-eqz p1, :cond_1

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, Landroidx/media3/exoplayer/n;->n:J

    iget-boolean p1, p0, Landroidx/media3/exoplayer/n;->o:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x3

    :goto_0
    return v0

    :cond_1
    iget-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v2, p0, Landroidx/media3/exoplayer/n;->l:J

    add-long/2addr v0, v2

    iput-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide p1, p0, Landroidx/media3/exoplayer/n;->n:J

    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/n;->n:J

    goto :goto_1

    :cond_2
    const/4 p2, -0x5

    if-ne p3, p2, :cond_3

    iget-object p2, p1, Landroidx/media3/exoplayer/n1;->b:Landroidx/media3/common/a;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/media3/common/a;

    iget-wide v0, p2, Landroidx/media3/common/a;->s:J

    const-wide v2, 0x7fffffffffffffffL

    cmp-long v0, v0, v2

    if-eqz v0, :cond_3

    invoke-virtual {p2}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v0

    iget-wide v1, p2, Landroidx/media3/common/a;->s:J

    iget-wide v3, p0, Landroidx/media3/exoplayer/n;->l:J

    add-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/a$b;->s0(J)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p2

    iput-object p2, p1, Landroidx/media3/exoplayer/n1;->b:Landroidx/media3/common/a;

    :cond_3
    :goto_1
    return p3
.end method

.method protected Z(J)I
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ln1/t;

    iget-wide v1, p0, Landroidx/media3/exoplayer/n;->l:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Ln1/t;->d(J)I

    move-result p1

    return p1
.end method

.method public synthetic b()V
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/p2;->a(Landroidx/media3/exoplayer/q2;)V

    return-void
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Landroidx/media3/exoplayer/n;->c:I

    return v0
.end method

.method public final disable()V
    .locals 3

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    invoke-static {v2}, Ly0/a;->g(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/exoplayer/n1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/n1;->a()V

    iput v1, p0, Landroidx/media3/exoplayer/n;->i:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->k:[Landroidx/media3/common/a;

    iput-boolean v1, p0, Landroidx/media3/exoplayer/n;->o:Z

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->M()V

    return-void
.end method

.method public final f([Landroidx/media3/common/a;Ln1/t;JJLandroidx/media3/exoplayer/source/r$b;)V
    .locals 7

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n;->o:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ly0/a;->g(Z)V

    iput-object p2, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    iget-wide v0, p0, Landroidx/media3/exoplayer/n;->n:J

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long p2, v0, v2

    if-nez p2, :cond_0

    iput-wide p3, p0, Landroidx/media3/exoplayer/n;->n:J

    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/n;->k:[Landroidx/media3/common/a;

    iput-wide p5, p0, Landroidx/media3/exoplayer/n;->l:J

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p3

    move-wide v4, p5

    move-object v6, p7

    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/n;->V([Landroidx/media3/common/a;JJLandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method public final g()V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->b:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-object v1, p0, Landroidx/media3/exoplayer/n;->r:Landroidx/media3/exoplayer/s2$a;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final getState()I
    .locals 1

    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    return v0
.end method

.method public final h()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/n;->n:J

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final i(Landroidx/media3/exoplayer/t2;[Landroidx/media3/common/a;Ln1/t;JZZJJLandroidx/media3/exoplayer/source/r$b;)V
    .locals 10

    .prologue
    move-object v8, p0

    move/from16 v9, p6

    iget v0, v8, Landroidx/media3/exoplayer/n;->i:I

    const/4 v1, 0x1

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    move-object v0, p1

    iput-object v0, v8, Landroidx/media3/exoplayer/n;->e:Landroidx/media3/exoplayer/t2;

    iput v1, v8, Landroidx/media3/exoplayer/n;->i:I

    move/from16 v0, p7

    invoke-virtual {p0, v9, v0}, Landroidx/media3/exoplayer/n;->N(ZZ)V

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-wide/from16 v3, p8

    move-wide/from16 v5, p10

    move-object/from16 v7, p12

    invoke-virtual/range {v0 .. v7}, Landroidx/media3/exoplayer/n;->f([Landroidx/media3/common/a;Ln1/t;JJLandroidx/media3/exoplayer/source/r$b;)V

    move-wide/from16 v0, p8

    invoke-direct {p0, v0, v1, v9}, Landroidx/media3/exoplayer/n;->Y(JZ)V

    return-void
.end method

.method public final j()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n;->o:Z

    return-void
.end method

.method public final l()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ln1/t;

    invoke-interface {v0}, Ln1/t;->a()V

    return-void
.end method

.method public final n()Z
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/n;->o:Z

    return v0
.end method

.method public synthetic p(JJ)J
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/p2;->b(Landroidx/media3/exoplayer/q2;JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final q(Lv0/b0;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->q:Lv0/b0;

    invoke-static {v0, p1}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->q:Lv0/b0;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/n;->W(Lv0/b0;)V

    :cond_0
    return-void
.end method

.method public final r(ILe1/s3;Ly0/d;)V
    .locals 0

    iput p1, p0, Landroidx/media3/exoplayer/n;->f:I

    iput-object p2, p0, Landroidx/media3/exoplayer/n;->g:Le1/s3;

    iput-object p3, p0, Landroidx/media3/exoplayer/n;->h:Ly0/d;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->O()V

    return-void
.end method

.method public final release()V
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->Q()V

    return-void
.end method

.method public final reset()V
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/exoplayer/n1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/n1;->a()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->S()V

    return-void
.end method

.method public final s()Landroidx/media3/exoplayer/s2;
    .locals 0

    return-object p0
.end method

.method public final start()V
    .locals 2

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Ly0/a;->g(Z)V

    const/4 v0, 0x2

    iput v0, p0, Landroidx/media3/exoplayer/n;->i:I

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->T()V

    return-void
.end method

.method public final stop()V
    .locals 3

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/n;->i:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ne v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iput v2, p0, Landroidx/media3/exoplayer/n;->i:I

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->U()V

    return-void
.end method

.method public final t(Landroidx/media3/exoplayer/s2$a;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/n;->r:Landroidx/media3/exoplayer/s2$a;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public synthetic v(FF)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/p2;->c(Landroidx/media3/exoplayer/q2;FF)V

    return-void
.end method

.method public x()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final y()Ln1/t;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:Ln1/t;

    return-object v0
.end method

.method public final z()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/n;->n:J

    return-wide v0
.end method
