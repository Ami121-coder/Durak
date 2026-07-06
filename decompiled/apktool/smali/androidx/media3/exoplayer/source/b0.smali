.class public final Landroidx/media3/exoplayer/source/b0;
.super Landroidx/media3/exoplayer/source/a;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/a0$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/b0$b;
    }
.end annotation


# instance fields
.field private final h:Landroidx/media3/datasource/a$a;

.field private final i:Landroidx/media3/exoplayer/source/v$a;

.field private final j:Landroidx/media3/exoplayer/drm/i;

.field private final k:Landroidx/media3/exoplayer/upstream/b;

.field private final l:I

.field private m:Z

.field private n:J

.field private o:Z

.field private p:Z

.field private q:Lb1/n;

.field private r:Lv0/r;


# direct methods
.method private constructor <init>(Lv0/r;Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/upstream/b;I)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0;->r:Lv0/r;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/b0;->h:Landroidx/media3/datasource/a$a;

    iput-object p3, p0, Landroidx/media3/exoplayer/source/b0;->i:Landroidx/media3/exoplayer/source/v$a;

    iput-object p4, p0, Landroidx/media3/exoplayer/source/b0;->j:Landroidx/media3/exoplayer/drm/i;

    iput-object p5, p0, Landroidx/media3/exoplayer/source/b0;->k:Landroidx/media3/exoplayer/upstream/b;

    iput p6, p0, Landroidx/media3/exoplayer/source/b0;->l:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/b0;->m:Z

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/b0;->n:J

    return-void
.end method

.method synthetic constructor <init>(Lv0/r;Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/upstream/b;ILandroidx/media3/exoplayer/source/b0$a;)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Landroidx/media3/exoplayer/source/b0;-><init>(Lv0/r;Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/upstream/b;I)V

    return-void
.end method

.method private B()Lv0/r$h;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/b0;->e()Lv0/r;

    move-result-object v0

    iget-object v0, v0, Lv0/r;->b:Lv0/r$h;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/r$h;

    return-object v0
.end method

.method private C()V
    .locals 9

    .prologue
    new-instance v8, Ln1/v;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/b0;->n:J

    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/b0;->o:Z

    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/b0;->p:Z

    const/4 v6, 0x0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/b0;->e()Lv0/r;

    move-result-object v7

    const/4 v4, 0x0

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Ln1/v;-><init>(JZZZLjava/lang/Object;Lv0/r;)V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/b0;->m:Z

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/media3/exoplayer/source/b0$a;

    invoke-direct {v0, p0, v8}, Landroidx/media3/exoplayer/source/b0$a;-><init>(Landroidx/media3/exoplayer/source/b0;Lv0/b0;)V

    move-object v8, v0

    :cond_0
    invoke-virtual {p0, v8}, Landroidx/media3/exoplayer/source/a;->z(Lv0/b0;)V

    return-void
.end method


# virtual methods
.method protected A()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->j:Landroidx/media3/exoplayer/drm/i;

    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/i;->release()V

    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;
    .locals 16

    .prologue
    move-object/from16 v14, p0

    iget-object v0, v14, Landroidx/media3/exoplayer/source/b0;->h:Landroidx/media3/datasource/a$a;

    invoke-interface {v0}, Landroidx/media3/datasource/a$a;->createDataSource()Landroidx/media3/datasource/a;

    move-result-object v2

    iget-object v0, v14, Landroidx/media3/exoplayer/source/b0;->q:Lb1/n;

    if-eqz v0, :cond_0

    invoke-interface {v2, v0}, Landroidx/media3/datasource/a;->addTransferListener(Lb1/n;)V

    :cond_0
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/source/b0;->B()Lv0/r$h;

    move-result-object v0

    new-instance v15, Landroidx/media3/exoplayer/source/a0;

    iget-object v1, v0, Lv0/r$h;->a:Landroid/net/Uri;

    iget-object v3, v14, Landroidx/media3/exoplayer/source/b0;->i:Landroidx/media3/exoplayer/source/v$a;

    invoke-virtual/range {p0 .. p0}, Landroidx/media3/exoplayer/source/a;->w()Le1/s3;

    move-result-object v4

    invoke-interface {v3, v4}, Landroidx/media3/exoplayer/source/v$a;->a(Le1/s3;)Landroidx/media3/exoplayer/source/v;

    move-result-object v3

    iget-object v4, v14, Landroidx/media3/exoplayer/source/b0;->j:Landroidx/media3/exoplayer/drm/i;

    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->r(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/drm/h$a;

    move-result-object v5

    iget-object v6, v14, Landroidx/media3/exoplayer/source/b0;->k:Landroidx/media3/exoplayer/upstream/b;

    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->t(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;

    move-result-object v7

    iget-object v10, v0, Lv0/r$h;->e:Ljava/lang/String;

    iget v11, v14, Landroidx/media3/exoplayer/source/b0;->l:I

    iget-wide v8, v0, Lv0/r$h;->i:J

    invoke-static {v8, v9}, Ly0/n0;->G0(J)J

    move-result-wide v12

    move-object v0, v15

    move-object/from16 v8, p0

    move-object/from16 v9, p2

    invoke-direct/range {v0 .. v13}, Landroidx/media3/exoplayer/source/a0;-><init>(Landroid/net/Uri;Landroidx/media3/datasource/a;Landroidx/media3/exoplayer/source/v;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/a0$c;Lr1/b;Ljava/lang/String;IJ)V

    return-object v15
.end method

.method public declared-synchronized e()Lv0/r;
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->r:Lv0/r;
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

    check-cast p1, Landroidx/media3/exoplayer/source/a0;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/a0;->X()V

    return-void
.end method

.method public l(JZZ)V
    .locals 2

    .prologue
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, p1, v0

    if-nez v0, :cond_0

    iget-wide p1, p0, Landroidx/media3/exoplayer/source/b0;->n:J

    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/b0;->m:Z

    if-nez v0, :cond_1

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/b0;->n:J

    cmp-long v0, v0, p1

    if-nez v0, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/b0;->o:Z

    if-ne v0, p3, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/b0;->p:Z

    if-ne v0, p4, :cond_1

    return-void

    :cond_1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/b0;->n:J

    iput-boolean p3, p0, Landroidx/media3/exoplayer/source/b0;->o:Z

    iput-boolean p4, p0, Landroidx/media3/exoplayer/source/b0;->p:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/b0;->m:Z

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/b0;->C()V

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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0;->r:Lv0/r;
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
    .locals 2

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0;->q:Lb1/n;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/b0;->j:Landroidx/media3/exoplayer/drm/i;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Looper;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->w()Le1/s3;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/i;->a(Landroid/os/Looper;Le1/s3;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/source/b0;->j:Landroidx/media3/exoplayer/drm/i;

    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/i;->prepare()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/b0;->C()V

    return-void
.end method
