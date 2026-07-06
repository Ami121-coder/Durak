.class public abstract Lv1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv1/e$f;,
        Lv1/e$a;,
        Lv1/e$d;,
        Lv1/e$c;,
        Lv1/e$e;,
        Lv1/e$b;
    }
.end annotation


# instance fields
.field protected final a:Lv1/e$a;

.field protected final b:Lv1/e$f;

.field protected c:Lv1/e$c;

.field private final d:I


# direct methods
.method protected constructor <init>(Lv1/e$d;Lv1/e$f;JJJJJJI)V
    .locals 16

    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p2

    iput-object v1, v0, Lv1/e;->b:Lv1/e$f;

    move/from16 v1, p15

    iput v1, v0, Lv1/e;->d:I

    new-instance v15, Lv1/e$a;

    move-object v1, v15

    move-object/from16 v2, p1

    move-wide/from16 v3, p3

    move-wide/from16 v5, p5

    move-wide/from16 v7, p7

    move-wide/from16 v9, p9

    move-wide/from16 v11, p11

    move-wide/from16 v13, p13

    invoke-direct/range {v1 .. v14}, Lv1/e$a;-><init>(Lv1/e$d;JJJJJJ)V

    iput-object v15, v0, Lv1/e;->a:Lv1/e$a;

    return-void
.end method


# virtual methods
.method protected a(J)Lv1/e$c;
    .locals 17

    move-object/from16 v0, p0

    new-instance v16, Lv1/e$c;

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    move-wide/from16 v2, p1

    invoke-virtual {v1, v2, v3}, Lv1/e$a;->l(J)J

    move-result-wide v4

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    invoke-static {v1}, Lv1/e$a;->b(Lv1/e$a;)J

    move-result-wide v6

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    invoke-static {v1}, Lv1/e$a;->c(Lv1/e$a;)J

    move-result-wide v8

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    invoke-static {v1}, Lv1/e$a;->e(Lv1/e$a;)J

    move-result-wide v10

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    invoke-static {v1}, Lv1/e$a;->f(Lv1/e$a;)J

    move-result-wide v12

    iget-object v1, v0, Lv1/e;->a:Lv1/e$a;

    invoke-static {v1}, Lv1/e$a;->i(Lv1/e$a;)J

    move-result-wide v14

    move-object/from16 v1, v16

    invoke-direct/range {v1 .. v15}, Lv1/e$c;-><init>(JJJJJJJ)V

    return-object v16
.end method

.method public final b()Lv1/m0;
    .locals 1

    iget-object v0, p0, Lv1/e;->a:Lv1/e$a;

    return-object v0
.end method

.method public c(Lv1/s;Lv1/l0;)I
    .locals 9

    .prologue
    :goto_0
    iget-object v0, p0, Lv1/e;->c:Lv1/e$c;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv1/e$c;

    invoke-static {v0}, Lv1/e$c;->b(Lv1/e$c;)J

    move-result-wide v1

    invoke-static {v0}, Lv1/e$c;->c(Lv1/e$c;)J

    move-result-wide v3

    invoke-static {v0}, Lv1/e$c;->d(Lv1/e$c;)J

    move-result-wide v5

    sub-long/2addr v3, v1

    iget v7, p0, Lv1/e;->d:I

    int-to-long v7, v7

    cmp-long v3, v3, v7

    const/4 v4, 0x0

    if-gtz v3, :cond_0

    invoke-virtual {p0, v4, v1, v2}, Lv1/e;->e(ZJ)V

    invoke-virtual {p0, p1, v1, v2, p2}, Lv1/e;->g(Lv1/s;JLv1/l0;)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0, p1, v5, v6}, Lv1/e;->i(Lv1/s;J)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0, p1, v5, v6, p2}, Lv1/e;->g(Lv1/s;JLv1/l0;)I

    move-result p1

    return p1

    :cond_1
    invoke-interface {p1}, Lv1/s;->c()V

    iget-object v1, p0, Lv1/e;->b:Lv1/e$f;

    invoke-static {v0}, Lv1/e$c;->e(Lv1/e$c;)J

    move-result-wide v2

    invoke-interface {v1, p1, v2, v3}, Lv1/e$f;->a(Lv1/s;J)Lv1/e$e;

    move-result-object v1

    invoke-static {v1}, Lv1/e$e;->a(Lv1/e$e;)I

    move-result v2

    const/4 v3, -0x3

    if-eq v2, v3, :cond_5

    const/4 v3, -0x2

    if-eq v2, v3, :cond_4

    const/4 v3, -0x1

    if-eq v2, v3, :cond_3

    if-nez v2, :cond_2

    invoke-static {v1}, Lv1/e$e;->c(Lv1/e$e;)J

    move-result-wide v2

    invoke-virtual {p0, p1, v2, v3}, Lv1/e;->i(Lv1/s;J)Z

    const/4 v0, 0x1

    invoke-static {v1}, Lv1/e$e;->c(Lv1/e$e;)J

    move-result-wide v2

    invoke-virtual {p0, v0, v2, v3}, Lv1/e;->e(ZJ)V

    invoke-static {v1}, Lv1/e$e;->c(Lv1/e$e;)J

    move-result-wide v0

    invoke-virtual {p0, p1, v0, v1, p2}, Lv1/e;->g(Lv1/s;JLv1/l0;)I

    move-result p1

    return p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Invalid case"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    invoke-static {v1}, Lv1/e$e;->b(Lv1/e$e;)J

    move-result-wide v2

    invoke-static {v1}, Lv1/e$e;->c(Lv1/e$e;)J

    move-result-wide v4

    invoke-static {v0, v2, v3, v4, v5}, Lv1/e$c;->f(Lv1/e$c;JJ)V

    goto :goto_0

    :cond_4
    invoke-static {v1}, Lv1/e$e;->b(Lv1/e$e;)J

    move-result-wide v2

    invoke-static {v1}, Lv1/e$e;->c(Lv1/e$e;)J

    move-result-wide v4

    invoke-static {v0, v2, v3, v4, v5}, Lv1/e$c;->g(Lv1/e$c;JJ)V

    goto/16 :goto_0

    :cond_5
    invoke-virtual {p0, v4, v5, v6}, Lv1/e;->e(ZJ)V

    invoke-virtual {p0, p1, v5, v6, p2}, Lv1/e;->g(Lv1/s;JLv1/l0;)I

    move-result p1

    return p1
.end method

.method public final d()Z
    .locals 1

    .prologue
    iget-object v0, p0, Lv1/e;->c:Lv1/e$c;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method protected final e(ZJ)V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lv1/e;->c:Lv1/e$c;

    iget-object v0, p0, Lv1/e;->b:Lv1/e$f;

    invoke-interface {v0}, Lv1/e$f;->b()V

    invoke-virtual {p0, p1, p2, p3}, Lv1/e;->f(ZJ)V

    return-void
.end method

.method protected f(ZJ)V
    .locals 0

    return-void
.end method

.method protected final g(Lv1/s;JLv1/l0;)I
    .locals 2

    .prologue
    invoke-interface {p1}, Lv1/s;->getPosition()J

    move-result-wide v0

    cmp-long p1, p2, v0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iput-wide p2, p4, Lv1/l0;->a:J

    const/4 p1, 0x1

    return p1
.end method

.method public final h(J)V
    .locals 2

    .prologue
    iget-object v0, p0, Lv1/e;->c:Lv1/e$c;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lv1/e$c;->a(Lv1/e$c;)J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Lv1/e;->a(J)Lv1/e$c;

    move-result-object p1

    iput-object p1, p0, Lv1/e;->c:Lv1/e$c;

    return-void
.end method

.method protected final i(Lv1/s;J)Z
    .locals 2

    .prologue
    invoke-interface {p1}, Lv1/s;->getPosition()J

    move-result-wide v0

    sub-long/2addr p2, v0

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-ltz v0, :cond_0

    const-wide/32 v0, 0x40000

    cmp-long v0, p2, v0

    if-gtz v0, :cond_0

    long-to-int p2, p2

    invoke-interface {p1, p2}, Lv1/s;->h(I)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
