.class public final Lo1/k;
.super Lo1/e;
.source "SourceFile"


# instance fields
.field private final j:Lo1/f;

.field private k:Lo1/f$b;

.field private l:J

.field private volatile m:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/a;Lb1/h;Landroidx/media3/common/a;ILjava/lang/Object;Lo1/f;)V
    .locals 11

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, 0x2

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move v5, p4

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v10}, Lo1/e;-><init>(Landroidx/media3/datasource/a;Lb1/h;ILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object/from16 v1, p6

    iput-object v1, v0, Lo1/k;->j:Lo1/f;

    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lo1/k;->m:Z

    return-void
.end method

.method public e(Lo1/f$b;)V
    .locals 0

    iput-object p1, p0, Lo1/k;->k:Lo1/f$b;

    return-void
.end method

.method public load()V
    .locals 8

    .prologue
    iget-wide v0, p0, Lo1/k;->l:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v1, p0, Lo1/k;->j:Lo1/f;

    iget-object v2, p0, Lo1/k;->k:Lo1/f$b;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    invoke-interface/range {v1 .. v6}, Lo1/f;->f(Lo1/f$b;JJ)V

    :cond_0
    :try_start_0
    iget-object v0, p0, Lo1/e;->b:Lb1/h;

    iget-wide v1, p0, Lo1/k;->l:J

    invoke-virtual {v0, v1, v2}, Lb1/h;->e(J)Lb1/h;

    move-result-object v0

    new-instance v7, Lv1/j;

    iget-object v2, p0, Lo1/e;->i:Lb1/l;

    iget-wide v3, v0, Lb1/h;->g:J

    invoke-virtual {v2, v0}, Lb1/l;->open(Lb1/h;)J

    move-result-wide v5

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lv1/j;-><init>(Lv0/i;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_0
    :try_start_1
    iget-boolean v0, p0, Lo1/k;->m:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lo1/k;->j:Lo1/f;

    invoke-interface {v0, v7}, Lo1/f;->a(Lv1/s;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v0, :cond_1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :try_start_2
    invoke-interface {v7}, Lv1/s;->getPosition()J

    move-result-wide v0

    iget-object v2, p0, Lo1/e;->b:Lb1/h;

    iget-wide v2, v2, Lb1/h;->g:J

    sub-long/2addr v0, v2

    iput-wide v0, p0, Lo1/k;->l:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-static {v0}, Lb1/g;->a(Landroidx/media3/datasource/a;)V

    return-void

    :catchall_1
    move-exception v0

    goto :goto_2

    :goto_1
    :try_start_3
    invoke-interface {v7}, Lv1/s;->getPosition()J

    move-result-wide v1

    iget-object v3, p0, Lo1/e;->b:Lb1/h;

    iget-wide v3, v3, Lb1/h;->g:J

    sub-long/2addr v1, v3

    iput-wide v1, p0, Lo1/k;->l:J

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    iget-object v1, p0, Lo1/e;->i:Lb1/l;

    invoke-static {v1}, Lb1/g;->a(Landroidx/media3/datasource/a;)V

    throw v0
.end method
