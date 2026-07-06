.class public Landroidx/media3/exoplayer/source/s$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/s$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Landroidx/media3/exoplayer/source/r$b;

.field private final c:Ljava/util/concurrent/CopyOnWriteArrayList;


# direct methods
.method public constructor <init>()V
    .locals 3

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/source/s$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private constructor <init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    iput p2, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iput-object p3, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/s$a;->k(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Landroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/s$a;->o(Landroidx/media3/exoplayer/source/s;Landroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/s$a;->n(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/s$a;->l(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/s$a;->j(Landroidx/media3/exoplayer/source/s;Ln1/j;)V

    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/source/s$a;->m(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method private synthetic j(Landroidx/media3/exoplayer/source/s;Ln1/j;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2}, Landroidx/media3/exoplayer/source/s;->L(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    return-void
.end method

.method private synthetic k(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2, p3}, Landroidx/media3/exoplayer/source/s;->B(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic l(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2, p3}, Landroidx/media3/exoplayer/source/s;->y(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic m(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 7

    iget v1, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iget-object v2, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    move-object v0, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p5

    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/s;->A(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method private synthetic n(Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V
    .locals 2

    iget v0, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p1, v0, v1, p2, p3}, Landroidx/media3/exoplayer/source/s;->M(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic o(Landroidx/media3/exoplayer/source/s;Landroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 1

    iget v0, p0, Landroidx/media3/exoplayer/source/s$a;->a:I

    invoke-interface {p1, v0, p2, p3}, Landroidx/media3/exoplayer/source/s;->R(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    return-void
.end method


# virtual methods
.method public A(Ln1/i;Ln1/j;)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v3, Ln1/n;

    invoke-direct {v3, p0, v2, p1, p2}, Ln1/n;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public B(Landroidx/media3/exoplayer/source/s;)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    if-ne v2, p1, :cond_0

    iget-object v2, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public C(IJJ)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static {p2, p3}, Ly0/n0;->j1(J)J

    move-result-wide v6

    invoke-static/range {p4 .. p5}, Ly0/n0;->j1(J)J

    move-result-wide v8

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    move-object v0, v10

    move v2, p1

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    invoke-virtual {p0, v10}, Landroidx/media3/exoplayer/source/s$a;->D(Ln1/j;)V

    return-void
.end method

.method public D(Ln1/j;)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v3, v2, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v4, Ln1/r;

    invoke-direct {v4, p0, v3, v0, p1}, Ln1/r;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Landroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    invoke-static {v2, v4}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public E(ILandroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/source/s$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1, p1, p2}, Landroidx/media3/exoplayer/source/s$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/r$b;)V

    return-object v0
.end method

.method public g(Landroid/os/Handler;Landroidx/media3/exoplayer/source/s;)V
    .locals 2

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Landroidx/media3/exoplayer/source/s$a$a;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/source/s$a$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/source/s;)V

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public h(ILandroidx/media3/common/a;ILjava/lang/Object;J)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static/range {p5 .. p6}, Ly0/n0;->j1(J)J

    move-result-wide v6

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v1, 0x1

    move-object v0, v10

    move v2, p1

    move-object v3, p2

    move v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    invoke-virtual {p0, v10}, Landroidx/media3/exoplayer/source/s$a;->i(Ln1/j;)V

    return-void
.end method

.method public i(Ln1/j;)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v3, Ln1/m;

    invoke-direct {v3, p0, v2, p1}, Ln1/m;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/j;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public p(Ln1/i;I)V
    .locals 11

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-virtual/range {v0 .. v10}, Landroidx/media3/exoplayer/source/s$a;->q(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public q(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static/range {p7 .. p8}, Ly0/n0;->j1(J)J

    move-result-wide v6

    invoke-static/range {p9 .. p10}, Ly0/n0;->j1(J)J

    move-result-wide v8

    move-object v0, v10

    move v1, p2

    move v2, p3

    move-object v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    move-object v1, p1

    invoke-virtual {p0, p1, v10}, Landroidx/media3/exoplayer/source/s$a;->r(Ln1/i;Ln1/j;)V

    return-void
.end method

.method public r(Ln1/i;Ln1/j;)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v3, Ln1/q;

    invoke-direct {v3, p0, v2, p1, p2}, Ln1/q;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public s(Ln1/i;I)V
    .locals 11

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-virtual/range {v0 .. v10}, Landroidx/media3/exoplayer/source/s$a;->t(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public t(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static/range {p7 .. p8}, Ly0/n0;->j1(J)J

    move-result-wide v6

    invoke-static/range {p9 .. p10}, Ly0/n0;->j1(J)J

    move-result-wide v8

    move-object v0, v10

    move v1, p2

    move v2, p3

    move-object v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    move-object v1, p1

    invoke-virtual {p0, p1, v10}, Landroidx/media3/exoplayer/source/s$a;->u(Ln1/i;Ln1/j;)V

    return-void
.end method

.method public u(Ln1/i;Ln1/j;)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v3, Ln1/o;

    invoke-direct {v3, p0, v2, p1, p2}, Ln1/o;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;)V

    invoke-static {v1, v3}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public v(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJLjava/io/IOException;Z)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static/range {p7 .. p8}, Ly0/n0;->j1(J)J

    move-result-wide v6

    invoke-static/range {p9 .. p10}, Ly0/n0;->j1(J)J

    move-result-wide v8

    move-object v0, v10

    move v1, p2

    move v2, p3

    move-object v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p11

    move/from16 v3, p12

    invoke-virtual {p0, p1, v10, v2, v3}, Landroidx/media3/exoplayer/source/s$a;->x(Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method public w(Ln1/i;ILjava/io/IOException;Z)V
    .locals 13

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object/from16 v11, p3

    move/from16 v12, p4

    invoke-virtual/range {v0 .. v12}, Landroidx/media3/exoplayer/source/s$a;->v(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    return-void
.end method

.method public x(Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 10

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/s$a$a;

    iget-object v4, v1, Landroidx/media3/exoplayer/source/s$a$a;->b:Landroidx/media3/exoplayer/source/s;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/s$a$a;->a:Landroid/os/Handler;

    new-instance v9, Ln1/p;

    move-object v2, v9

    move-object v3, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    move v8, p4

    invoke-direct/range {v2 .. v8}, Ln1/p;-><init>(Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/s;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    invoke-static {v1, v9}, Ly0/n0;->O0(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public y(Ln1/i;I)V
    .locals 11

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-virtual/range {v0 .. v10}, Landroidx/media3/exoplayer/source/s$a;->z(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public z(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V
    .locals 11

    new-instance v10, Ln1/j;

    invoke-static/range {p7 .. p8}, Ly0/n0;->j1(J)J

    move-result-wide v6

    invoke-static/range {p9 .. p10}, Ly0/n0;->j1(J)J

    move-result-wide v8

    move-object v0, v10

    move v1, p2

    move v2, p3

    move-object v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v9}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    move-object v0, p0

    move-object v1, p1

    invoke-virtual {p0, p1, v10}, Landroidx/media3/exoplayer/source/s$a;->A(Ln1/i;Ln1/j;)V

    return-void
.end method
