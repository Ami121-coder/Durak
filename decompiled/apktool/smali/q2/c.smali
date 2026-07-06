.class public final Lq2/c;
.super Lq2/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq2/c$b;,
        Lq2/c$c;,
        Lq2/c$a;
    }
.end annotation


# instance fields
.field private final h:Ly0/b0;

.field private final i:Ly0/a0;

.field private j:I

.field private final k:Z

.field private final l:I

.field private final m:[Lq2/c$b;

.field private n:Lq2/c$b;

.field private o:Ljava/util/List;

.field private p:Ljava/util/List;

.field private q:Lq2/c$c;

.field private r:I


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 3

    .prologue
    invoke-direct {p0}, Lq2/e;-><init>()V

    new-instance v0, Ly0/b0;

    invoke-direct {v0}, Ly0/b0;-><init>()V

    iput-object v0, p0, Lq2/c;->h:Ly0/b0;

    new-instance v0, Ly0/a0;

    invoke-direct {v0}, Ly0/a0;-><init>()V

    iput-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v0, -0x1

    iput v0, p0, Lq2/c;->j:I

    const/4 v1, 0x1

    if-ne p1, v0, :cond_0

    move p1, v1

    :cond_0
    iput p1, p0, Lq2/c;->l:I

    const/4 p1, 0x0

    if-eqz p2, :cond_1

    invoke-static {p2}, Ly0/e;->f(Ljava/util/List;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_0

    :cond_1
    move v1, p1

    :goto_0
    iput-boolean v1, p0, Lq2/c;->k:Z

    const/16 p2, 0x8

    new-array v0, p2, [Lq2/c$b;

    iput-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    move v0, p1

    :goto_1
    if-ge v0, p2, :cond_2

    iget-object v1, p0, Lq2/c;->m:[Lq2/c$b;

    new-instance v2, Lq2/c$b;

    invoke-direct {v2}, Lq2/c$b;-><init>()V

    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    iget-object p2, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object p1, p2, p1

    iput-object p1, p0, Lq2/c;->n:Lq2/c$b;

    return-void
.end method

.method private A(I)V
    .locals 2

    .prologue
    const/16 v0, 0xa0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x33c4

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid G3 character: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Cea708Decoder"

    invoke-static {v0, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x5f

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    :goto_0
    return-void
.end method

.method private B()V
    .locals 10

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v4

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v5

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0}, Ly0/a0;->g()Z

    move-result v6

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0}, Ly0/a0;->g()Z

    move-result v7

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v8

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v9

    iget-object v2, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual/range {v2 .. v9}, Lq2/c$b;->m(IIIZZII)V

    return-void
.end method

.method private C()V
    .locals 6

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    iget-object v2, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v2, v1}, Ly0/a0;->h(I)I

    move-result v2

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4, v1}, Ly0/a0;->h(I)I

    move-result v4

    invoke-static {v2, v3, v4, v0}, Lq2/c$b;->h(IIII)I

    move-result v0

    iget-object v2, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v2, v1}, Ly0/a0;->h(I)I

    move-result v2

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4, v1}, Ly0/a0;->h(I)I

    move-result v4

    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v5, v1}, Ly0/a0;->h(I)I

    move-result v5

    invoke-static {v3, v4, v5, v2}, Lq2/c$b;->h(IIII)I

    move-result v2

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->r(I)V

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4, v1}, Ly0/a0;->h(I)I

    move-result v4

    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v5, v1}, Ly0/a0;->h(I)I

    move-result v1

    invoke-static {v3, v4, v1}, Lq2/c$b;->g(III)I

    move-result v1

    iget-object v3, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {v3, v0, v2, v1}, Lq2/c$b;->n(III)V

    return-void
.end method

.method private D()V
    .locals 3

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ly0/a0;->r(I)V

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Ly0/a0;->r(I)V

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v2, 0x6

    invoke-virtual {v1, v2}, Ly0/a0;->h(I)I

    move-result v1

    iget-object v2, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {v2, v0, v1}, Lq2/c$b;->o(II)V

    return-void
.end method

.method private E()V
    .locals 13

    .prologue
    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    iget-object v2, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v2, v1}, Ly0/a0;->h(I)I

    move-result v2

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4, v1}, Ly0/a0;->h(I)I

    move-result v4

    invoke-static {v2, v3, v4, v0}, Lq2/c$b;->h(IIII)I

    move-result v6

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v0

    iget-object v2, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v2, v1}, Ly0/a0;->h(I)I

    move-result v2

    iget-object v3, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v3, v1}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4, v1}, Ly0/a0;->h(I)I

    move-result v4

    invoke-static {v2, v3, v4}, Lq2/c$b;->g(III)I

    move-result v7

    iget-object v2, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v2}, Ly0/a0;->g()Z

    move-result v2

    if-eqz v2, :cond_0

    or-int/lit8 v0, v0, 0x4

    :cond_0
    move v9, v0

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0}, Ly0/a0;->g()Z

    move-result v8

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v10

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v11

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v1}, Ly0/a0;->h(I)I

    move-result v12

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Ly0/a0;->r(I)V

    iget-object v5, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual/range {v5 .. v12}, Lq2/c$b;->q(IIZIIII)V

    return-void
.end method

.method private F()V
    .locals 12

    .prologue
    iget-object v0, p0, Lq2/c;->q:Lq2/c$c;

    iget v1, v0, Lq2/c$c;->d:I

    iget v0, v0, Lq2/c$c;->b:I

    const/4 v2, 0x2

    mul-int/2addr v0, v2

    const/4 v3, 0x1

    sub-int/2addr v0, v3

    const-string v4, "Cea708Decoder"

    if-eq v1, v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "DtvCcPacket ended prematurely; size is "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lq2/c;->q:Lq2/c$c;

    iget v1, v1, Lq2/c$c;->b:I

    mul-int/2addr v1, v2

    sub-int/2addr v1, v3

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", but current index is "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lq2/c;->q:Lq2/c$c;

    iget v1, v1, Lq2/c$c;->d:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " (sequence number "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lq2/c;->q:Lq2/c$c;

    iget v1, v1, Lq2/c$c;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ");"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Ly0/n;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    iget-object v1, p0, Lq2/c;->q:Lq2/c$c;

    iget-object v5, v1, Lq2/c$c;->c:[B

    iget v1, v1, Lq2/c$c;->d:I

    invoke-virtual {v0, v5, v1}, Ly0/a0;->o([BI)V

    const/4 v0, 0x0

    :cond_1
    :goto_0
    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v1}, Ly0/a0;->b()I

    move-result v1

    if-lez v1, :cond_e

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v5, 0x3

    invoke-virtual {v1, v5}, Ly0/a0;->h(I)I

    move-result v1

    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    const/4 v6, 0x5

    invoke-virtual {v5, v6}, Ly0/a0;->h(I)I

    move-result v5

    const/4 v6, 0x7

    if-ne v1, v6, :cond_2

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v1, v2}, Ly0/a0;->r(I)V

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v7, 0x6

    invoke-virtual {v1, v7}, Ly0/a0;->h(I)I

    move-result v1

    if-ge v1, v6, :cond_2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Invalid extended service number: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    if-nez v5, :cond_3

    if-eqz v1, :cond_e

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "serviceNumber is non-zero ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") when blockSize is 0"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_3
    iget v6, p0, Lq2/c;->l:I

    if-eq v1, v6, :cond_4

    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v1, v5}, Ly0/a0;->s(I)V

    goto :goto_0

    :cond_4
    iget-object v1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v1}, Ly0/a0;->e()I

    move-result v1

    mul-int/lit8 v5, v5, 0x8

    add-int/2addr v1, v5

    :goto_1
    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v5}, Ly0/a0;->e()I

    move-result v5

    if-ge v5, v1, :cond_1

    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    const/16 v6, 0x8

    invoke-virtual {v5, v6}, Ly0/a0;->h(I)I

    move-result v5

    const/16 v7, 0x10

    const/16 v8, 0xff

    const/16 v9, 0x9f

    const/16 v10, 0x7f

    const/16 v11, 0x1f

    if-eq v5, v7, :cond_9

    if-gt v5, v11, :cond_5

    invoke-direct {p0, v5}, Lq2/c;->s(I)V

    goto :goto_1

    :cond_5
    if-gt v5, v10, :cond_6

    invoke-direct {p0, v5}, Lq2/c;->x(I)V

    :goto_2
    move v0, v3

    goto :goto_1

    :cond_6
    if-gt v5, v9, :cond_7

    invoke-direct {p0, v5}, Lq2/c;->t(I)V

    goto :goto_2

    :cond_7
    if-gt v5, v8, :cond_8

    invoke-direct {p0, v5}, Lq2/c;->y(I)V

    goto :goto_2

    :cond_8
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Invalid base command: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_9
    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v5, v6}, Ly0/a0;->h(I)I

    move-result v5

    if-gt v5, v11, :cond_a

    invoke-direct {p0, v5}, Lq2/c;->u(I)V

    goto :goto_1

    :cond_a
    if-gt v5, v10, :cond_b

    invoke-direct {p0, v5}, Lq2/c;->z(I)V

    goto :goto_2

    :cond_b
    if-gt v5, v9, :cond_c

    invoke-direct {p0, v5}, Lq2/c;->v(I)V

    goto :goto_1

    :cond_c
    if-gt v5, v8, :cond_d

    invoke-direct {p0, v5}, Lq2/c;->A(I)V

    goto :goto_2

    :cond_d
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Invalid extended command: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_e
    :goto_3
    if-eqz v0, :cond_f

    invoke-direct {p0}, Lq2/c;->r()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lq2/c;->o:Ljava/util/List;

    :cond_f
    return-void
.end method

.method private G()V
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    const/16 v1, 0x8

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Lq2/c$b;->l()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method private q()V
    .locals 1

    .prologue
    iget-object v0, p0, Lq2/c;->q:Lq2/c$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lq2/c;->F()V

    const/4 v0, 0x0

    iput-object v0, p0, Lq2/c;->q:Lq2/c$c;

    return-void
.end method

.method private r()Ljava/util/List;
    .locals 4

    .prologue
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    const/16 v3, 0x8

    if-ge v2, v3, :cond_1

    iget-object v3, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Lq2/c$b;->j()Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Lq2/c$b;->k()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Lq2/c$b;->c()Lq2/c$a;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-static {}, Lq2/c$a;->b()Ljava/util/Comparator;

    move-result-object v2

    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq2/c$a;

    iget-object v3, v3, Lq2/c$a;->a:Lx0/a;

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private s(I)V
    .locals 4

    .prologue
    if-eqz p1, :cond_4

    const/4 v0, 0x3

    if-eq p1, v0, :cond_3

    const/16 v0, 0x8

    if-eq p1, v0, :cond_2

    packed-switch p1, :pswitch_data_0

    const/16 v1, 0x11

    const-string v2, "Cea708Decoder"

    if-lt p1, v1, :cond_0

    const/16 v1, 0x17

    if-gt p1, v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Currently unsupported COMMAND_EXT1 Command: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_0
    const/16 v0, 0x18

    if-lt p1, v0, :cond_1

    const/16 v0, 0x1f

    if-gt p1, v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Currently unsupported COMMAND_P16 Command: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x10

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid C0 command: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0xa

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :pswitch_1
    invoke-direct {p0}, Lq2/c;->G()V

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1}, Lq2/c$b;->b()V

    goto :goto_0

    :cond_3
    invoke-direct {p0}, Lq2/c;->r()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lq2/c;->o:Ljava/util/List;

    :cond_4
    :goto_0
    :pswitch_2
    return-void

    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method private t(I)V
    .locals 4

    .prologue
    const/16 v0, 0x10

    const/16 v1, 0x8

    const/4 v2, 0x1

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid C1 command: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Cea708Decoder"

    invoke-static {v0, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_5

    :pswitch_1
    add-int/lit16 p1, p1, -0x98

    invoke-direct {p0, p1}, Lq2/c;->w(I)V

    iget v0, p0, Lq2/c;->r:I

    if-eq v0, p1, :cond_9

    iput p1, p0, Lq2/c;->r:I

    iget-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object p1, v0, p1

    iput-object p1, p0, Lq2/c;->n:Lq2/c$b;

    goto/16 :goto_5

    :pswitch_2
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1}, Lq2/c$b;->i()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x20

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto/16 :goto_5

    :cond_0
    invoke-direct {p0}, Lq2/c;->E()V

    goto/16 :goto_5

    :pswitch_3
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1}, Lq2/c$b;->i()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto/16 :goto_5

    :cond_1
    invoke-direct {p0}, Lq2/c;->D()V

    goto/16 :goto_5

    :pswitch_4
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1}, Lq2/c$b;->i()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x18

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto/16 :goto_5

    :cond_2
    invoke-direct {p0}, Lq2/c;->C()V

    goto/16 :goto_5

    :pswitch_5
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1}, Lq2/c$b;->i()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto/16 :goto_5

    :cond_3
    invoke-direct {p0}, Lq2/c;->B()V

    goto/16 :goto_5

    :pswitch_6
    invoke-direct {p0}, Lq2/c;->G()V

    goto/16 :goto_5

    :pswitch_7
    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1, v1}, Ly0/a0;->r(I)V

    goto/16 :goto_5

    :goto_0
    :pswitch_8
    if-gt v2, v1, :cond_9

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1}, Ly0/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Lq2/c;->m:[Lq2/c$b;

    rsub-int/lit8 v0, v2, 0x8

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lq2/c$b;->l()V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :pswitch_9
    move p1, v2

    :goto_1
    if-gt p1, v1, :cond_9

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0}, Ly0/a0;->g()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    rsub-int/lit8 v3, p1, 0x8

    aget-object v0, v0, v3

    invoke-virtual {v0}, Lq2/c$b;->k()Z

    move-result v3

    xor-int/2addr v3, v2

    invoke-virtual {v0, v3}, Lq2/c$b;->p(Z)V

    :cond_5
    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :goto_2
    :pswitch_a
    if-gt v2, v1, :cond_9

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1}, Ly0/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Lq2/c;->m:[Lq2/c$b;

    rsub-int/lit8 v0, v2, 0x8

    aget-object p1, p1, v0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lq2/c$b;->p(Z)V

    :cond_6
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :pswitch_b
    move p1, v2

    :goto_3
    if-gt p1, v1, :cond_9

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0}, Ly0/a0;->g()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    rsub-int/lit8 v3, p1, 0x8

    aget-object v0, v0, v3

    invoke-virtual {v0, v2}, Lq2/c$b;->p(Z)V

    :cond_7
    add-int/lit8 p1, p1, 0x1

    goto :goto_3

    :goto_4
    :pswitch_c
    if-gt v2, v1, :cond_9

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1}, Ly0/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lq2/c;->m:[Lq2/c$b;

    rsub-int/lit8 v0, v2, 0x8

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lq2/c$b;->e()V

    :cond_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :pswitch_d
    add-int/lit8 p1, p1, -0x80

    iget v0, p0, Lq2/c;->r:I

    if-eq v0, p1, :cond_9

    iput p1, p0, Lq2/c;->r:I

    iget-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object p1, v0, p1

    iput-object p1, p0, Lq2/c;->n:Lq2/c$b;

    :cond_9
    :goto_5
    :pswitch_e
    return-void

    :pswitch_data_0
    .packed-switch 0x80
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_e
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method private u(I)V
    .locals 1

    .prologue
    const/4 v0, 0x7

    if-gt p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/16 v0, 0xf

    if-gt p1, v0, :cond_1

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_1
    const/16 v0, 0x17

    if-gt p1, v0, :cond_2

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x10

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_2
    const/16 v0, 0x1f

    if-gt p1, v0, :cond_3

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x18

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    :cond_3
    :goto_0
    return-void
.end method

.method private v(I)V
    .locals 1

    .prologue
    const/16 v0, 0x87

    if-gt p1, v0, :cond_0

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x20

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_0
    const/16 v0, 0x8f

    if-gt p1, v0, :cond_1

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/16 v0, 0x28

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_1
    const/16 v0, 0x9f

    if-gt p1, v0, :cond_2

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v0, 0x6

    invoke-virtual {p1, v0}, Ly0/a0;->h(I)I

    move-result p1

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    mul-int/lit8 p1, p1, 0x8

    invoke-virtual {v0, p1}, Ly0/a0;->r(I)V

    :cond_2
    :goto_0
    return-void
.end method

.method private w(I)V
    .locals 11

    iget-object v0, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v1, v0, p1

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1}, Ly0/a0;->g()Z

    move-result v2

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {p1, v0}, Ly0/a0;->r(I)V

    iget-object p1, p0, Lq2/c;->i:Ly0/a0;

    const/4 v3, 0x3

    invoke-virtual {p1, v3}, Ly0/a0;->h(I)I

    move-result p1

    iget-object v4, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v4}, Ly0/a0;->g()Z

    move-result v4

    iget-object v5, p0, Lq2/c;->i:Ly0/a0;

    const/4 v6, 0x7

    invoke-virtual {v5, v6}, Ly0/a0;->h(I)I

    move-result v5

    iget-object v6, p0, Lq2/c;->i:Ly0/a0;

    const/16 v7, 0x8

    invoke-virtual {v6, v7}, Ly0/a0;->h(I)I

    move-result v6

    iget-object v7, p0, Lq2/c;->i:Ly0/a0;

    const/4 v8, 0x4

    invoke-virtual {v7, v8}, Ly0/a0;->h(I)I

    move-result v9

    iget-object v7, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v7, v8}, Ly0/a0;->h(I)I

    move-result v7

    iget-object v8, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v8, v0}, Ly0/a0;->r(I)V

    iget-object v8, p0, Lq2/c;->i:Ly0/a0;

    const/4 v10, 0x6

    invoke-virtual {v8, v10}, Ly0/a0;->r(I)V

    iget-object v8, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v8, v0}, Ly0/a0;->r(I)V

    iget-object v0, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v0, v3}, Ly0/a0;->h(I)I

    move-result v0

    iget-object v8, p0, Lq2/c;->i:Ly0/a0;

    invoke-virtual {v8, v3}, Ly0/a0;->h(I)I

    move-result v10

    move v3, p1

    move v8, v9

    move v9, v0

    invoke-virtual/range {v1 .. v10}, Lq2/c$b;->f(ZIZIIIIII)V

    return-void
.end method

.method private x(I)V
    .locals 1

    .prologue
    const/16 v0, 0x7f

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x266b

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lq2/c;->n:Lq2/c$b;

    and-int/lit16 p1, p1, 0xff

    int-to-char p1, p1

    invoke-virtual {v0, p1}, Lq2/c$b;->a(C)V

    :goto_0
    return-void
.end method

.method private y(I)V
    .locals 1

    iget-object v0, p0, Lq2/c;->n:Lq2/c$b;

    and-int/lit16 p1, p1, 0xff

    int-to-char p1, p1

    invoke-virtual {v0, p1}, Lq2/c$b;->a(C)V

    return-void
.end method

.method private z(I)V
    .locals 2

    .prologue
    const/16 v0, 0x20

    if-eq p1, v0, :cond_9

    const/16 v0, 0x21

    if-eq p1, v0, :cond_8

    const/16 v0, 0x25

    if-eq p1, v0, :cond_7

    const/16 v0, 0x2a

    if-eq p1, v0, :cond_6

    const/16 v0, 0x2c

    if-eq p1, v0, :cond_5

    const/16 v0, 0x3f

    if-eq p1, v0, :cond_4

    const/16 v0, 0x39

    if-eq p1, v0, :cond_3

    const/16 v0, 0x3a

    if-eq p1, v0, :cond_2

    const/16 v0, 0x3c

    if-eq p1, v0, :cond_1

    const/16 v0, 0x3d

    if-eq p1, v0, :cond_0

    packed-switch p1, :pswitch_data_0

    packed-switch p1, :pswitch_data_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid G2 character: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Cea708Decoder"

    invoke-static {v0, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x250c

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_1
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2518

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_2
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2500

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_3
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2514

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_4
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2510

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_5
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2502

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_6
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x215e

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_7
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x215d

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_8
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x215c

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_9
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x215b

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_a
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2022

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_b
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x201d

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_c
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x201c

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto/16 :goto_0

    :pswitch_d
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2019

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :pswitch_e
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2018

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :pswitch_f
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2588

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2120

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x153

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x161

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_3
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2122

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_4
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x178

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_5
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x152

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_6
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x160

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_7
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0x2026

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_8
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    const/16 v0, 0xa0

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    goto :goto_0

    :cond_9
    iget-object p1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-virtual {p1, v0}, Lq2/c$b;->a(C)V

    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x76
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public bridge synthetic b(J)V
    .locals 0

    invoke-super {p0, p1, p2}, Lq2/e;->b(J)V

    return-void
.end method

.method public flush()V
    .locals 3

    invoke-super {p0}, Lq2/e;->flush()V

    const/4 v0, 0x0

    iput-object v0, p0, Lq2/c;->o:Ljava/util/List;

    iput-object v0, p0, Lq2/c;->p:Ljava/util/List;

    const/4 v1, 0x0

    iput v1, p0, Lq2/c;->r:I

    iget-object v2, p0, Lq2/c;->m:[Lq2/c$b;

    aget-object v1, v2, v1

    iput-object v1, p0, Lq2/c;->n:Lq2/c$b;

    invoke-direct {p0}, Lq2/c;->G()V

    iput-object v0, p0, Lq2/c;->q:Lq2/c$c;

    return-void
.end method

.method protected g()Lp2/k;
    .locals 2

    iget-object v0, p0, Lq2/c;->o:Ljava/util/List;

    iput-object v0, p0, Lq2/c;->p:Ljava/util/List;

    new-instance v1, Lq2/f;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-direct {v1, v0}, Lq2/f;-><init>(Ljava/util/List;)V

    return-object v1
.end method

.method protected h(Lp2/o;)V
    .locals 8

    .prologue
    iget-object p1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    iget-object v1, p0, Lq2/c;->h:Ly0/b0;

    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result p1

    invoke-virtual {v1, v0, p1}, Ly0/b0;->S([BI)V

    :cond_0
    :goto_0
    iget-object p1, p0, Lq2/c;->h:Ly0/b0;

    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result p1

    const/4 v0, 0x3

    if-lt p1, v0, :cond_9

    iget-object p1, p0, Lq2/c;->h:Ly0/b0;

    invoke-virtual {p1}, Ly0/b0;->H()I

    move-result p1

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x4

    and-int/2addr p1, v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne p1, v2, :cond_1

    move p1, v4

    goto :goto_1

    :cond_1
    move p1, v3

    :goto_1
    iget-object v5, p0, Lq2/c;->h:Ly0/b0;

    invoke-virtual {v5}, Ly0/b0;->H()I

    move-result v5

    int-to-byte v5, v5

    iget-object v6, p0, Lq2/c;->h:Ly0/b0;

    invoke-virtual {v6}, Ly0/b0;->H()I

    move-result v6

    int-to-byte v6, v6

    const/4 v7, 0x2

    if-eq v1, v7, :cond_2

    if-eq v1, v0, :cond_2

    goto :goto_0

    :cond_2
    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    const-string p1, "Cea708Decoder"

    if-ne v1, v0, :cond_6

    invoke-direct {p0}, Lq2/c;->q()V

    and-int/lit16 v0, v5, 0xc0

    shr-int/lit8 v0, v0, 0x6

    iget v1, p0, Lq2/c;->j:I

    const/4 v3, -0x1

    if-eq v1, v3, :cond_4

    add-int/lit8 v1, v1, 0x1

    rem-int/2addr v1, v2

    if-eq v0, v1, :cond_4

    invoke-direct {p0}, Lq2/c;->G()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Sequence number discontinuity. previous="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lq2/c;->j:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " current="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iput v0, p0, Lq2/c;->j:I

    and-int/lit8 p1, v5, 0x3f

    if-nez p1, :cond_5

    const/16 p1, 0x40

    :cond_5
    new-instance v1, Lq2/c$c;

    invoke-direct {v1, v0, p1}, Lq2/c$c;-><init>(II)V

    iput-object v1, p0, Lq2/c;->q:Lq2/c$c;

    iget-object p1, v1, Lq2/c$c;->c:[B

    iget v0, v1, Lq2/c$c;->d:I

    add-int/lit8 v2, v0, 0x1

    iput v2, v1, Lq2/c$c;->d:I

    aput-byte v6, p1, v0

    goto :goto_2

    :cond_6
    if-ne v1, v7, :cond_7

    move v3, v4

    :cond_7
    invoke-static {v3}, Ly0/a;->a(Z)V

    iget-object v0, p0, Lq2/c;->q:Lq2/c$c;

    if-nez v0, :cond_8

    const-string v0, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START"

    invoke-static {p1, v0}, Ly0/n;->c(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_8
    iget-object p1, v0, Lq2/c$c;->c:[B

    iget v1, v0, Lq2/c$c;->d:I

    add-int/lit8 v2, v1, 0x1

    iput v2, v0, Lq2/c$c;->d:I

    aput-byte v5, p1, v1

    add-int/2addr v1, v7

    iput v1, v0, Lq2/c$c;->d:I

    aput-byte v6, p1, v2

    :goto_2
    iget-object p1, p0, Lq2/c;->q:Lq2/c$c;

    iget v0, p1, Lq2/c$c;->d:I

    iget p1, p1, Lq2/c$c;->b:I

    mul-int/2addr p1, v7

    sub-int/2addr p1, v4

    if-ne v0, p1, :cond_0

    invoke-direct {p0}, Lq2/c;->q()V

    goto/16 :goto_0

    :cond_9
    return-void
.end method

.method public bridge synthetic i()Lp2/o;
    .locals 1

    invoke-super {p0}, Lq2/e;->i()Lp2/o;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic j()Lp2/p;
    .locals 1

    invoke-super {p0}, Lq2/e;->j()Lp2/p;

    move-result-object v0

    return-object v0
.end method

.method protected m()Z
    .locals 2

    .prologue
    iget-object v0, p0, Lq2/c;->o:Ljava/util/List;

    iget-object v1, p0, Lq2/c;->p:Ljava/util/List;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public bridge synthetic n(Lp2/o;)V
    .locals 0

    invoke-super {p0, p1}, Lq2/e;->n(Lp2/o;)V

    return-void
.end method

.method public bridge synthetic release()V
    .locals 0

    invoke-super {p0}, Lq2/e;->release()V

    return-void
.end method
