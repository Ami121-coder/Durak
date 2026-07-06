.class final Lm2/h$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm2/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field public final a:Lv1/s0;

.field public final b:Lm2/u;

.field public final c:Ly0/b0;

.field public d:Lm2/v;

.field public e:Lm2/d;

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field private final j:Ly0/b0;

.field private final k:Ly0/b0;

.field private l:Z


# direct methods
.method public constructor <init>(Lv1/s0;Lm2/v;Lm2/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/h$b;->a:Lv1/s0;

    iput-object p2, p0, Lm2/h$b;->d:Lm2/v;

    iput-object p3, p0, Lm2/h$b;->e:Lm2/d;

    new-instance p1, Lm2/u;

    invoke-direct {p1}, Lm2/u;-><init>()V

    iput-object p1, p0, Lm2/h$b;->b:Lm2/u;

    new-instance p1, Ly0/b0;

    invoke-direct {p1}, Ly0/b0;-><init>()V

    iput-object p1, p0, Lm2/h$b;->c:Ly0/b0;

    new-instance p1, Ly0/b0;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ly0/b0;-><init>(I)V

    iput-object p1, p0, Lm2/h$b;->j:Ly0/b0;

    new-instance p1, Ly0/b0;

    invoke-direct {p1}, Ly0/b0;-><init>()V

    iput-object p1, p0, Lm2/h$b;->k:Ly0/b0;

    invoke-virtual {p0, p2, p3}, Lm2/h$b;->j(Lm2/v;Lm2/d;)V

    return-void
.end method

.method static synthetic a(Lm2/h$b;)Z
    .locals 0

    iget-boolean p0, p0, Lm2/h$b;->l:Z

    return p0
.end method

.method static synthetic b(Lm2/h$b;Z)Z
    .locals 0

    iput-boolean p1, p0, Lm2/h$b;->l:Z

    return p1
.end method


# virtual methods
.method public c()I
    .locals 2

    .prologue
    iget-boolean v0, p0, Lm2/h$b;->l:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->g:[I

    iget v1, p0, Lm2/h$b;->f:I

    aget v0, v0, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v0, v0, Lm2/u;->k:[Z

    iget v1, p0, Lm2/h$b;->f:I

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Lm2/h$b;->g()Lm2/t;

    move-result-object v1

    if-eqz v1, :cond_2

    const/high16 v1, 0x40000000    # 2.0f

    or-int/2addr v0, v1

    :cond_2
    return v0
.end method

.method public d()J
    .locals 3

    .prologue
    iget-boolean v0, p0, Lm2/h$b;->l:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->c:[J

    iget v1, p0, Lm2/h$b;->f:I

    aget-wide v1, v0, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v0, v0, Lm2/u;->g:[J

    iget v1, p0, Lm2/h$b;->h:I

    aget-wide v1, v0, v1

    :goto_0
    return-wide v1
.end method

.method public e()J
    .locals 3

    .prologue
    iget-boolean v0, p0, Lm2/h$b;->l:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->f:[J

    iget v1, p0, Lm2/h$b;->f:I

    aget-wide v1, v0, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget v1, p0, Lm2/h$b;->f:I

    invoke-virtual {v0, v1}, Lm2/u;->c(I)J

    move-result-wide v1

    :goto_0
    return-wide v1
.end method

.method public f()I
    .locals 2

    .prologue
    iget-boolean v0, p0, Lm2/h$b;->l:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->d:[I

    iget v1, p0, Lm2/h$b;->f:I

    aget v0, v0, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v0, v0, Lm2/u;->i:[I

    iget v1, p0, Lm2/h$b;->f:I

    aget v0, v0, v1

    :goto_0
    return v0
.end method

.method public g()Lm2/t;
    .locals 3

    .prologue
    iget-boolean v0, p0, Lm2/h$b;->l:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v0, v0, Lm2/u;->a:Lm2/d;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm2/d;

    iget v0, v0, Lm2/d;->a:I

    iget-object v2, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v2, v2, Lm2/u;->n:Lm2/t;

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v2, v2, Lm2/v;->a:Lm2/s;

    invoke-virtual {v2, v0}, Lm2/s;->a(I)Lm2/t;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_2

    iget-boolean v0, v2, Lm2/t;->a:Z

    if-eqz v0, :cond_2

    move-object v1, v2

    :cond_2
    return-object v1
.end method

.method public h()Z
    .locals 5

    .prologue
    iget v0, p0, Lm2/h$b;->f:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lm2/h$b;->f:I

    iget-boolean v0, p0, Lm2/h$b;->l:Z

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    iget v0, p0, Lm2/h$b;->g:I

    add-int/2addr v0, v1

    iput v0, p0, Lm2/h$b;->g:I

    iget-object v3, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v3, v3, Lm2/u;->h:[I

    iget v4, p0, Lm2/h$b;->h:I

    aget v3, v3, v4

    if-ne v0, v3, :cond_1

    add-int/2addr v4, v1

    iput v4, p0, Lm2/h$b;->h:I

    iput v2, p0, Lm2/h$b;->g:I

    return v2

    :cond_1
    return v1
.end method

.method public i(II)I
    .locals 10

    .prologue
    invoke-virtual {p0}, Lm2/h$b;->g()Lm2/t;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget v2, v0, Lm2/t;->d:I

    if-eqz v2, :cond_1

    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v0, v0, Lm2/u;->o:Ly0/b0;

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lm2/t;->e:[B

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iget-object v2, p0, Lm2/h$b;->k:Ly0/b0;

    array-length v3, v0

    invoke-virtual {v2, v0, v3}, Ly0/b0;->S([BI)V

    iget-object v2, p0, Lm2/h$b;->k:Ly0/b0;

    array-length v0, v0

    move-object v9, v2

    move v2, v0

    move-object v0, v9

    :goto_0
    iget-object v3, p0, Lm2/h$b;->b:Lm2/u;

    iget v4, p0, Lm2/h$b;->f:I

    invoke-virtual {v3, v4}, Lm2/u;->g(I)Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_3

    if-eqz p2, :cond_2

    goto :goto_1

    :cond_2
    move v5, v1

    goto :goto_2

    :cond_3
    :goto_1
    move v5, v4

    :goto_2
    iget-object v6, p0, Lm2/h$b;->j:Ly0/b0;

    invoke-virtual {v6}, Ly0/b0;->e()[B

    move-result-object v6

    if-eqz v5, :cond_4

    const/16 v7, 0x80

    goto :goto_3

    :cond_4
    move v7, v1

    :goto_3
    or-int/2addr v7, v2

    int-to-byte v7, v7

    aput-byte v7, v6, v1

    iget-object v6, p0, Lm2/h$b;->j:Ly0/b0;

    invoke-virtual {v6, v1}, Ly0/b0;->U(I)V

    iget-object v6, p0, Lm2/h$b;->a:Lv1/s0;

    iget-object v7, p0, Lm2/h$b;->j:Ly0/b0;

    invoke-interface {v6, v7, v4, v4}, Lv1/s0;->c(Ly0/b0;II)V

    iget-object v6, p0, Lm2/h$b;->a:Lv1/s0;

    invoke-interface {v6, v0, v2, v4}, Lv1/s0;->c(Ly0/b0;II)V

    if-nez v5, :cond_5

    add-int/2addr v2, v4

    return v2

    :cond_5
    const/4 v0, 0x6

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/16 v7, 0x8

    if-nez v3, :cond_6

    iget-object v3, p0, Lm2/h$b;->c:Ly0/b0;

    invoke-virtual {v3, v7}, Ly0/b0;->Q(I)V

    iget-object v3, p0, Lm2/h$b;->c:Ly0/b0;

    invoke-virtual {v3}, Ly0/b0;->e()[B

    move-result-object v3

    aput-byte v1, v3, v1

    aput-byte v4, v3, v4

    shr-int/lit8 v1, p2, 0x8

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    aput-byte v1, v3, v6

    and-int/lit16 p2, p2, 0xff

    int-to-byte p2, p2

    aput-byte p2, v3, v5

    shr-int/lit8 p2, p1, 0x18

    and-int/lit16 p2, p2, 0xff

    int-to-byte p2, p2

    const/4 v1, 0x4

    aput-byte p2, v3, v1

    shr-int/lit8 p2, p1, 0x10

    and-int/lit16 p2, p2, 0xff

    int-to-byte p2, p2

    const/4 v1, 0x5

    aput-byte p2, v3, v1

    shr-int/lit8 p2, p1, 0x8

    and-int/lit16 p2, p2, 0xff

    int-to-byte p2, p2

    aput-byte p2, v3, v0

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    const/4 p2, 0x7

    aput-byte p1, v3, p2

    iget-object p1, p0, Lm2/h$b;->a:Lv1/s0;

    iget-object p2, p0, Lm2/h$b;->c:Ly0/b0;

    invoke-interface {p1, p2, v7, v4}, Lv1/s0;->c(Ly0/b0;II)V

    add-int/lit8 v2, v2, 0x9

    return v2

    :cond_6
    iget-object p1, p0, Lm2/h$b;->b:Lm2/u;

    iget-object p1, p1, Lm2/u;->o:Ly0/b0;

    invoke-virtual {p1}, Ly0/b0;->N()I

    move-result v3

    const/4 v8, -0x2

    invoke-virtual {p1, v8}, Ly0/b0;->V(I)V

    mul-int/2addr v3, v0

    add-int/2addr v3, v6

    if-eqz p2, :cond_7

    iget-object v0, p0, Lm2/h$b;->c:Ly0/b0;

    invoke-virtual {v0, v3}, Ly0/b0;->Q(I)V

    iget-object v0, p0, Lm2/h$b;->c:Ly0/b0;

    invoke-virtual {v0}, Ly0/b0;->e()[B

    move-result-object v0

    invoke-virtual {p1, v0, v1, v3}, Ly0/b0;->l([BII)V

    aget-byte p1, v0, v6

    and-int/lit16 p1, p1, 0xff

    shl-int/2addr p1, v7

    aget-byte v1, v0, v5

    and-int/lit16 v1, v1, 0xff

    or-int/2addr p1, v1

    add-int/2addr p1, p2

    shr-int/lit8 p2, p1, 0x8

    and-int/lit16 p2, p2, 0xff

    int-to-byte p2, p2

    aput-byte p2, v0, v6

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v0, v5

    iget-object p1, p0, Lm2/h$b;->c:Ly0/b0;

    :cond_7
    iget-object p2, p0, Lm2/h$b;->a:Lv1/s0;

    invoke-interface {p2, p1, v3, v4}, Lv1/s0;->c(Ly0/b0;II)V

    add-int/2addr v2, v4

    add-int/2addr v2, v3

    return v2
.end method

.method public j(Lm2/v;Lm2/d;)V
    .locals 0

    iput-object p1, p0, Lm2/h$b;->d:Lm2/v;

    iput-object p2, p0, Lm2/h$b;->e:Lm2/d;

    iget-object p2, p0, Lm2/h$b;->a:Lv1/s0;

    iget-object p1, p1, Lm2/v;->a:Lm2/s;

    iget-object p1, p1, Lm2/s;->f:Landroidx/media3/common/a;

    invoke-interface {p2, p1}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    invoke-virtual {p0}, Lm2/h$b;->k()V

    return-void
.end method

.method public k()V
    .locals 1

    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    invoke-virtual {v0}, Lm2/u;->f()V

    const/4 v0, 0x0

    iput v0, p0, Lm2/h$b;->f:I

    iput v0, p0, Lm2/h$b;->h:I

    iput v0, p0, Lm2/h$b;->g:I

    iput v0, p0, Lm2/h$b;->i:I

    iput-boolean v0, p0, Lm2/h$b;->l:Z

    return-void
.end method

.method public l(J)V
    .locals 3

    .prologue
    iget v0, p0, Lm2/h$b;->f:I

    :goto_0
    iget-object v1, p0, Lm2/h$b;->b:Lm2/u;

    iget v2, v1, Lm2/u;->f:I

    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Lm2/u;->c(I)J

    move-result-wide v1

    cmp-long v1, v1, p1

    if-gtz v1, :cond_1

    iget-object v1, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v1, v1, Lm2/u;->k:[Z

    aget-boolean v1, v1, v0

    if-eqz v1, :cond_0

    iput v0, p0, Lm2/h$b;->i:I

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public m()V
    .locals 3

    .prologue
    invoke-virtual {p0}, Lm2/h$b;->g()Lm2/t;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v1, v1, Lm2/u;->o:Ly0/b0;

    iget v0, v0, Lm2/t;->d:I

    if-eqz v0, :cond_1

    invoke-virtual {v1, v0}, Ly0/b0;->V(I)V

    :cond_1
    iget-object v0, p0, Lm2/h$b;->b:Lm2/u;

    iget v2, p0, Lm2/h$b;->f:I

    invoke-virtual {v0, v2}, Lm2/u;->g(I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v1}, Ly0/b0;->N()I

    move-result v0

    mul-int/lit8 v0, v0, 0x6

    invoke-virtual {v1, v0}, Ly0/b0;->V(I)V

    :cond_2
    return-void
.end method

.method public n(Landroidx/media3/common/DrmInitData;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->a:Lm2/s;

    iget-object v1, p0, Lm2/h$b;->b:Lm2/u;

    iget-object v1, v1, Lm2/u;->a:Lm2/d;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm2/d;

    iget v1, v1, Lm2/d;->a:I

    invoke-virtual {v0, v1}, Lm2/s;->a(I)Lm2/t;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lm2/t;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1, v0}, Landroidx/media3/common/DrmInitData;->c(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object p1

    iget-object v0, p0, Lm2/h$b;->d:Lm2/v;

    iget-object v0, v0, Lm2/v;->a:Lm2/s;

    iget-object v0, v0, Lm2/s;->f:Landroidx/media3/common/a;

    invoke-virtual {v0}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/media3/common/a$b;->U(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p1

    iget-object v0, p0, Lm2/h$b;->a:Lv1/s0;

    invoke-interface {v0, p1}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    return-void
.end method
