.class public final Landroidx/media3/exoplayer/source/p;
.super Landroidx/media3/exoplayer/source/k0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/p$a;,
        Landroidx/media3/exoplayer/source/p$b;
    }
.end annotation


# instance fields
.field private final m:Z

.field private final n:Lv0/b0$c;

.field private final o:Lv0/b0$b;

.field private p:Landroidx/media3/exoplayer/source/p$a;

.field private q:Landroidx/media3/exoplayer/source/o;

.field private r:Z

.field private s:Z

.field private t:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/r;Z)V
    .locals 1

    .prologue
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/k0;-><init>(Landroidx/media3/exoplayer/source/r;)V

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r;->n()Z

    move-result p2

    if-eqz p2, :cond_0

    move p2, v0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/p;->m:Z

    new-instance p2, Lv0/b0$c;

    invoke-direct {p2}, Lv0/b0$c;-><init>()V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    new-instance p2, Lv0/b0$b;

    invoke-direct {p2}, Lv0/b0$b;-><init>()V

    iput-object p2, p0, Landroidx/media3/exoplayer/source/p;->o:Lv0/b0$b;

    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r;->o()Lv0/b0;

    move-result-object p2

    if-eqz p2, :cond_1

    const/4 p1, 0x0

    invoke-static {p2, p1, p1}, Landroidx/media3/exoplayer/source/p$a;->v(Lv0/b0;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->t:Z

    goto :goto_1

    :cond_1
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r;->e()Lv0/r;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/exoplayer/source/p$a;->u(Lv0/r;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    :goto_1
    return-void
.end method

.method private T(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-static {v0}, Landroidx/media3/exoplayer/source/p$a;->s(Landroidx/media3/exoplayer/source/p$a;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-static {v0}, Landroidx/media3/exoplayer/source/p$a;->s(Landroidx/media3/exoplayer/source/p$a;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Landroidx/media3/exoplayer/source/p$a;->h:Ljava/lang/Object;

    :cond_0
    return-object p1
.end method

.method private U(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-static {v0}, Landroidx/media3/exoplayer/source/p$a;->s(Landroidx/media3/exoplayer/source/p$a;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v0, Landroidx/media3/exoplayer/source/p$a;->h:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-static {p1}, Landroidx/media3/exoplayer/source/p$a;->s(Landroidx/media3/exoplayer/source/p$a;)Ljava/lang/Object;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method private W(J)Z
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object v2, v0, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/p$a;->b(Ljava/lang/Object;)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/p;->o:Lv0/b0$b;

    invoke-virtual {v2, v1, v3}, Lv0/b0;->f(ILv0/b0$b;)Lv0/b0$b;

    move-result-object v1

    iget-wide v1, v1, Lv0/b0$b;->d:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v1, v3

    if-eqz v3, :cond_1

    cmp-long v3, p1, v1

    if-ltz v3, :cond_1

    const-wide/16 p1, 0x1

    sub-long/2addr v1, p1

    const-wide/16 p1, 0x0

    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    :cond_1
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/o;->l(J)V

    const/4 p1, 0x1

    return p1
.end method


# virtual methods
.method public A()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->s:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->r:Z

    invoke-super {p0}, Landroidx/media3/exoplayer/source/c;->A()V

    return-void
.end method

.method protected I(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/r$b;
    .locals 1

    iget-object v0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p;->T(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/r$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p1

    return-object p1
.end method

.method protected P(Lv0/b0;)V
    .locals 14

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->s:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/p$a;->t(Lv0/b0;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/o;->f()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/p;->W(J)Z

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p1}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->t:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/p$a;->t(Lv0/b0;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    goto :goto_0

    :cond_1
    sget-object v0, Lv0/b0$c;->q:Ljava/lang/Object;

    sget-object v1, Landroidx/media3/exoplayer/source/p$a;->h:Ljava/lang/Object;

    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/source/p$a;->v(Lv0/b0;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    goto/16 :goto_3

    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    invoke-virtual {v0}, Lv0/b0$c;->c()J

    move-result-wide v2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    iget-object v0, v0, Lv0/b0$c;->a:Ljava/lang/Object;

    iget-object v4, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/o;->h()J

    move-result-wide v4

    iget-object v6, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object v7, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    iget-object v7, v7, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v7, v7, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v8, p0, Landroidx/media3/exoplayer/source/p;->o:Lv0/b0$b;

    invoke-virtual {v6, v7, v8}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v6, p0, Landroidx/media3/exoplayer/source/p;->o:Lv0/b0$b;

    invoke-virtual {v6}, Lv0/b0$b;->n()J

    move-result-wide v6

    add-long/2addr v6, v4

    iget-object v4, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object v5, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    invoke-virtual {v4, v1, v5}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v1

    invoke-virtual {v1}, Lv0/b0$c;->c()J

    move-result-wide v4

    cmp-long v1, v6, v4

    if-eqz v1, :cond_3

    move-wide v12, v6

    goto :goto_1

    :cond_3
    move-wide v12, v2

    :goto_1
    iget-object v9, p0, Landroidx/media3/exoplayer/source/p;->n:Lv0/b0$c;

    iget-object v10, p0, Landroidx/media3/exoplayer/source/p;->o:Lv0/b0$b;

    const/4 v11, 0x0

    move-object v8, p1

    invoke-virtual/range {v8 .. v13}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v1

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/p;->t:Z

    if-eqz v1, :cond_4

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/p$a;->t(Lv0/b0;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    goto :goto_2

    :cond_4
    invoke-static {p1, v0, v2}, Landroidx/media3/exoplayer/source/p$a;->v(Lv0/b0;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object p1

    :goto_2
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    if-eqz p1, :cond_5

    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/source/p;->W(J)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object p1, p1, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/p;->U(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/r$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p1

    goto :goto_4

    :cond_5
    :goto_3
    const/4 p1, 0x0

    :goto_4
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->t:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->s:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->z(Lv0/b0;)V

    if-eqz p1, :cond_6

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/o;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o;->a(Landroidx/media3/exoplayer/source/r$b;)V

    :cond_6
    return-void
.end method

.method public R()V
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->m:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->r:Z

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/k0;->Q()V

    :cond_0
    return-void
.end method

.method public S(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/o;
    .locals 1

    .prologue
    new-instance v0, Landroidx/media3/exoplayer/source/o;

    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)V

    iget-object p2, p0, Landroidx/media3/exoplayer/source/k0;->k:Landroidx/media3/exoplayer/source/r;

    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/o;->n(Landroidx/media3/exoplayer/source/r;)V

    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/p;->s:Z

    if-eqz p2, :cond_0

    iget-object p2, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/p;->U(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/source/r$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o;->a(Landroidx/media3/exoplayer/source/r$b;)V

    goto :goto_0

    :cond_0
    iput-object v0, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/p;->r:Z

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/p;->r:Z

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/k0;->Q()V

    :cond_1
    :goto_0
    return-object v0
.end method

.method public V()Lv0/b0;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    return-object v0
.end method

.method public bridge synthetic d(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/p;->S(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/o;

    move-result-object p1

    return-object p1
.end method

.method public h(Landroidx/media3/exoplayer/source/q;)V
    .locals 1

    .prologue
    move-object v0, p1

    check-cast v0, Landroidx/media3/exoplayer/source/o;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/o;->m()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->q:Landroidx/media3/exoplayer/source/o;

    :cond_0
    return-void
.end method

.method public m()V
    .locals 0

    return-void
.end method

.method public p(Lv0/r;)V
    .locals 3

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/p;->t:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    new-instance v1, Ln1/w;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/m;->e:Lv0/b0;

    invoke-direct {v1, v2, p1}, Ln1/w;-><init>(Lv0/b0;Lv0/r;)V

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/p$a;->t(Lv0/b0;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroidx/media3/exoplayer/source/p$a;->u(Lv0/r;)Landroidx/media3/exoplayer/source/p$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/source/p;->p:Landroidx/media3/exoplayer/source/p$a;

    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/k0;->k:Landroidx/media3/exoplayer/source/r;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r;->p(Lv0/r;)V

    return-void
.end method
