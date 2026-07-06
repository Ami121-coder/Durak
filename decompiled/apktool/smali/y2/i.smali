.class public final Ly2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly2/m;


# static fields
.field private static final w:[B


# instance fields
.field private final a:Z

.field private final b:Ly0/a0;

.field private final c:Ly0/b0;

.field private final d:Ljava/lang/String;

.field private final e:I

.field private f:Ljava/lang/String;

.field private g:Lv1/s0;

.field private h:Lv1/s0;

.field private i:I

.field private j:I

.field private k:I

.field private l:Z

.field private m:Z

.field private n:I

.field private o:I

.field private p:I

.field private q:Z

.field private r:J

.field private s:I

.field private t:J

.field private u:Lv1/s0;

.field private v:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, Ly2/i;->w:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x49t
        0x44t
        0x33t
    .end array-data
.end method

.method public constructor <init>(Z)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Ly2/i;-><init>(ZLjava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;I)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ly0/a0;

    const/4 v1, 0x7

    new-array v1, v1, [B

    invoke-direct {v0, v1}, Ly0/a0;-><init>([B)V

    iput-object v0, p0, Ly2/i;->b:Ly0/a0;

    new-instance v0, Ly0/b0;

    sget-object v1, Ly2/i;->w:[B

    const/16 v2, 0xa

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v1

    invoke-direct {v0, v1}, Ly0/b0;-><init>([B)V

    iput-object v0, p0, Ly2/i;->c:Ly0/b0;

    invoke-direct {p0}, Ly2/i;->s()V

    const/4 v0, -0x1

    iput v0, p0, Ly2/i;->n:I

    iput v0, p0, Ly2/i;->o:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ly2/i;->r:J

    iput-wide v0, p0, Ly2/i;->t:J

    iput-boolean p1, p0, Ly2/i;->a:Z

    iput-object p2, p0, Ly2/i;->d:Ljava/lang/String;

    iput p3, p0, Ly2/i;->e:I

    return-void
.end method

.method private b()V
    .locals 1

    iget-object v0, p0, Ly2/i;->g:Lv1/s0;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ly2/i;->u:Lv1/s0;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ly2/i;->h:Lv1/s0;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private g(Ly0/b0;)V
    .locals 2

    .prologue
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    iget-object v0, v0, Ly0/a0;->a:[B

    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v1

    invoke-virtual {p1}, Ly0/b0;->f()I

    move-result p1

    aget-byte p1, v1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    iget-object p1, p0, Ly2/i;->b:Ly0/a0;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Ly0/a0;->p(I)V

    iget-object p1, p0, Ly2/i;->b:Ly0/a0;

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Ly0/a0;->h(I)I

    move-result p1

    iget v0, p0, Ly2/i;->o:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    if-eq p1, v0, :cond_1

    invoke-direct {p0}, Ly2/i;->q()V

    return-void

    :cond_1
    iget-boolean v0, p0, Ly2/i;->m:Z

    if-nez v0, :cond_2

    const/4 v0, 0x1

    iput-boolean v0, p0, Ly2/i;->m:Z

    iget v0, p0, Ly2/i;->p:I

    iput v0, p0, Ly2/i;->n:I

    iput p1, p0, Ly2/i;->o:I

    :cond_2
    invoke-direct {p0}, Ly2/i;->t()V

    return-void
.end method

.method private h(Ly0/b0;I)Z
    .locals 8

    .prologue
    add-int/lit8 v0, p2, 0x1

    invoke-virtual {p1, v0}, Ly0/b0;->U(I)V

    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    iget-object v0, v0, Ly0/a0;->a:[B

    const/4 v1, 0x1

    invoke-direct {p0, p1, v0, v1}, Ly2/i;->w(Ly0/b0;[BI)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v3, 0x4

    invoke-virtual {v0, v3}, Ly0/a0;->p(I)V

    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    iget v4, p0, Ly2/i;->n:I

    const/4 v5, -0x1

    if-eq v4, v5, :cond_1

    if-eq v0, v4, :cond_1

    return v2

    :cond_1
    iget v4, p0, Ly2/i;->o:I

    const/4 v6, 0x2

    if-eq v4, v5, :cond_4

    iget-object v4, p0, Ly2/i;->b:Ly0/a0;

    iget-object v4, v4, Ly0/a0;->a:[B

    invoke-direct {p0, p1, v4, v1}, Ly2/i;->w(Ly0/b0;[BI)Z

    move-result v4

    if-nez v4, :cond_2

    return v1

    :cond_2
    iget-object v4, p0, Ly2/i;->b:Ly0/a0;

    invoke-virtual {v4, v6}, Ly0/a0;->p(I)V

    iget-object v4, p0, Ly2/i;->b:Ly0/a0;

    invoke-virtual {v4, v3}, Ly0/a0;->h(I)I

    move-result v4

    iget v7, p0, Ly2/i;->o:I

    if-eq v4, v7, :cond_3

    return v2

    :cond_3
    add-int/lit8 v4, p2, 0x2

    invoke-virtual {p1, v4}, Ly0/b0;->U(I)V

    :cond_4
    iget-object v4, p0, Ly2/i;->b:Ly0/a0;

    iget-object v4, v4, Ly0/a0;->a:[B

    invoke-direct {p0, p1, v4, v3}, Ly2/i;->w(Ly0/b0;[BI)Z

    move-result v3

    if-nez v3, :cond_5

    return v1

    :cond_5
    iget-object v3, p0, Ly2/i;->b:Ly0/a0;

    const/16 v4, 0xe

    invoke-virtual {v3, v4}, Ly0/a0;->p(I)V

    iget-object v3, p0, Ly2/i;->b:Ly0/a0;

    const/16 v4, 0xd

    invoke-virtual {v3, v4}, Ly0/a0;->h(I)I

    move-result v3

    const/4 v4, 0x7

    if-ge v3, v4, :cond_6

    return v2

    :cond_6
    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v4

    invoke-virtual {p1}, Ly0/b0;->g()I

    move-result p1

    add-int/2addr p2, v3

    if-lt p2, p1, :cond_7

    return v1

    :cond_7
    aget-byte v3, v4, p2

    if-ne v3, v5, :cond_a

    add-int/2addr p2, v1

    if-ne p2, p1, :cond_8

    return v1

    :cond_8
    aget-byte p1, v4, p2

    invoke-direct {p0, v5, p1}, Ly2/i;->l(BB)Z

    move-result p1

    if-eqz p1, :cond_9

    aget-byte p1, v4, p2

    and-int/lit8 p1, p1, 0x8

    shr-int/lit8 p1, p1, 0x3

    if-ne p1, v0, :cond_9

    goto :goto_0

    :cond_9
    move v1, v2

    :goto_0
    return v1

    :cond_a
    const/16 v0, 0x49

    if-eq v3, v0, :cond_b

    return v2

    :cond_b
    add-int/lit8 v0, p2, 0x1

    if-ne v0, p1, :cond_c

    return v1

    :cond_c
    aget-byte v0, v4, v0

    const/16 v3, 0x44

    if-eq v0, v3, :cond_d

    return v2

    :cond_d
    add-int/2addr p2, v6

    if-ne p2, p1, :cond_e

    return v1

    :cond_e
    aget-byte p1, v4, p2

    const/16 p2, 0x33

    if-ne p1, p2, :cond_f

    goto :goto_1

    :cond_f
    move v1, v2

    :goto_1
    return v1
.end method

.method private i(Ly0/b0;[BI)Z
    .locals 2

    .prologue
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v0

    iget v1, p0, Ly2/i;->j:I

    sub-int v1, p3, v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget v1, p0, Ly2/i;->j:I

    invoke-virtual {p1, p2, v1, v0}, Ly0/b0;->l([BII)V

    iget p1, p0, Ly2/i;->j:I

    add-int/2addr p1, v0

    iput p1, p0, Ly2/i;->j:I

    if-ne p1, p3, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private j(Ly0/b0;)V
    .locals 9

    .prologue
    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v0

    invoke-virtual {p1}, Ly0/b0;->f()I

    move-result v1

    invoke-virtual {p1}, Ly0/b0;->g()I

    move-result v2

    :goto_0
    if-ge v1, v2, :cond_9

    add-int/lit8 v3, v1, 0x1

    aget-byte v4, v0, v1

    and-int/lit16 v5, v4, 0xff

    iget v6, p0, Ly2/i;->k:I

    const/16 v7, 0x200

    if-ne v6, v7, :cond_3

    int-to-byte v6, v5

    const/4 v8, -0x1

    invoke-direct {p0, v8, v6}, Ly2/i;->l(BB)Z

    move-result v6

    if-eqz v6, :cond_3

    iget-boolean v6, p0, Ly2/i;->m:Z

    if-nez v6, :cond_0

    add-int/lit8 v6, v1, -0x1

    invoke-direct {p0, p1, v6}, Ly2/i;->h(Ly0/b0;I)Z

    move-result v6

    if-eqz v6, :cond_3

    :cond_0
    and-int/lit8 v0, v4, 0x8

    shr-int/lit8 v0, v0, 0x3

    iput v0, p0, Ly2/i;->p:I

    const/4 v0, 0x1

    and-int/lit8 v1, v4, 0x1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Ly2/i;->l:Z

    iget-boolean v0, p0, Ly2/i;->m:Z

    if-nez v0, :cond_2

    invoke-direct {p0}, Ly2/i;->r()V

    goto :goto_2

    :cond_2
    invoke-direct {p0}, Ly2/i;->t()V

    :goto_2
    invoke-virtual {p1, v3}, Ly0/b0;->U(I)V

    return-void

    :cond_3
    iget v4, p0, Ly2/i;->k:I

    or-int/2addr v5, v4

    const/16 v6, 0x149

    if-eq v5, v6, :cond_7

    const/16 v6, 0x1ff

    if-eq v5, v6, :cond_6

    const/16 v6, 0x344

    if-eq v5, v6, :cond_5

    const/16 v6, 0x433

    if-eq v5, v6, :cond_4

    const/16 v5, 0x100

    if-eq v4, v5, :cond_8

    iput v5, p0, Ly2/i;->k:I

    goto :goto_0

    :cond_4
    invoke-direct {p0}, Ly2/i;->u()V

    invoke-virtual {p1, v3}, Ly0/b0;->U(I)V

    return-void

    :cond_5
    const/16 v1, 0x400

    iput v1, p0, Ly2/i;->k:I

    goto :goto_3

    :cond_6
    iput v7, p0, Ly2/i;->k:I

    goto :goto_3

    :cond_7
    const/16 v1, 0x300

    iput v1, p0, Ly2/i;->k:I

    :cond_8
    :goto_3
    move v1, v3

    goto :goto_0

    :cond_9
    invoke-virtual {p1, v1}, Ly0/b0;->U(I)V

    return-void
.end method

.method private l(BB)Z
    .locals 0

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x8

    and-int/lit16 p2, p2, 0xff

    or-int/2addr p1, p2

    invoke-static {p1}, Ly2/i;->m(I)Z

    move-result p1

    return p1
.end method

.method public static m(I)Z
    .locals 1

    .prologue
    const v0, 0xfff6

    and-int/2addr p0, v0

    const v0, 0xfff0

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private n()V
    .locals 8

    .prologue
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ly0/a0;->p(I)V

    iget-boolean v0, p0, Ly2/i;->q:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    const/4 v2, 0x1

    add-int/2addr v0, v2

    if-eq v0, v1, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Detected audio object type: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", but assuming AAC LC."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v3, "AdtsReader"

    invoke-static {v3, v0}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v3, 0x5

    invoke-virtual {v0, v3}, Ly0/a0;->r(I)V

    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v3, 0x3

    invoke-virtual {v0, v3}, Ly0/a0;->h(I)I

    move-result v0

    iget v3, p0, Ly2/i;->o:I

    invoke-static {v1, v3, v0}, Lv1/a;->a(III)[B

    move-result-object v0

    invoke-static {v0}, Lv1/a;->e([B)Lv1/a$b;

    move-result-object v1

    new-instance v3, Landroidx/media3/common/a$b;

    invoke-direct {v3}, Landroidx/media3/common/a$b;-><init>()V

    iget-object v4, p0, Ly2/i;->f:Ljava/lang/String;

    invoke-virtual {v3, v4}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v3

    const-string v4, "audio/mp4a-latm"

    invoke-virtual {v3, v4}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v3

    iget-object v4, v1, Lv1/a$b;->c:Ljava/lang/String;

    invoke-virtual {v3, v4}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v3

    iget v4, v1, Lv1/a$b;->b:I

    invoke-virtual {v3, v4}, Landroidx/media3/common/a$b;->N(I)Landroidx/media3/common/a$b;

    move-result-object v3

    iget v1, v1, Lv1/a$b;->a:I

    invoke-virtual {v3, v1}, Landroidx/media3/common/a$b;->p0(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object v0

    iget-object v1, p0, Ly2/i;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    iget v1, p0, Ly2/i;->e:I

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->m0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    iget v1, v0, Landroidx/media3/common/a;->C:I

    int-to-long v3, v1

    const-wide/32 v5, 0x3d090000

    div-long/2addr v5, v3

    iput-wide v5, p0, Ly2/i;->r:J

    iget-object v1, p0, Ly2/i;->g:Lv1/s0;

    invoke-interface {v1, v0}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    iput-boolean v2, p0, Ly2/i;->q:Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, Ly0/a0;->r(I)V

    :goto_1
    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ly0/a0;->r(I)V

    iget-object v0, p0, Ly2/i;->b:Ly0/a0;

    const/16 v1, 0xd

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    add-int/lit8 v1, v0, -0x7

    iget-boolean v2, p0, Ly2/i;->l:Z

    if-eqz v2, :cond_2

    add-int/lit8 v1, v0, -0x9

    :cond_2
    move v7, v1

    iget-object v3, p0, Ly2/i;->g:Lv1/s0;

    iget-wide v4, p0, Ly2/i;->r:J

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Ly2/i;->v(Lv1/s0;JII)V

    return-void
.end method

.method private o()V
    .locals 9

    iget-object v0, p0, Ly2/i;->h:Lv1/s0;

    iget-object v1, p0, Ly2/i;->c:Ly0/b0;

    const/16 v2, 0xa

    invoke-interface {v0, v1, v2}, Lv1/s0;->e(Ly0/b0;I)V

    iget-object v0, p0, Ly2/i;->c:Ly0/b0;

    const/4 v1, 0x6

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    iget-object v4, p0, Ly2/i;->h:Lv1/s0;

    iget-object v0, p0, Ly2/i;->c:Ly0/b0;

    invoke-virtual {v0}, Ly0/b0;->G()I

    move-result v0

    add-int/lit8 v8, v0, 0xa

    const-wide/16 v5, 0x0

    const/16 v7, 0xa

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Ly2/i;->v(Lv1/s0;JII)V

    return-void
.end method

.method private p(Ly0/b0;)V
    .locals 7

    .prologue
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v0

    iget v1, p0, Ly2/i;->s:I

    iget v2, p0, Ly2/i;->j:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, p0, Ly2/i;->u:Lv1/s0;

    invoke-interface {v1, p1, v0}, Lv1/s0;->e(Ly0/b0;I)V

    iget p1, p0, Ly2/i;->j:I

    add-int/2addr p1, v0

    iput p1, p0, Ly2/i;->j:I

    iget v0, p0, Ly2/i;->s:I

    if-ne p1, v0, :cond_1

    iget-wide v0, p0, Ly2/i;->t:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ly0/a;->g(Z)V

    iget-object v0, p0, Ly2/i;->u:Lv1/s0;

    iget-wide v1, p0, Ly2/i;->t:J

    iget v4, p0, Ly2/i;->s:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x1

    invoke-interface/range {v0 .. v6}, Lv1/s0;->a(JIIILv1/s0$a;)V

    iget-wide v0, p0, Ly2/i;->t:J

    iget-wide v2, p0, Ly2/i;->v:J

    add-long/2addr v0, v2

    iput-wide v0, p0, Ly2/i;->t:J

    invoke-direct {p0}, Ly2/i;->s()V

    :cond_1
    return-void
.end method

.method private q()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Ly2/i;->m:Z

    invoke-direct {p0}, Ly2/i;->s()V

    return-void
.end method

.method private r()V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ly2/i;->i:I

    const/4 v0, 0x0

    iput v0, p0, Ly2/i;->j:I

    return-void
.end method

.method private s()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ly2/i;->i:I

    iput v0, p0, Ly2/i;->j:I

    const/16 v0, 0x100

    iput v0, p0, Ly2/i;->k:I

    return-void
.end method

.method private t()V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Ly2/i;->i:I

    const/4 v0, 0x0

    iput v0, p0, Ly2/i;->j:I

    return-void
.end method

.method private u()V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Ly2/i;->i:I

    sget-object v0, Ly2/i;->w:[B

    array-length v0, v0

    iput v0, p0, Ly2/i;->j:I

    const/4 v0, 0x0

    iput v0, p0, Ly2/i;->s:I

    iget-object v1, p0, Ly2/i;->c:Ly0/b0;

    invoke-virtual {v1, v0}, Ly0/b0;->U(I)V

    return-void
.end method

.method private v(Lv1/s0;JII)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Ly2/i;->i:I

    iput p4, p0, Ly2/i;->j:I

    iput-object p1, p0, Ly2/i;->u:Lv1/s0;

    iput-wide p2, p0, Ly2/i;->v:J

    iput p5, p0, Ly2/i;->s:I

    return-void
.end method

.method private w(Ly0/b0;[BI)Z
    .locals 2

    .prologue
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v0

    const/4 v1, 0x0

    if-ge v0, p3, :cond_0

    return v1

    :cond_0
    invoke-virtual {p1, p2, v1, p3}, Ly0/b0;->l([BII)V

    const/4 p1, 0x1

    return p1
.end method


# virtual methods
.method public a(Ly0/b0;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ly2/i;->b()V

    :cond_0
    :goto_0
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v0

    if-lez v0, :cond_7

    iget v0, p0, Ly2/i;->i:I

    if-eqz v0, :cond_6

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5

    const/4 v1, 0x2

    if-eq v0, v1, :cond_4

    const/4 v1, 0x3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x4

    if-ne v0, v1, :cond_1

    invoke-direct {p0, p1}, Ly2/i;->p(Ly0/b0;)V

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_2
    iget-boolean v0, p0, Ly2/i;->l:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x7

    goto :goto_1

    :cond_3
    const/4 v0, 0x5

    :goto_1
    iget-object v1, p0, Ly2/i;->b:Ly0/a0;

    iget-object v1, v1, Ly0/a0;->a:[B

    invoke-direct {p0, p1, v1, v0}, Ly2/i;->i(Ly0/b0;[BI)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Ly2/i;->n()V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Ly2/i;->c:Ly0/b0;

    invoke-virtual {v0}, Ly0/b0;->e()[B

    move-result-object v0

    const/16 v1, 0xa

    invoke-direct {p0, p1, v0, v1}, Ly2/i;->i(Ly0/b0;[BI)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Ly2/i;->o()V

    goto :goto_0

    :cond_5
    invoke-direct {p0, p1}, Ly2/i;->g(Ly0/b0;)V

    goto :goto_0

    :cond_6
    invoke-direct {p0, p1}, Ly2/i;->j(Ly0/b0;)V

    goto :goto_0

    :cond_7
    return-void
.end method

.method public c()V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ly2/i;->t:J

    invoke-direct {p0}, Ly2/i;->q()V

    return-void
.end method

.method public d(Lv1/t;Ly2/k0$d;)V
    .locals 2

    .prologue
    invoke-virtual {p2}, Ly2/k0$d;->a()V

    invoke-virtual {p2}, Ly2/k0$d;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ly2/i;->f:Ljava/lang/String;

    invoke-virtual {p2}, Ly2/k0$d;->c()I

    move-result v0

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Lv1/t;->d(II)Lv1/s0;

    move-result-object v0

    iput-object v0, p0, Ly2/i;->g:Lv1/s0;

    iput-object v0, p0, Ly2/i;->u:Lv1/s0;

    iget-boolean v0, p0, Ly2/i;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Ly2/k0$d;->a()V

    invoke-virtual {p2}, Ly2/k0$d;->c()I

    move-result v0

    const/4 v1, 0x5

    invoke-interface {p1, v0, v1}, Lv1/t;->d(II)Lv1/s0;

    move-result-object p1

    iput-object p1, p0, Ly2/i;->h:Lv1/s0;

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {p2}, Ly2/k0$d;->b()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p2

    const-string v0, "application/id3"

    invoke-virtual {p2, v0}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p2

    invoke-interface {p1, p2}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lv1/n;

    invoke-direct {p1}, Lv1/n;-><init>()V

    iput-object p1, p0, Ly2/i;->h:Lv1/s0;

    :goto_0
    return-void
.end method

.method public e(Z)V
    .locals 0

    return-void
.end method

.method public f(JI)V
    .locals 0

    iput-wide p1, p0, Ly2/i;->t:J

    return-void
.end method

.method public k()J
    .locals 2

    iget-wide v0, p0, Ly2/i;->r:J

    return-wide v0
.end method
