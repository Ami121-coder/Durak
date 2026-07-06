.class public abstract Lv0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/w;


# instance fields
.field protected final a:Lv0/b0$c;


# direct methods
.method protected constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lv0/b0$c;

    invoke-direct {v0}, Lv0/b0$c;-><init>()V

    iput-object v0, p0, Lv0/f;->a:Lv0/b0$c;

    return-void
.end method

.method private B()I
    .locals 2

    .prologue
    invoke-interface {p0}, Lv0/w;->u()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    return v0
.end method


# virtual methods
.method public final A()I
    .locals 4

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    invoke-direct {p0}, Lv0/f;->B()I

    move-result v2

    invoke-interface {p0}, Lv0/w;->v()Z

    move-result v3

    invoke-virtual {v0, v1, v2, v3}, Lv0/b0;->l(IIZ)I

    move-result v0

    :goto_0
    return v0
.end method

.method public final f()Z
    .locals 2

    .prologue
    invoke-virtual {p0}, Lv0/f;->z()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final h()Z
    .locals 3

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    iget-object v2, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget-boolean v0, v0, Lv0/b0$c;->i:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final isPlaying()Z
    .locals 2

    .prologue
    invoke-interface {p0}, Lv0/w;->s()I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    invoke-interface {p0}, Lv0/w;->l()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Lv0/w;->i()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final n()Z
    .locals 2

    .prologue
    invoke-virtual {p0}, Lv0/f;->A()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final q()Z
    .locals 3

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    iget-object v2, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget-boolean v0, v0, Lv0/b0$c;->h:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final x()Z
    .locals 3

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    iget-object v2, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0$c;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final y()J
    .locals 3

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    iget-object v2, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0$c;->d()J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public final z()I
    .locals 4

    .prologue
    invoke-interface {p0}, Lv0/w;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lv0/w;->t()I

    move-result v1

    invoke-direct {p0}, Lv0/f;->B()I

    move-result v2

    invoke-interface {p0}, Lv0/w;->v()Z

    move-result v3

    invoke-virtual {v0, v1, v2, v3}, Lv0/b0;->e(IIZ)I

    move-result v0

    :goto_0
    return v0
.end method
