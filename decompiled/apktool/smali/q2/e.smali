.class abstract Lq2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp2/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq2/e$b;,
        Lq2/e$c;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/ArrayDeque;

.field private final b:Ljava/util/ArrayDeque;

.field private final c:Ljava/util/PriorityQueue;

.field private d:Lq2/e$b;

.field private e:J

.field private f:J

.field private g:J


# direct methods
.method public constructor <init>()V
    .locals 5

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Lq2/e;->a:Ljava/util/ArrayDeque;

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    const/16 v2, 0xa

    if-ge v1, v2, :cond_0

    iget-object v2, p0, Lq2/e;->a:Ljava/util/ArrayDeque;

    new-instance v3, Lq2/e$b;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lq2/e$b;-><init>(Lq2/e$a;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/ArrayDeque;

    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v1, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    :goto_1
    const/4 v1, 0x2

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    new-instance v2, Lq2/e$c;

    new-instance v3, Lq2/d;

    invoke-direct {v3, p0}, Lq2/d;-><init>(Lq2/e;)V

    invoke-direct {v2, v3}, Lq2/e$c;-><init>(Ld1/h$a;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/util/PriorityQueue;

    invoke-direct {v0}, Ljava/util/PriorityQueue;-><init>()V

    iput-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lq2/e;->g:J

    return-void
.end method

.method private o(Lq2/e$b;)V
    .locals 1

    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->g()V

    iget-object v0, p0, Lq2/e;->a:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq2/e;->j()Lp2/p;

    move-result-object v0

    return-object v0
.end method

.method public b(J)V
    .locals 0

    iput-wide p1, p0, Lq2/e;->e:J

    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lp2/o;

    invoke-virtual {p0, p1}, Lq2/e;->n(Lp2/o;)V

    return-void
.end method

.method public final d(J)V
    .locals 0

    iput-wide p1, p0, Lq2/e;->g:J

    return-void
.end method

.method public bridge synthetic e()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq2/e;->i()Lp2/o;

    move-result-object v0

    return-object v0
.end method

.method public flush()V
    .locals 2

    .prologue
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lq2/e;->f:J

    iput-wide v0, p0, Lq2/e;->e:J

    :goto_0
    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    invoke-direct {p0, v0}, Lq2/e;->o(Lq2/e$b;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lq2/e;->d:Lq2/e$b;

    if-eqz v0, :cond_1

    invoke-direct {p0, v0}, Lq2/e;->o(Lq2/e$b;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lq2/e;->d:Lq2/e$b;

    :cond_1
    return-void
.end method

.method protected abstract g()Lp2/k;
.end method

.method protected abstract h(Lp2/o;)V
.end method

.method public i()Lp2/o;
    .locals 1

    .prologue
    iget-object v0, p0, Lq2/e;->d:Lq2/e$b;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p0, Lq2/e;->a:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v0, p0, Lq2/e;->a:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    iput-object v0, p0, Lq2/e;->d:Lq2/e$b;

    return-object v0
.end method

.method public j()Lp2/p;
    .locals 9

    .prologue
    iget-object v0, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    :goto_0
    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    iget-wide v2, v0, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v4, p0, Lq2/e;->e:J

    cmp-long v0, v2, v4

    if-gtz v0, :cond_3

    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/e$b;

    invoke-virtual {v0}, Ld1/a;->j()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v1, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/p;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/p;

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Ld1/a;->f(I)V

    invoke-direct {p0, v0}, Lq2/e;->o(Lq2/e$b;)V

    return-object v1

    :cond_1
    invoke-virtual {p0, v0}, Lq2/e;->h(Lp2/o;)V

    invoke-virtual {p0}, Lq2/e;->m()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p0}, Lq2/e;->g()Lp2/k;

    move-result-object v6

    iget-object v1, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/p;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/p;

    iget-wide v4, v0, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    const-wide v7, 0x7fffffffffffffffL

    move-object v3, v1

    invoke-virtual/range {v3 .. v8}, Lp2/p;->p(JLp2/k;J)V

    invoke-direct {p0, v0}, Lq2/e;->o(Lq2/e$b;)V

    return-object v1

    :cond_2
    invoke-direct {p0, v0}, Lq2/e;->o(Lq2/e$b;)V

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method protected final k()Lp2/p;
    .locals 1

    iget-object v0, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/p;

    return-object v0
.end method

.method protected final l()J
    .locals 2

    iget-wide v0, p0, Lq2/e;->e:J

    return-wide v0
.end method

.method protected abstract m()Z
.end method

.method public n(Lp2/o;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lq2/e;->d:Lq2/e$b;

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    check-cast p1, Lq2/e$b;

    iget-wide v0, p0, Lq2/e;->g:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    iget-wide v2, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    cmp-long v0, v2, v0

    if-gez v0, :cond_1

    invoke-direct {p0, p1}, Lq2/e;->o(Lq2/e$b;)V

    goto :goto_1

    :cond_1
    iget-wide v0, p0, Lq2/e;->f:J

    const-wide/16 v2, 0x1

    add-long/2addr v2, v0

    iput-wide v2, p0, Lq2/e;->f:J

    invoke-static {p1, v0, v1}, Lq2/e$b;->u(Lq2/e$b;J)J

    iget-object v0, p0, Lq2/e;->c:Ljava/util/PriorityQueue;

    invoke-virtual {v0, p1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, Lq2/e;->d:Lq2/e$b;

    return-void
.end method

.method protected p(Lp2/p;)V
    .locals 1

    invoke-virtual {p1}, Lp2/p;->g()V

    iget-object v0, p0, Lq2/e;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public release()V
    .locals 0

    return-void
.end method
