.class public Lo1/j;
.super Lo1/a;
.source "SourceFile"


# instance fields
.field private final o:I

.field private final p:J

.field private final q:Lo1/f;

.field private r:J

.field private volatile s:Z

.field private t:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/a;Lb1/h;Landroidx/media3/common/a;ILjava/lang/Object;JJJJJIJLo1/f;)V
    .locals 3

    move-object v0, p0

    invoke-direct/range {p0 .. p15}, Lo1/a;-><init>(Landroidx/media3/datasource/a;Lb1/h;Landroidx/media3/common/a;ILjava/lang/Object;JJJJJ)V

    move/from16 v1, p16

    iput v1, v0, Lo1/j;->o:I

    move-wide/from16 v1, p17

    iput-wide v1, v0, Lo1/j;->p:J

    move-object/from16 v1, p19

    iput-object v1, v0, Lo1/j;->q:Lo1/f;

    return-void
.end method

.method private k(Lo1/c;)V
    .locals 12

    .prologue
    iget-object v0, p0, Lo1/e;->d:Landroidx/media3/common/a;

    iget-object v0, v0, Landroidx/media3/common/a;->m:Ljava/lang/String;

    invoke-static {v0}, Lv0/u;->n(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lo1/e;->d:Landroidx/media3/common/a;

    iget v1, v0, Landroidx/media3/common/a;->I:I

    const/4 v2, 0x1

    if-gt v1, v2, :cond_1

    iget v3, v0, Landroidx/media3/common/a;->J:I

    if-le v3, v2, :cond_3

    :cond_1
    const/4 v3, -0x1

    if-eq v1, v3, :cond_3

    iget v0, v0, Landroidx/media3/common/a;->J:I

    if-ne v0, v3, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x4

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Lo1/c;->d(II)Lv1/s0;

    move-result-object p1

    iget-object v0, p0, Lo1/e;->d:Landroidx/media3/common/a;

    iget v3, v0, Landroidx/media3/common/a;->I:I

    iget v0, v0, Landroidx/media3/common/a;->J:I

    mul-int/2addr v0, v3

    iget-wide v3, p0, Lo1/e;->h:J

    iget-wide v5, p0, Lo1/e;->g:J

    sub-long/2addr v3, v5

    int-to-long v5, v0

    div-long v10, v3, v5

    :goto_0
    if-ge v2, v0, :cond_3

    int-to-long v3, v2

    mul-long v4, v3, v10

    new-instance v3, Ly0/b0;

    invoke-direct {v3}, Ly0/b0;-><init>()V

    invoke-interface {p1, v3, v1}, Lv1/s0;->e(Ly0/b0;I)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, p1

    invoke-interface/range {v3 .. v9}, Lv1/s0;->a(JIIILv1/s0$a;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lo1/j;->s:Z

    return-void
.end method

.method public e()J
    .locals 4

    iget-wide v0, p0, Lo1/l;->j:J

    iget v2, p0, Lo1/j;->o:I

    int-to-long v2, v2

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public f()Z
    .locals 1

    iget-boolean v0, p0, Lo1/j;->t:Z

    return v0
.end method

.method protected j(Lo1/c;)Lo1/f$b;
    .locals 0

    return-object p1
.end method

.method public final load()V
    .locals 10

    .prologue
    invoke-virtual {p0}, Lo1/a;->h()Lo1/c;

    move-result-object v0

    iget-wide v1, p0, Lo1/j;->r:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_2

    iget-wide v1, p0, Lo1/j;->p:J

    invoke-virtual {v0, v1, v2}, Lo1/c;->b(J)V

    iget-object v3, p0, Lo1/j;->q:Lo1/f;

    invoke-virtual {p0, v0}, Lo1/j;->j(Lo1/c;)Lo1/f$b;

    move-result-object v4

    iget-wide v1, p0, Lo1/a;->k:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v7, v1, v5

    if-nez v7, :cond_0

    move-wide v1, v5

    goto :goto_0

    :cond_0
    iget-wide v7, p0, Lo1/j;->p:J

    sub-long/2addr v1, v7

    :goto_0
    iget-wide v7, p0, Lo1/a;->l:J

    cmp-long v9, v7, v5

    if-nez v9, :cond_1

    move-wide v7, v5

    goto :goto_1

    :cond_1
    iget-wide v5, p0, Lo1/j;->p:J

    sub-long/2addr v7, v5

    :goto_1
    move-wide v5, v1

    invoke-interface/range {v3 .. v8}, Lo1/f;->f(Lo1/f$b;JJ)V

    :cond_2
    :try_start_0
    iget-object v1, p0, Lo1/e;->b:Lb1/h;

    iget-wide v2, p0, Lo1/j;->r:J

    invoke-virtual {v1, v2, v3}, Lb1/h;->e(J)Lb1/h;

    move-result-object v1

    new-instance v8, Lv1/j;

    iget-object v3, p0, Lo1/e;->i:Lb1/l;

    iget-wide v4, v1, Lb1/h;->g:J

    invoke-virtual {v3, v1}, Lb1/l;->open(Lb1/h;)J

    move-result-wide v6

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, Lv1/j;-><init>(Lv0/i;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_2
    :try_start_1
    iget-boolean v1, p0, Lo1/j;->s:Z

    if-nez v1, :cond_3

    iget-object v1, p0, Lo1/j;->q:Lo1/f;

    invoke-interface {v1, v8}, Lo1/f;->a(Lv1/s;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_3
    invoke-direct {p0, v0}, Lo1/j;->k(Lo1/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-interface {v8}, Lv1/s;->getPosition()J

    move-result-wide v0

    iget-object v2, p0, Lo1/e;->b:Lb1/h;

    iget-wide v2, v2, Lb1/h;->g:J

    sub-long/2addr v0, v2

    iput-wide v0, p0, Lo1/j;->r:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-static {v0}, Lb1/g;->a(Landroidx/media3/datasource/a;)V

    iget-boolean v0, p0, Lo1/j;->s:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, Lo1/j;->t:Z

    return-void

    :catchall_1
    move-exception v0

    goto :goto_4

    :goto_3
    :try_start_3
    invoke-interface {v8}, Lv1/s;->getPosition()J

    move-result-wide v1

    iget-object v3, p0, Lo1/e;->b:Lb1/h;

    iget-wide v3, v3, Lb1/h;->g:J

    sub-long/2addr v1, v3

    iput-wide v1, p0, Lo1/j;->r:J

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    iget-object v1, p0, Lo1/e;->i:Lb1/l;

    invoke-static {v1}, Lb1/g;->a(Landroidx/media3/datasource/a;)V

    throw v0
.end method
