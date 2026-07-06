.class final Landroidx/media3/exoplayer/source/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/q;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/g0$b;,
        Landroidx/media3/exoplayer/source/g0$c;
    }
.end annotation


# instance fields
.field private final b:Lb1/h;

.field private final c:Landroidx/media3/datasource/a$a;

.field private final d:Lb1/n;

.field private final e:Landroidx/media3/exoplayer/upstream/b;

.field private final f:Landroidx/media3/exoplayer/source/s$a;

.field private final g:Ln1/y;

.field private final h:Ljava/util/ArrayList;

.field private final i:J

.field final j:Landroidx/media3/exoplayer/upstream/Loader;

.field final k:Landroidx/media3/common/a;

.field final l:Z

.field m:Z

.field n:[B

.field o:I


# direct methods
.method public constructor <init>(Lb1/h;Landroidx/media3/datasource/a$a;Lb1/n;Landroidx/media3/common/a;JLandroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/s$a;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/g0;->b:Lb1/h;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/datasource/a$a;

    iput-object p3, p0, Landroidx/media3/exoplayer/source/g0;->d:Lb1/n;

    iput-object p4, p0, Landroidx/media3/exoplayer/source/g0;->k:Landroidx/media3/common/a;

    iput-wide p5, p0, Landroidx/media3/exoplayer/source/g0;->i:J

    iput-object p7, p0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    iput-object p8, p0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    iput-boolean p9, p0, Landroidx/media3/exoplayer/source/g0;->l:Z

    new-instance p1, Ln1/y;

    new-instance p2, Lv0/c0;

    const/4 p3, 0x1

    new-array p5, p3, [Landroidx/media3/common/a;

    const/4 p6, 0x0

    aput-object p4, p5, p6

    invoke-direct {p2, p5}, Lv0/c0;-><init>([Landroidx/media3/common/a;)V

    new-array p3, p3, [Lv0/c0;

    aput-object p2, p3, p6

    invoke-direct {p1, p3}, Ln1/y;-><init>([Lv0/c0;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/g0;->g:Ln1/y;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/g0;->h:Ljava/util/ArrayList;

    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    const-string p2, "SingleSampleMediaPeriod"

    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/source/g0;)Landroidx/media3/exoplayer/source/s$a;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    return-object p0
.end method


# virtual methods
.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 22

    .prologue
    move-object/from16 v0, p0

    iget-boolean v1, v0, Landroidx/media3/exoplayer/source/g0;->m:Z

    if-nez v1, :cond_2

    iget-object v1, v0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/datasource/a$a;

    invoke-interface {v1}, Landroidx/media3/datasource/a$a;->createDataSource()Landroidx/media3/datasource/a;

    move-result-object v1

    iget-object v2, v0, Landroidx/media3/exoplayer/source/g0;->d:Lb1/n;

    if-eqz v2, :cond_1

    invoke-interface {v1, v2}, Landroidx/media3/datasource/a;->addTransferListener(Lb1/n;)V

    :cond_1
    new-instance v2, Landroidx/media3/exoplayer/source/g0$c;

    iget-object v3, v0, Landroidx/media3/exoplayer/source/g0;->b:Lb1/h;

    invoke-direct {v2, v3, v1}, Landroidx/media3/exoplayer/source/g0$c;-><init>(Lb1/h;Landroidx/media3/datasource/a;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    iget-object v3, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    const/4 v4, 0x1

    invoke-interface {v3, v4}, Landroidx/media3/exoplayer/upstream/b;->b(I)I

    move-result v3

    invoke-virtual {v1, v2, v0, v3}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    move-result-wide v9

    iget-object v11, v0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    new-instance v12, Ln1/i;

    iget-wide v6, v2, Landroidx/media3/exoplayer/source/g0$c;->a:J

    iget-object v8, v0, Landroidx/media3/exoplayer/source/g0;->b:Lb1/h;

    move-object v5, v12

    invoke-direct/range {v5 .. v10}, Ln1/i;-><init>(JLb1/h;J)V

    iget-object v15, v0, Landroidx/media3/exoplayer/source/g0;->k:Landroidx/media3/common/a;

    const-wide/16 v18, 0x0

    iget-wide v1, v0, Landroidx/media3/exoplayer/source/g0;->i:J

    const/4 v13, 0x1

    const/4 v14, -0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-wide/from16 v20, v1

    invoke-virtual/range {v11 .. v21}, Landroidx/media3/exoplayer/source/s$a;->z(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return v4

    :cond_2
    :goto_0
    const/4 v1, 0x0

    return v1
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 0

    return-wide p1
.end method

.method public d(Landroidx/media3/exoplayer/source/g0$c;JJZ)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/g0$c;->a(Landroidx/media3/exoplayer/source/g0$c;)Lb1/l;

    move-result-object v2

    new-instance v15, Ln1/i;

    iget-wide v4, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    iget-object v6, v1, Landroidx/media3/exoplayer/source/g0$c;->b:Lb1/h;

    invoke-virtual {v2}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v7

    invoke-virtual {v2}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v8

    invoke-virtual {v2}, Lb1/l;->k()J

    move-result-wide v13

    move-object v3, v15

    move-wide/from16 v9, p2

    move-wide/from16 v11, p4

    invoke-direct/range {v3 .. v14}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v2, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v3, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    invoke-interface {v2, v3, v4}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v3, v0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    const-wide/16 v10, 0x0

    iget-wide v12, v0, Landroidx/media3/exoplayer/source/g0;->i:J

    const/4 v5, 0x1

    const/4 v6, -0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v4, v15

    invoke-virtual/range {v3 .. v13}, Landroidx/media3/exoplayer/source/s$a;->q(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public discardBuffer(JZ)V
    .locals 0

    return-void
.end method

.method public e(Landroidx/media3/exoplayer/source/g0$c;JJ)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/g0$c;->a(Landroidx/media3/exoplayer/source/g0$c;)Lb1/l;

    move-result-object v2

    invoke-virtual {v2}, Lb1/l;->k()J

    move-result-wide v2

    long-to-int v2, v2

    iput v2, v0, Landroidx/media3/exoplayer/source/g0;->o:I

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/g0$c;->c(Landroidx/media3/exoplayer/source/g0$c;)[B

    move-result-object v2

    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    iput-object v2, v0, Landroidx/media3/exoplayer/source/g0;->n:[B

    const/4 v2, 0x1

    iput-boolean v2, v0, Landroidx/media3/exoplayer/source/g0;->m:Z

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/g0$c;->a(Landroidx/media3/exoplayer/source/g0$c;)Lb1/l;

    move-result-object v2

    new-instance v15, Ln1/i;

    iget-wide v4, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    iget-object v6, v1, Landroidx/media3/exoplayer/source/g0$c;->b:Lb1/h;

    invoke-virtual {v2}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v7

    invoke-virtual {v2}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v8

    iget v2, v0, Landroidx/media3/exoplayer/source/g0;->o:I

    int-to-long v13, v2

    move-object v3, v15

    move-wide/from16 v9, p2

    move-wide/from16 v11, p4

    invoke-direct/range {v3 .. v14}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v2, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v3, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    invoke-interface {v2, v3, v4}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v3, v0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    iget-object v7, v0, Landroidx/media3/exoplayer/source/g0;->k:Landroidx/media3/common/a;

    const-wide/16 v10, 0x0

    iget-wide v12, v0, Landroidx/media3/exoplayer/source/g0;->i:J

    const/4 v5, 0x1

    const/4 v6, -0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v4, v15

    invoke-virtual/range {v3 .. v13}, Landroidx/media3/exoplayer/source/s$a;->t(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public bridge synthetic f(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/g0$c;

    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/source/g0;->h(Landroidx/media3/exoplayer/source/g0$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object p1

    return-object p1
.end method

.method public g([Lq1/y;[Z[Ln1/t;[ZJ)J
    .locals 4

    .prologue
    const/4 v0, 0x0

    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_3

    aget-object v1, p3, v0

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    aget-object v3, p1, v0

    if-eqz v3, :cond_0

    aget-boolean v3, p2, v0

    if-nez v3, :cond_1

    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/g0;->h:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    aput-object v2, p3, v0

    :cond_1
    aget-object v1, p3, v0

    if-nez v1, :cond_2

    aget-object v1, p1, v0

    if-eqz v1, :cond_2

    new-instance v1, Landroidx/media3/exoplayer/source/g0$b;

    invoke-direct {v1, p0, v2}, Landroidx/media3/exoplayer/source/g0$b;-><init>(Landroidx/media3/exoplayer/source/g0;Landroidx/media3/exoplayer/source/g0$a;)V

    iget-object v2, p0, Landroidx/media3/exoplayer/source/g0;->h:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    aput-object v1, p3, v0

    const/4 v1, 0x1

    aput-boolean v1, p4, v0

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return-wide p5
.end method

.method public getBufferedPositionUs()J
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/g0;->m:Z

    if-eqz v0, :cond_0

    const-wide/high16 v0, -0x8000000000000000L

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    return-wide v0
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/g0;->m:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    :goto_1
    return-wide v0
.end method

.method public getTrackGroups()Ln1/y;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/g0;->g:Ln1/y;

    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/source/g0$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 36

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v13, p6

    move/from16 v2, p7

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/g0$c;->a(Landroidx/media3/exoplayer/source/g0$c;)Lb1/l;

    move-result-object v3

    new-instance v4, Ln1/i;

    iget-wide v5, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    iget-object v7, v1, Landroidx/media3/exoplayer/source/g0$c;->b:Lb1/h;

    invoke-virtual {v3}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v18

    invoke-virtual {v3}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v19

    invoke-virtual {v3}, Lb1/l;->k()J

    move-result-wide v24

    move-object v14, v4

    move-wide v15, v5

    move-object/from16 v17, v7

    move-wide/from16 v20, p2

    move-wide/from16 v22, p4

    invoke-direct/range {v14 .. v25}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    new-instance v3, Ln1/j;

    iget-object v5, v0, Landroidx/media3/exoplayer/source/g0;->k:Landroidx/media3/common/a;

    iget-wide v6, v0, Landroidx/media3/exoplayer/source/g0;->i:J

    invoke-static {v6, v7}, Ly0/n0;->j1(J)J

    move-result-wide v34

    const/16 v27, 0x1

    const/16 v28, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    move-object/from16 v26, v3

    move-object/from16 v29, v5

    invoke-direct/range {v26 .. v35}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    iget-object v5, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    new-instance v6, Landroidx/media3/exoplayer/upstream/b$c;

    invoke-direct {v6, v4, v3, v13, v2}, Landroidx/media3/exoplayer/upstream/b$c;-><init>(Ln1/i;Ln1/j;Ljava/io/IOException;I)V

    invoke-interface {v5, v6}, Landroidx/media3/exoplayer/upstream/b;->a(Landroidx/media3/exoplayer/upstream/b$c;)J

    move-result-wide v5

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v5, v7

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eqz v3, :cond_1

    iget-object v9, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    invoke-interface {v9, v8}, Landroidx/media3/exoplayer/upstream/b;->b(I)I

    move-result v9

    if-lt v2, v9, :cond_0

    goto :goto_0

    :cond_0
    move v2, v7

    goto :goto_1

    :cond_1
    :goto_0
    move v2, v8

    :goto_1
    iget-boolean v9, v0, Landroidx/media3/exoplayer/source/g0;->l:Z

    if-eqz v9, :cond_2

    if-eqz v2, :cond_2

    const-string v2, "SingleSampleMediaPeriod"

    const-string v3, "Loading failed, treating as end-of-stream."

    invoke-static {v2, v3, v13}, Ly0/n;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v8, v0, Landroidx/media3/exoplayer/source/g0;->m:Z

    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->f:Landroidx/media3/exoplayer/upstream/Loader$c;

    :goto_2
    move-object v15, v2

    goto :goto_3

    :cond_2
    if-eqz v3, :cond_3

    invoke-static {v7, v5, v6}, Landroidx/media3/exoplayer/upstream/Loader;->h(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object v2

    goto :goto_2

    :cond_3
    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->g:Landroidx/media3/exoplayer/upstream/Loader$c;

    goto :goto_2

    :goto_3
    invoke-virtual {v15}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    move-result v16

    xor-int/lit8 v14, v16, 0x1

    iget-object v2, v0, Landroidx/media3/exoplayer/source/g0;->f:Landroidx/media3/exoplayer/source/s$a;

    iget-object v6, v0, Landroidx/media3/exoplayer/source/g0;->k:Landroidx/media3/common/a;

    const-wide/16 v9, 0x0

    iget-wide v11, v0, Landroidx/media3/exoplayer/source/g0;->i:J

    const/4 v5, 0x1

    const/4 v7, -0x1

    const/4 v8, 0x0

    const/16 v17, 0x0

    move-object v3, v4

    move v4, v5

    move v5, v7

    move v7, v8

    move-object/from16 v8, v17

    move-object/from16 v13, p6

    invoke-virtual/range {v2 .. v14}, Landroidx/media3/exoplayer/source/s$a;->v(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    if-nez v16, :cond_4

    iget-object v2, v0, Landroidx/media3/exoplayer/source/g0;->e:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v3, v1, Landroidx/media3/exoplayer/source/g0$c;->a:J

    invoke-interface {v2, v3, v4}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    :cond_4
    return-object v15
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->l()V

    return-void
.end method

.method public isLoading()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/g0;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    return v0
.end method

.method public j(Landroidx/media3/exoplayer/source/q$a;J)V
    .locals 0

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/q$a;->d(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public bridge synthetic k(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/g0$c;

    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/source/g0;->e(Landroidx/media3/exoplayer/source/g0$c;JJ)V

    return-void
.end method

.method public bridge synthetic l(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/g0$c;

    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/g0;->d(Landroidx/media3/exoplayer/source/g0$c;JJZ)V

    return-void
.end method

.method public maybeThrowPrepareError()V
    .locals 0

    return-void
.end method

.method public readDiscontinuity()J
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public reevaluateBuffer(J)V
    .locals 0

    return-void
.end method

.method public seekToUs(J)J
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/g0;->h:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/source/g0;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/g0$b;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/g0$b;->c()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-wide p1
.end method
