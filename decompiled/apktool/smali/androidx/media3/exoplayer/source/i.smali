.class public final Landroidx/media3/exoplayer/source/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/r$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/i$a;,
        Landroidx/media3/exoplayer/source/i$b;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/i$a;

.field private b:Landroidx/media3/datasource/a$a;

.field private c:Lp2/s$a;

.field private d:Landroidx/media3/exoplayer/source/r$a;

.field private e:Landroidx/media3/exoplayer/upstream/b;

.field private f:J

.field private g:J

.field private h:J

.field private i:F

.field private j:F

.field private k:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lv1/x;)V
    .locals 1

    new-instance v0, Landroidx/media3/datasource/b$a;

    invoke-direct {v0, p1}, Landroidx/media3/datasource/b$a;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0, p2}, Landroidx/media3/exoplayer/source/i;-><init>(Landroidx/media3/datasource/a$a;Lv1/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/a$a;)V
    .locals 1

    new-instance v0, Lv1/m;

    invoke-direct {v0}, Lv1/m;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/i;-><init>(Landroidx/media3/datasource/a$a;Lv1/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/a$a;Lv1/x;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/i;->b:Landroidx/media3/datasource/a$a;

    new-instance v0, Lp2/h;

    invoke-direct {v0}, Lp2/h;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/i;->c:Lp2/s$a;

    new-instance v1, Landroidx/media3/exoplayer/source/i$a;

    invoke-direct {v1, p2, v0}, Landroidx/media3/exoplayer/source/i$a;-><init>(Lv1/x;Lp2/s$a;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/i$a;->m(Landroidx/media3/datasource/a$a;)V

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/i;->f:J

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/i;->g:J

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/i;->h:J

    const p1, -0x800001

    iput p1, p0, Landroidx/media3/exoplayer/source/i;->i:F

    iput p1, p0, Landroidx/media3/exoplayer/source/i;->j:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/i;->k:Z

    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/i;Landroidx/media3/common/a;)[Lv1/r;
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/i;->j(Landroidx/media3/common/a;)[Lv1/r;

    move-result-object p0

    return-object p0
.end method

.method static synthetic g(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/source/i;->m(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/r$a;

    move-result-object p0

    return-object p0
.end method

.method static synthetic h(Ljava/lang/Class;Landroidx/media3/datasource/a$a;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/i;->n(Ljava/lang/Class;Landroidx/media3/datasource/a$a;)Landroidx/media3/exoplayer/source/r$a;

    move-result-object p0

    return-object p0
.end method

.method private synthetic j(Landroidx/media3/common/a;)[Lv1/r;
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->c:Lp2/s$a;

    invoke-interface {v0, p1}, Lp2/s$a;->a(Landroidx/media3/common/a;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lp2/n;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/i;->c:Lp2/s$a;

    invoke-interface {v1, p1}, Lp2/s$a;->c(Landroidx/media3/common/a;)Lp2/s;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lp2/n;-><init>(Lp2/s;Landroidx/media3/common/a;)V

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/i$b;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/i$b;-><init>(Landroidx/media3/common/a;)V

    :goto_0
    const/4 p1, 0x1

    new-array p1, p1, [Lv1/r;

    const/4 v1, 0x0

    aput-object v0, p1, v1

    return-object p1
.end method

.method private static k(Lv0/r;Landroidx/media3/exoplayer/source/r;)Landroidx/media3/exoplayer/source/r;
    .locals 10

    .prologue
    iget-object v0, p0, Lv0/r;->f:Lv0/r$d;

    iget-wide v1, v0, Lv0/r$d;->b:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-wide v1, v0, Lv0/r$d;->d:J

    const-wide/high16 v3, -0x8000000000000000L

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-boolean v0, v0, Lv0/r$d;->f:Z

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/ClippingMediaSource;

    iget-object p0, p0, Lv0/r;->f:Lv0/r$d;

    iget-wide v3, p0, Lv0/r$d;->b:J

    iget-wide v5, p0, Lv0/r$d;->d:J

    iget-boolean v1, p0, Lv0/r$d;->g:Z

    xor-int/lit8 v7, v1, 0x1

    iget-boolean v8, p0, Lv0/r$d;->e:Z

    iget-boolean v9, p0, Lv0/r$d;->f:Z

    move-object v1, v0

    move-object v2, p1

    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/source/ClippingMediaSource;-><init>(Landroidx/media3/exoplayer/source/r;JJZZZ)V

    return-object v0
.end method

.method private l(Lv0/r;Landroidx/media3/exoplayer/source/r;)Landroidx/media3/exoplayer/source/r;
    .locals 1

    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p1, Lv0/r;->b:Lv0/r$h;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p2
.end method

.method private static m(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/r$a;
    .locals 2

    .prologue
    const/4 v0, 0x0

    :try_start_0
    new-array v1, v0, [Ljava/lang/Class;

    invoke-virtual {p0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/media3/exoplayer/source/r$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static n(Ljava/lang/Class;Landroidx/media3/datasource/a$a;)Landroidx/media3/exoplayer/source/r$a;
    .locals 4

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    new-array v2, v1, [Ljava/lang/Class;

    const-class v3, Landroidx/media3/datasource/a$a;

    aput-object v3, v2, v0

    invoke-virtual {p0, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p0

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v0

    invoke-virtual {p0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/media3/exoplayer/source/r$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method


# virtual methods
.method public bridge synthetic a(Lp2/s$a;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/i;->q(Lp2/s$a;)Landroidx/media3/exoplayer/source/i;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Z)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/i;->i(Z)Landroidx/media3/exoplayer/source/i;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/i;->p(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/i;

    move-result-object p1

    return-object p1
.end method

.method public d(Lv0/r;)Landroidx/media3/exoplayer/source/r;
    .locals 8

    .prologue
    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    iget-object v0, v0, Lv0/r$h;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "ssai"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->d:Landroidx/media3/exoplayer/source/r$a;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/r$a;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r$a;->d(Lv0/r;)Landroidx/media3/exoplayer/source/r;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    iget-object v0, v0, Lv0/r$h;->b:Ljava/lang/String;

    const-string v1, "application/x-image-uri"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Landroidx/media3/exoplayer/source/l$b;

    iget-object v1, p1, Lv0/r;->b:Lv0/r$h;

    iget-wide v1, v1, Lv0/r$h;->i:J

    invoke-static {v1, v2}, Ly0/n0;->G0(J)J

    move-result-wide v1

    const/4 v3, 0x0

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Landroidx/appcompat/app/b0;->a(Ljava/lang/Object;)V

    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/l$b;-><init>(JLandroidx/media3/exoplayer/source/j;)V

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/l$b;->f(Lv0/r;)Landroidx/media3/exoplayer/source/l;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    iget-object v1, v0, Lv0/r$h;->a:Landroid/net/Uri;

    iget-object v0, v0, Lv0/r$h;->b:Ljava/lang/String;

    invoke-static {v1, v0}, Ly0/n0;->r0(Landroid/net/Uri;Ljava/lang/String;)I

    move-result v0

    iget-object v1, p1, Lv0/r;->b:Lv0/r$h;

    iget-wide v1, v1, Lv0/r$h;->i:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v1, v3

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/i$a;->o(I)V

    :cond_2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/i$a;->f(I)Landroidx/media3/exoplayer/source/r$a;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v1, p1, Lv0/r;->d:Lv0/r$g;

    invoke-virtual {v1}, Lv0/r$g;->a()Lv0/r$g$a;

    move-result-object v1

    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    iget-wide v5, v5, Lv0/r$g;->a:J

    cmp-long v5, v5, v3

    if-nez v5, :cond_3

    iget-wide v5, p0, Landroidx/media3/exoplayer/source/i;->f:J

    invoke-virtual {v1, v5, v6}, Lv0/r$g$a;->k(J)Lv0/r$g$a;

    :cond_3
    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    iget v5, v5, Lv0/r$g;->d:F

    const v6, -0x800001

    cmpl-float v5, v5, v6

    if-nez v5, :cond_4

    iget v5, p0, Landroidx/media3/exoplayer/source/i;->i:F

    invoke-virtual {v1, v5}, Lv0/r$g$a;->j(F)Lv0/r$g$a;

    :cond_4
    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    iget v5, v5, Lv0/r$g;->e:F

    cmpl-float v5, v5, v6

    if-nez v5, :cond_5

    iget v5, p0, Landroidx/media3/exoplayer/source/i;->j:F

    invoke-virtual {v1, v5}, Lv0/r$g$a;->h(F)Lv0/r$g$a;

    :cond_5
    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    iget-wide v5, v5, Lv0/r$g;->b:J

    cmp-long v5, v5, v3

    if-nez v5, :cond_6

    iget-wide v5, p0, Landroidx/media3/exoplayer/source/i;->g:J

    invoke-virtual {v1, v5, v6}, Lv0/r$g$a;->i(J)Lv0/r$g$a;

    :cond_6
    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    iget-wide v5, v5, Lv0/r$g;->c:J

    cmp-long v5, v5, v3

    if-nez v5, :cond_7

    iget-wide v5, p0, Landroidx/media3/exoplayer/source/i;->h:J

    invoke-virtual {v1, v5, v6}, Lv0/r$g$a;->g(J)Lv0/r$g$a;

    :cond_7
    invoke-virtual {v1}, Lv0/r$g$a;->f()Lv0/r$g;

    move-result-object v1

    iget-object v5, p1, Lv0/r;->d:Lv0/r$g;

    invoke-virtual {v1, v5}, Lv0/r$g;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    invoke-virtual {p1}, Lv0/r;->a()Lv0/r$c;

    move-result-object p1

    invoke-virtual {p1, v1}, Lv0/r$c;->b(Lv0/r$g;)Lv0/r$c;

    move-result-object p1

    invoke-virtual {p1}, Lv0/r$c;->a()Lv0/r;

    move-result-object p1

    :cond_8
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r$a;->d(Lv0/r;)Landroidx/media3/exoplayer/source/r;

    move-result-object v0

    iget-object v1, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/r$h;

    iget-object v1, v1, Lv0/r$h;->f:Lcom/google/common/collect/ImmutableList;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_d

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    add-int/2addr v5, v2

    new-array v2, v5, [Landroidx/media3/exoplayer/source/r;

    const/4 v5, 0x0

    aput-object v0, v2, v5

    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    if-ge v5, v0, :cond_c

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/i;->k:Z

    if-eqz v0, :cond_a

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget-object v6, v6, Lv0/r$k;->b:Ljava/lang/String;

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget-object v6, v6, Lv0/r$k;->c:Ljava/lang/String;

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget v6, v6, Lv0/r$k;->d:I

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->q0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget v6, v6, Lv0/r$k;->e:I

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->m0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget-object v6, v6, Lv0/r$k;->f:Ljava/lang/String;

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->c0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/r$k;

    iget-object v6, v6, Lv0/r$k;->g:Ljava/lang/String;

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    new-instance v6, Ln1/g;

    invoke-direct {v6, p0, v0}, Ln1/g;-><init>(Landroidx/media3/exoplayer/source/i;Landroidx/media3/common/a;)V

    new-instance v0, Landroidx/media3/exoplayer/source/b0$b;

    iget-object v7, p0, Landroidx/media3/exoplayer/source/i;->b:Landroidx/media3/datasource/a$a;

    invoke-direct {v0, v7, v6}, Landroidx/media3/exoplayer/source/b0$b;-><init>(Landroidx/media3/datasource/a$a;Lv1/x;)V

    iget-object v6, p0, Landroidx/media3/exoplayer/source/i;->e:Landroidx/media3/exoplayer/upstream/b;

    if-eqz v6, :cond_9

    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/source/b0$b;->j(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/b0$b;

    :cond_9
    add-int/lit8 v6, v5, 0x1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lv0/r$k;

    iget-object v7, v7, Lv0/r$k;->a:Landroid/net/Uri;

    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lv0/r;->b(Ljava/lang/String;)Lv0/r;

    move-result-object v7

    invoke-virtual {v0, v7}, Landroidx/media3/exoplayer/source/b0$b;->g(Lv0/r;)Landroidx/media3/exoplayer/source/b0;

    move-result-object v0

    aput-object v0, v2, v6

    goto :goto_1

    :cond_a
    new-instance v0, Landroidx/media3/exoplayer/source/h0$b;

    iget-object v6, p0, Landroidx/media3/exoplayer/source/i;->b:Landroidx/media3/datasource/a$a;

    invoke-direct {v0, v6}, Landroidx/media3/exoplayer/source/h0$b;-><init>(Landroidx/media3/datasource/a$a;)V

    iget-object v6, p0, Landroidx/media3/exoplayer/source/i;->e:Landroidx/media3/exoplayer/upstream/b;

    if-eqz v6, :cond_b

    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/source/h0$b;->b(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/h0$b;

    :cond_b
    add-int/lit8 v6, v5, 0x1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lv0/r$k;

    invoke-virtual {v0, v7, v3, v4}, Landroidx/media3/exoplayer/source/h0$b;->a(Lv0/r$k;J)Landroidx/media3/exoplayer/source/h0;

    move-result-object v0

    aput-object v0, v2, v6

    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_c
    new-instance v0, Landroidx/media3/exoplayer/source/MergingMediaSource;

    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/source/MergingMediaSource;-><init>([Landroidx/media3/exoplayer/source/r;)V

    :cond_d
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/source/i;->k(Lv0/r;Landroidx/media3/exoplayer/source/r;)Landroidx/media3/exoplayer/source/r;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/i;->l(Lv0/r;Landroidx/media3/exoplayer/source/r;)Landroidx/media3/exoplayer/source/r;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic e(Li1/o;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/i;->o(Li1/o;)Landroidx/media3/exoplayer/source/i;

    move-result-object p1

    return-object p1
.end method

.method public i(Z)Landroidx/media3/exoplayer/source/i;
    .locals 1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/i;->k:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/i$a;->q(Z)V

    return-object p0
.end method

.method public o(Li1/o;)Landroidx/media3/exoplayer/source/i;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    const-string v1, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v1}, Ly0/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Li1/o;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/i$a;->n(Li1/o;)V

    return-object p0
.end method

.method public p(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/i;
    .locals 1

    const-string v0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v0}, Ly0/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/upstream/b;

    iput-object v0, p0, Landroidx/media3/exoplayer/source/i;->e:Landroidx/media3/exoplayer/upstream/b;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/i$a;->p(Landroidx/media3/exoplayer/upstream/b;)V

    return-object p0
.end method

.method public q(Lp2/s$a;)Landroidx/media3/exoplayer/source/i;
    .locals 1

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/s$a;

    iput-object v0, p0, Landroidx/media3/exoplayer/source/i;->c:Lp2/s$a;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/i;->a:Landroidx/media3/exoplayer/source/i$a;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/i$a;->r(Lp2/s$a;)V

    return-object p0
.end method
