.class public abstract Lp2/p;
.super Ld1/h;
.source "SourceFile"

# interfaces
.implements Lp2/k;


# instance fields
.field private f:Lp2/k;

.field private g:J


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld1/h;-><init>()V

    return-void
.end method


# virtual methods
.method public a(J)I
    .locals 3

    iget-object v0, p0, Lp2/p;->f:Lp2/k;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/k;

    iget-wide v1, p0, Lp2/p;->g:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Lp2/k;->a(J)I

    move-result p1

    return p1
.end method

.method public b(J)Ljava/util/List;
    .locals 3

    iget-object v0, p0, Lp2/p;->f:Lp2/k;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/k;

    iget-wide v1, p0, Lp2/p;->g:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Lp2/k;->b(J)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public c(I)J
    .locals 4

    iget-object v0, p0, Lp2/p;->f:Lp2/k;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/k;

    invoke-interface {v0, p1}, Lp2/k;->c(I)J

    move-result-wide v0

    iget-wide v2, p0, Lp2/p;->g:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public e()I
    .locals 1

    iget-object v0, p0, Lp2/p;->f:Lp2/k;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/k;

    invoke-interface {v0}, Lp2/k;->e()I

    move-result v0

    return v0
.end method

.method public g()V
    .locals 1

    invoke-super {p0}, Ld1/h;->g()V

    const/4 v0, 0x0

    iput-object v0, p0, Lp2/p;->f:Lp2/k;

    return-void
.end method

.method public p(JLp2/k;J)V
    .locals 2

    .prologue
    iput-wide p1, p0, Ld1/h;->c:J

    iput-object p3, p0, Lp2/p;->f:Lp2/k;

    const-wide v0, 0x7fffffffffffffffL

    cmp-long p3, p4, v0

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    move-wide p1, p4

    :goto_0
    iput-wide p1, p0, Lp2/p;->g:J

    return-void
.end method
