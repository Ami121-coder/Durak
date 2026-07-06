.class final Landroidx/media3/exoplayer/l2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/l2$c;,
        Landroidx/media3/exoplayer/l2$d;,
        Landroidx/media3/exoplayer/l2$b;,
        Landroidx/media3/exoplayer/l2$a;
    }
.end annotation


# instance fields
.field private final a:Le1/s3;

.field private final b:Ljava/util/List;

.field private final c:Ljava/util/IdentityHashMap;

.field private final d:Ljava/util/Map;

.field private final e:Landroidx/media3/exoplayer/l2$d;

.field private final f:Ljava/util/HashMap;

.field private final g:Ljava/util/Set;

.field private final h:Le1/a;

.field private final i:Ly0/j;

.field private j:Ln1/u;

.field private k:Z

.field private l:Lb1/n;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/l2$d;Le1/a;Ly0/j;Le1/s3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Landroidx/media3/exoplayer/l2;->a:Le1/s3;

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->e:Landroidx/media3/exoplayer/l2$d;

    new-instance p1, Ln1/u$a;

    const/4 p4, 0x0

    invoke-direct {p1, p4}, Ln1/u$a;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    new-instance p1, Ljava/util/IdentityHashMap;

    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->c:Ljava/util/IdentityHashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->d:Ljava/util/Map;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    iput-object p2, p0, Landroidx/media3/exoplayer/l2;->h:Le1/a;

    iput-object p3, p0, Landroidx/media3/exoplayer/l2;->i:Ly0/j;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    return-void
.end method

.method private B(II)V
    .locals 4

    .prologue
    const/4 v0, 0x1

    sub-int/2addr p2, v0

    :goto_0
    if-lt p2, p1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/l2$c;

    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->d:Ljava/util/Map;

    iget-object v3, v1, Landroidx/media3/exoplayer/l2$c;->b:Ljava/lang/Object;

    invoke-interface {v2, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p;->V()Lv0/b0;

    move-result-object v2

    invoke-virtual {v2}, Lv0/b0;->p()I

    move-result v2

    neg-int v2, v2

    invoke-direct {p0, p2, v2}, Landroidx/media3/exoplayer/l2;->g(II)V

    iput-boolean v0, v1, Landroidx/media3/exoplayer/l2$c;->e:Z

    iget-boolean v2, p0, Landroidx/media3/exoplayer/l2;->k:Z

    if-eqz v2, :cond_0

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/l2;->v(Landroidx/media3/exoplayer/l2$c;)V

    :cond_0
    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/source/r;Lv0/b0;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2;->u(Landroidx/media3/exoplayer/source/r;Lv0/b0;)V

    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/l2;)Ly0/j;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/l2;->i:Ly0/j;

    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/l2$c;Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/r$b;
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/l2;->n(Landroidx/media3/exoplayer/l2$c;Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p0

    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/l2$c;I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/l2;->s(Landroidx/media3/exoplayer/l2$c;I)I

    move-result p0

    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/l2;)Le1/a;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/l2;->h:Le1/a;

    return-object p0
.end method

.method private g(II)V
    .locals 2

    .prologue
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    iget v1, v0, Landroidx/media3/exoplayer/l2$c;->d:I

    add-int/2addr v1, p2

    iput v1, v0, Landroidx/media3/exoplayer/l2$c;->d:I

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method private j(Landroidx/media3/exoplayer/l2$c;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/l2$b;

    if-eqz p1, :cond_0

    iget-object v0, p1, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object p1, p1, Landroidx/media3/exoplayer/l2$b;->b:Landroidx/media3/exoplayer/source/r$c;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r;->k(Landroidx/media3/exoplayer/source/r$c;)V

    :cond_0
    return-void
.end method

.method private k()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/l2$c;

    iget-object v2, v1, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/l2;->j(Landroidx/media3/exoplayer/l2$c;)V

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method private l(Landroidx/media3/exoplayer/l2$c;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/l2$b;

    if-eqz p1, :cond_0

    iget-object v0, p1, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object p1, p1, Landroidx/media3/exoplayer/l2$b;->b:Landroidx/media3/exoplayer/source/r$c;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r;->i(Landroidx/media3/exoplayer/source/r$c;)V

    :cond_0
    return-void
.end method

.method private static m(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/a;->v(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static n(Landroidx/media3/exoplayer/l2$c;Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/r$b;
    .locals 5

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/r$b;

    iget-wide v1, v1, Landroidx/media3/exoplayer/source/r$b;->d:J

    iget-wide v3, p1, Landroidx/media3/exoplayer/source/r$b;->d:J

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-object v0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-static {p0, v0}, Landroidx/media3/exoplayer/l2;->p(Landroidx/media3/exoplayer/l2$c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/r$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p0

    return-object p0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static o(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/a;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static p(Landroidx/media3/exoplayer/l2$c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/l2$c;->b:Ljava/lang/Object;

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/a;->y(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static s(Landroidx/media3/exoplayer/l2$c;I)I
    .locals 0

    iget p0, p0, Landroidx/media3/exoplayer/l2$c;->d:I

    add-int/2addr p1, p0

    return p1
.end method

.method private synthetic u(Landroidx/media3/exoplayer/source/r;Lv0/b0;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/l2;->e:Landroidx/media3/exoplayer/l2$d;

    invoke-interface {p1}, Landroidx/media3/exoplayer/l2$d;->c()V

    return-void
.end method

.method private v(Landroidx/media3/exoplayer/l2$c;)V
    .locals 3

    .prologue
    iget-boolean v0, p1, Landroidx/media3/exoplayer/l2$c;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$b;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$b;

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v2, v0, Landroidx/media3/exoplayer/l2$b;->b:Landroidx/media3/exoplayer/source/r$c;

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/r;->j(Landroidx/media3/exoplayer/source/r$c;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v2, v0, Landroidx/media3/exoplayer/l2$b;->c:Landroidx/media3/exoplayer/l2$a;

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/r;->c(Landroidx/media3/exoplayer/source/s;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v0, v0, Landroidx/media3/exoplayer/l2$b;->c:Landroidx/media3/exoplayer/l2$a;

    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/r;->g(Landroidx/media3/exoplayer/drm/h;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method private x(Landroidx/media3/exoplayer/l2$c;)V
    .locals 5

    iget-object v0, p1, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    new-instance v1, Landroidx/media3/exoplayer/y1;

    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/y1;-><init>(Landroidx/media3/exoplayer/l2;)V

    new-instance v2, Landroidx/media3/exoplayer/l2$a;

    invoke-direct {v2, p0, p1}, Landroidx/media3/exoplayer/l2$a;-><init>(Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/l2$c;)V

    iget-object v3, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    new-instance v4, Landroidx/media3/exoplayer/l2$b;

    invoke-direct {v4, v0, v1, v2}, Landroidx/media3/exoplayer/l2$b;-><init>(Landroidx/media3/exoplayer/source/r;Landroidx/media3/exoplayer/source/r$c;Landroidx/media3/exoplayer/l2$a;)V

    invoke-virtual {v3, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ly0/n0;->B()Landroid/os/Handler;

    move-result-object p1

    invoke-interface {v0, p1, v2}, Landroidx/media3/exoplayer/source/r;->b(Landroid/os/Handler;Landroidx/media3/exoplayer/source/s;)V

    invoke-static {}, Ly0/n0;->B()Landroid/os/Handler;

    move-result-object p1

    invoke-interface {v0, p1, v2}, Landroidx/media3/exoplayer/source/r;->f(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/h;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/l2;->l:Lb1/n;

    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->a:Le1/s3;

    invoke-interface {v0, v1, p1, v2}, Landroidx/media3/exoplayer/source/r;->a(Landroidx/media3/exoplayer/source/r$c;Lb1/n;Le1/s3;)V

    return-void
.end method


# virtual methods
.method public A(IILn1/u;)Lv0/b0;
    .locals 1

    .prologue
    if-ltz p1, :cond_0

    if-gt p1, p2, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->r()I

    move-result v0

    if-gt p2, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    iput-object p3, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2;->B(II)V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->i()Lv0/b0;

    move-result-object p1

    return-object p1
.end method

.method public C(Ljava/util/List;Ln1/u;)Lv0/b0;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/l2;->B(II)V

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {p0, v0, p1, p2}, Landroidx/media3/exoplayer/l2;->f(ILjava/util/List;Ln1/u;)Lv0/b0;

    move-result-object p1

    return-object p1
.end method

.method public D(Ln1/u;)Lv0/b0;
    .locals 2

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->r()I

    move-result v0

    invoke-interface {p1}, Ln1/u;->getLength()I

    move-result v1

    if-eq v1, v0, :cond_0

    invoke-interface {p1}, Ln1/u;->e()Ln1/u;

    move-result-object p1

    const/4 v1, 0x0

    invoke-interface {p1, v1, v0}, Ln1/u;->g(II)Ln1/u;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->i()Lv0/b0;

    move-result-object p1

    return-object p1
.end method

.method public E(IILjava/util/List;)Lv0/b0;
    .locals 4

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p1, :cond_0

    if-gt p1, p2, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->r()I

    move-result v2

    if-gt p2, v2, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    invoke-static {v2}, Ly0/a;->a(Z)V

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v2

    sub-int v3, p2, p1

    if-ne v2, v3, :cond_1

    move v0, v1

    :cond_1
    invoke-static {v0}, Ly0/a;->a(Z)V

    move v0, p1

    :goto_1
    if-ge v0, p2, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/l2$c;

    iget-object v1, v1, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    sub-int v2, v0, p1

    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/r;

    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/p;->p(Lv0/r;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->i()Lv0/b0;

    move-result-object p1

    return-object p1
.end method

.method public f(ILjava/util/List;Ln1/u;)Lv0/b0;
    .locals 3

    .prologue
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p3, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    move p3, p1

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/2addr v0, p1

    if-ge p3, v0, :cond_3

    sub-int v0, p3, p1

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    if-lez p3, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    add-int/lit8 v2, p3, -0x1

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/l2$c;

    iget-object v2, v1, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p;->V()Lv0/b0;

    move-result-object v2

    iget v1, v1, Landroidx/media3/exoplayer/l2$c;->d:I

    invoke-virtual {v2}, Lv0/b0;->p()I

    move-result v2

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/l2$c;->b(I)V

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/l2$c;->b(I)V

    :goto_1
    iget-object v1, v0, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/p;->V()Lv0/b0;

    move-result-object v1

    invoke-virtual {v1}, Lv0/b0;->p()I

    move-result v1

    invoke-direct {p0, p3, v1}, Landroidx/media3/exoplayer/l2;->g(II)V

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v1, p3, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->d:Ljava/util/Map;

    iget-object v2, v0, Landroidx/media3/exoplayer/l2$c;->b:Ljava/lang/Object;

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v1, p0, Landroidx/media3/exoplayer/l2;->k:Z

    if-eqz v1, :cond_2

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l2;->x(Landroidx/media3/exoplayer/l2$c;)V

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {v1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l2;->j(Landroidx/media3/exoplayer/l2$c;)V

    :cond_2
    :goto_2
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/l2;->i()Lv0/b0;

    move-result-object p1

    return-object p1
.end method

.method public h(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;
    .locals 2

    iget-object v0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-static {v1}, Landroidx/media3/exoplayer/l2;->m(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/r$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p1

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->d:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l2;->l(Landroidx/media3/exoplayer/l2$c;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v1, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/p;->S(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/o;

    move-result-object p1

    iget-object p2, p0, Landroidx/media3/exoplayer/l2;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0}, Landroidx/media3/exoplayer/l2;->k()V

    return-object p1
.end method

.method public i()Lv0/b0;
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lv0/b0;->a:Lv0/b0;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/exoplayer/l2$c;

    iput v1, v2, Landroidx/media3/exoplayer/l2$c;->d:I

    iget-object v2, v2, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p;->V()Lv0/b0;

    move-result-object v2

    invoke-virtual {v2}, Lv0/b0;->p()I

    move-result v2

    add-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/o2;

    iget-object v1, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/o2;-><init>(Ljava/util/Collection;Ln1/u;)V

    return-object v0
.end method

.method public q()Ln1/u;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->j:Ln1/u;

    return-object v0
.end method

.method public r()I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public t()Z
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/l2;->k:Z

    return v0
.end method

.method public w(Lb1/n;)V
    .locals 3

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/l2;->k:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-static {v0}, Ly0/a;->g(Z)V

    iput-object p1, p0, Landroidx/media3/exoplayer/l2;->l:Lb1/n;

    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l2;->x(Landroidx/media3/exoplayer/l2$c;)V

    iget-object v2, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/l2;->k:Z

    return-void
.end method

.method public y()V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/l2$b;

    :try_start_0
    iget-object v2, v1, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v3, v1, Landroidx/media3/exoplayer/l2$b;->b:Landroidx/media3/exoplayer/source/r$c;

    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/source/r;->j(Landroidx/media3/exoplayer/source/r$c;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    const-string v3, "MediaSourceList"

    const-string v4, "Failed to release child source."

    invoke-static {v3, v4, v2}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    iget-object v2, v1, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v3, v1, Landroidx/media3/exoplayer/l2$b;->c:Landroidx/media3/exoplayer/l2$a;

    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/source/r;->c(Landroidx/media3/exoplayer/source/s;)V

    iget-object v2, v1, Landroidx/media3/exoplayer/l2$b;->a:Landroidx/media3/exoplayer/source/r;

    iget-object v1, v1, Landroidx/media3/exoplayer/l2$b;->c:Landroidx/media3/exoplayer/l2$a;

    invoke-interface {v2, v1}, Landroidx/media3/exoplayer/source/r;->g(Landroidx/media3/exoplayer/drm/h;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->f:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->g:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/l2;->k:Z

    return-void
.end method

.method public z(Landroidx/media3/exoplayer/source/q;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/l2;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/l2$c;

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/p;->h(Landroidx/media3/exoplayer/source/q;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/l2$c;->c:Ljava/util/List;

    check-cast p1, Landroidx/media3/exoplayer/source/o;

    iget-object p1, p1, Landroidx/media3/exoplayer/source/o;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/media3/exoplayer/l2;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {p1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/l2;->k()V

    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/l2;->v(Landroidx/media3/exoplayer/l2$c;)V

    return-void
.end method
