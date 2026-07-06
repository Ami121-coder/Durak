.class abstract Ly2/v;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/v$b;,
        Ly2/v$c;
    }
.end annotation


# direct methods
.method private static a(I)I
    .locals 2

    .prologue
    if-eqz p0, :cond_3

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_1

    const/4 v0, 0x4

    if-ne p0, v0, :cond_0

    const/16 p0, 0x1000

    return p0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unsupported coreSbrFrameLengthIndex "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_1
    const/16 p0, 0x800

    return p0

    :cond_2
    const/16 p0, 0x400

    return p0

    :cond_3
    const/16 p0, 0x300

    return p0
.end method

.method private static b(I)D
    .locals 2

    .prologue
    sparse-switch p0, :sswitch_data_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unsupported sampling rate "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :sswitch_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    return-wide v0

    :sswitch_1
    const-wide/high16 v0, 0x3ff8000000000000L    # 1.5

    return-wide v0

    :sswitch_2
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    return-wide v0

    :sswitch_3
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    return-wide v0

    nop

    :sswitch_data_0
    .sparse-switch
        0x396c -> :sswitch_3
        0x3e80 -> :sswitch_3
        0x5622 -> :sswitch_2
        0x5dc0 -> :sswitch_2
        0x72d8 -> :sswitch_1
        0x7d00 -> :sswitch_1
        0xac44 -> :sswitch_0
        0xbb80 -> :sswitch_0
        0xe5b0 -> :sswitch_1
        0xfa00 -> :sswitch_1
        0x15888 -> :sswitch_0
        0x17700 -> :sswitch_0
    .end sparse-switch
.end method

.method private static c(I)I
    .locals 2

    .prologue
    packed-switch p0, :pswitch_data_0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unsupported sampling rate index "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :pswitch_1
    const/16 p0, 0x2580

    return p0

    :pswitch_2
    const/16 p0, 0x3200

    return p0

    :pswitch_3
    const/16 p0, 0x3840

    return p0

    :pswitch_4
    const/16 p0, 0x42b3

    return p0

    :pswitch_5
    const/16 p0, 0x4b00

    return p0

    :pswitch_6
    const/16 p0, 0x4e20

    return p0

    :pswitch_7
    const/16 p0, 0x6400

    return p0

    :pswitch_8
    const/16 p0, 0x7080

    return p0

    :pswitch_9
    const p0, 0x8566

    return p0

    :pswitch_a
    const p0, 0x9600

    return p0

    :pswitch_b
    const p0, 0x9c40

    return p0

    :pswitch_c
    const p0, 0xc800

    return p0

    :pswitch_d
    const p0, 0xe100

    return p0

    :pswitch_e
    const/16 p0, 0x1cb6

    return p0

    :pswitch_f
    const/16 p0, 0x1f40

    return p0

    :pswitch_10
    const/16 p0, 0x2b11

    return p0

    :pswitch_11
    const/16 p0, 0x2ee0

    return p0

    :pswitch_12
    const/16 p0, 0x3e80

    return p0

    :pswitch_13
    const/16 p0, 0x5622

    return p0

    :pswitch_14
    const/16 p0, 0x5dc0

    return p0

    :pswitch_15
    const/16 p0, 0x7d00

    return p0

    :pswitch_16
    const p0, 0xac44

    return p0

    :pswitch_17
    const p0, 0xbb80

    return p0

    :pswitch_18
    const p0, 0xfa00

    return p0

    :pswitch_19
    const p0, 0x15888

    return p0

    :pswitch_1a
    const p0, 0x17700

    return p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_0
        :pswitch_0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static d(I)I
    .locals 2

    .prologue
    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    const/4 v1, 0x3

    if-eq p0, v1, :cond_1

    const/4 v1, 0x4

    if-ne p0, v1, :cond_0

    return v0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unsupported coreSbrFrameLengthIndex "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_1
    return v1

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static e(I)Z
    .locals 1

    .prologue
    const v0, 0xffffff

    and-int/2addr p0, v0

    const v0, 0xc001a5

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static f(Ly0/a0;)I
    .locals 1

    .prologue
    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    const/16 v0, 0xd

    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static g(Ly0/a0;Ly2/v$b;)Z
    .locals 7

    .prologue
    invoke-virtual {p0}, Ly0/a0;->d()I

    const/4 v0, 0x3

    const/16 v1, 0x8

    invoke-static {p0, v0, v1, v1}, Ly2/v;->k(Ly0/a0;III)I

    move-result v0

    iput v0, p1, Ly2/v$b;->a:I

    const/4 v2, 0x0

    const/4 v3, -0x1

    if-ne v0, v3, :cond_0

    return v2

    :cond_0
    const/16 v0, 0x20

    const/4 v4, 0x2

    invoke-static {p0, v4, v1, v0}, Ly2/v;->l(Ly0/a0;III)J

    move-result-wide v0

    iput-wide v0, p1, Ly2/v$b;->b:J

    const-wide/16 v5, -0x1

    cmp-long v5, v0, v5

    if-nez v5, :cond_1

    return v2

    :cond_1
    const-wide/16 v5, 0x10

    cmp-long v5, v0, v5

    if-gtz v5, :cond_7

    const-wide/16 v5, 0x0

    cmp-long v0, v0, v5

    const/4 v1, 0x1

    if-nez v0, :cond_5

    iget v0, p1, Ly2/v$b;->a:I

    const/4 v5, 0x0

    if-eq v0, v1, :cond_4

    if-eq v0, v4, :cond_3

    const/16 v4, 0x11

    if-eq v0, v4, :cond_2

    goto :goto_0

    :cond_2
    const-string p0, "AudioTruncation packet with invalid packet label 0"

    invoke-static {p0, v5}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_3
    const-string p0, "Mpegh3daFrame packet with invalid packet label 0"

    invoke-static {p0, v5}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_4
    const-string p0, "Mpegh3daConfig packet with invalid packet label 0"

    invoke-static {p0, v5}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_5
    :goto_0
    const/16 v0, 0xb

    const/16 v4, 0x18

    invoke-static {p0, v0, v4, v4}, Ly2/v;->k(Ly0/a0;III)I

    move-result p0

    iput p0, p1, Ly2/v$b;->c:I

    if-eq p0, v3, :cond_6

    move v2, v1

    :cond_6
    return v2

    :cond_7
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Contains sub-stream with an invalid packet label "

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v0, p1, Ly2/v$b;->b:J

    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0
.end method

.method public static h(Ly0/a0;)Ly2/v$c;
    .locals 12

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result v2

    const/4 v1, 0x5

    invoke-virtual {p0, v1}, Ly0/a0;->h(I)I

    move-result v1

    const/16 v3, 0x1f

    if-ne v1, v3, :cond_0

    const/16 v1, 0x18

    invoke-virtual {p0, v1}, Ly0/a0;->h(I)I

    move-result v1

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ly2/v;->c(I)I

    move-result v1

    :goto_0
    const/4 v3, 0x3

    invoke-virtual {p0, v3}, Ly0/a0;->h(I)I

    move-result v3

    invoke-static {v3}, Ly2/v;->a(I)I

    move-result v4

    invoke-static {v3}, Ly2/v;->d(I)I

    move-result v3

    const/4 v5, 0x2

    invoke-virtual {p0, v5}, Ly0/a0;->r(I)V

    invoke-static {p0}, Ly2/v;->p(Ly0/a0;)V

    invoke-static {p0}, Ly2/v;->j(Ly0/a0;)I

    move-result v6

    invoke-static {p0, v6, v3}, Ly2/v;->m(Ly0/a0;II)V

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v3

    const/4 v6, 0x0

    if-eqz v3, :cond_3

    const/4 v3, 0x4

    invoke-static {p0, v5, v3, v0}, Ly2/v;->k(Ly0/a0;III)I

    move-result v5

    add-int/lit8 v5, v5, 0x1

    const/4 v7, 0x0

    move v8, v7

    :goto_1
    if-ge v8, v5, :cond_3

    const/16 v9, 0x10

    invoke-static {p0, v3, v0, v9}, Ly2/v;->k(Ly0/a0;III)I

    move-result v10

    invoke-static {p0, v3, v0, v9}, Ly2/v;->k(Ly0/a0;III)I

    move-result v9

    const/4 v11, 0x7

    if-ne v10, v11, :cond_2

    invoke-virtual {p0, v3}, Ly0/a0;->h(I)I

    move-result v6

    add-int/lit8 v6, v6, 0x1

    invoke-virtual {p0, v3}, Ly0/a0;->r(I)V

    new-array v9, v6, [B

    move v10, v7

    :goto_2
    if-ge v10, v6, :cond_1

    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result v11

    int-to-byte v11, v11

    aput-byte v11, v9, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    :cond_1
    move-object v6, v9

    goto :goto_3

    :cond_2
    mul-int/2addr v9, v0

    invoke-virtual {p0, v9}, Ly0/a0;->r(I)V

    :goto_3
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_3
    move-object v5, v6

    invoke-static {v1}, Ly2/v;->b(I)D

    move-result-wide v6

    int-to-double v0, v1

    mul-double/2addr v0, v6

    double-to-int v3, v0

    int-to-double v0, v4

    mul-double/2addr v0, v6

    double-to-int v4, v0

    new-instance p0, Ly2/v$c;

    const/4 v6, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Ly2/v$c;-><init>(III[BLy2/v$a;)V

    return-object p0
.end method

.method private static i(Ly0/a0;)Z
    .locals 2

    .prologue
    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v1, 0xd

    invoke-virtual {p0, v1}, Ly0/a0;->r(I)V

    :cond_0
    return v0
.end method

.method private static j(Ly0/a0;)I
    .locals 7

    .prologue
    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    add-int/lit8 v4, v1, 0x1

    if-ge v2, v4, :cond_2

    const/4 v4, 0x3

    invoke-virtual {p0, v4}, Ly0/a0;->h(I)I

    move-result v4

    const/16 v5, 0x8

    const/16 v6, 0x10

    invoke-static {p0, v0, v5, v6}, Ly2/v;->k(Ly0/a0;III)I

    move-result v5

    add-int/lit8 v5, v5, 0x1

    add-int/2addr v3, v5

    if-eqz v4, :cond_0

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    :cond_0
    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-static {p0}, Ly2/v;->p(Ly0/a0;)V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return v3
.end method

.method private static k(Ly0/a0;III)I
    .locals 4

    .prologue
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/16 v1, 0x1f

    const/4 v2, 0x1

    if-gt v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    shl-int v0, v2, p1

    sub-int/2addr v0, v2

    shl-int v1, v2, p2

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Lcom/google/common/math/IntMath;->checkedAdd(II)I

    move-result v3

    shl-int/2addr v2, p3

    invoke-static {v3, v2}, Lcom/google/common/math/IntMath;->checkedAdd(II)I

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result v2

    const/4 v3, -0x1

    if-ge v2, p1, :cond_1

    return v3

    :cond_1
    invoke-virtual {p0, p1}, Ly0/a0;->h(I)I

    move-result p1

    if-ne p1, v0, :cond_4

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result v0

    if-ge v0, p2, :cond_2

    return v3

    :cond_2
    invoke-virtual {p0, p2}, Ly0/a0;->h(I)I

    move-result p2

    add-int/2addr p1, p2

    if-ne p2, v1, :cond_4

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result p2

    if-ge p2, p3, :cond_3

    return v3

    :cond_3
    invoke-virtual {p0, p3}, Ly0/a0;->h(I)I

    move-result p0

    add-int/2addr p1, p0

    :cond_4
    return p1
.end method

.method private static l(Ly0/a0;III)J
    .locals 8

    .prologue
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/16 v1, 0x3f

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    const-wide/16 v0, 0x1

    shl-long v2, v0, p1

    sub-long/2addr v2, v0

    shl-long v4, v0, p2

    sub-long/2addr v4, v0

    invoke-static {v2, v3, v4, v5}, Lcom/google/common/math/LongMath;->checkedAdd(JJ)J

    move-result-wide v6

    shl-long/2addr v0, p3

    invoke-static {v6, v7, v0, v1}, Lcom/google/common/math/LongMath;->checkedAdd(JJ)J

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result v0

    const-wide/16 v6, -0x1

    if-ge v0, p1, :cond_1

    return-wide v6

    :cond_1
    invoke-virtual {p0, p1}, Ly0/a0;->j(I)J

    move-result-wide v0

    cmp-long p1, v0, v2

    if-nez p1, :cond_4

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result p1

    if-ge p1, p2, :cond_2

    return-wide v6

    :cond_2
    invoke-virtual {p0, p2}, Ly0/a0;->j(I)J

    move-result-wide p1

    add-long/2addr v0, p1

    cmp-long p1, p1, v4

    if-nez p1, :cond_4

    invoke-virtual {p0}, Ly0/a0;->b()I

    move-result p1

    if-ge p1, p3, :cond_3

    return-wide v6

    :cond_3
    invoke-virtual {p0, p3}, Ly0/a0;->j(I)J

    move-result-wide p0

    add-long/2addr v0, p0

    :cond_4
    return-wide v0
.end method

.method private static m(Ly0/a0;II)V
    .locals 13

    .prologue
    const/4 v0, 0x4

    const/16 v1, 0x8

    const/16 v2, 0x10

    invoke-static {p0, v0, v1, v2}, Ly2/v;->k(Ly0/a0;III)I

    move-result v3

    const/4 v4, 0x1

    add-int/2addr v3, v4

    invoke-virtual {p0}, Ly0/a0;->q()V

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v3, :cond_d

    const/4 v7, 0x2

    invoke-virtual {p0, v7}, Ly0/a0;->h(I)I

    move-result v8

    if-eqz v8, :cond_b

    const/4 v9, 0x3

    if-eq v8, v4, :cond_2

    if-eq v8, v9, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {p0, v0, v1, v2}, Ly2/v;->k(Ly0/a0;III)I

    invoke-static {p0, v0, v1, v2}, Ly2/v;->k(Ly0/a0;III)I

    move-result v7

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-static {p0, v1, v2, v5}, Ly2/v;->k(Ly0/a0;III)I

    :cond_1
    invoke-virtual {p0}, Ly0/a0;->q()V

    if-lez v7, :cond_c

    mul-int/lit8 v7, v7, 0x8

    invoke-virtual {p0, v7}, Ly0/a0;->r(I)V

    goto/16 :goto_2

    :cond_2
    invoke-static {p0}, Ly2/v;->i(Ly0/a0;)Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-virtual {p0}, Ly0/a0;->q()V

    :cond_3
    if-lez p2, :cond_4

    invoke-static {p0}, Ly2/v;->o(Ly0/a0;)V

    invoke-virtual {p0, v7}, Ly0/a0;->h(I)I

    move-result v8

    goto :goto_1

    :cond_4
    move v8, v5

    :goto_1
    if-lez v8, :cond_8

    const/4 v10, 0x6

    invoke-virtual {p0, v10}, Ly0/a0;->r(I)V

    invoke-virtual {p0, v7}, Ly0/a0;->h(I)I

    move-result v11

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v12

    if-eqz v12, :cond_5

    const/4 v12, 0x5

    invoke-virtual {p0, v12}, Ly0/a0;->r(I)V

    :cond_5
    if-eq v8, v7, :cond_6

    if-ne v8, v9, :cond_7

    :cond_6
    invoke-virtual {p0, v10}, Ly0/a0;->r(I)V

    :cond_7
    if-ne v11, v7, :cond_8

    invoke-virtual {p0}, Ly0/a0;->q()V

    :cond_8
    add-int/lit8 v8, p1, -0x1

    int-to-double v8, v8

    invoke-static {v8, v9}, Ljava/lang/Math;->log(D)D

    move-result-wide v8

    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    invoke-static {v10, v11}, Ljava/lang/Math;->log(D)D

    move-result-wide v10

    div-double/2addr v8, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->floor(D)D

    move-result-wide v8

    double-to-int v8, v8

    add-int/2addr v8, v4

    invoke-virtual {p0, v7}, Ly0/a0;->h(I)I

    move-result v7

    if-lez v7, :cond_9

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-virtual {p0, v8}, Ly0/a0;->r(I)V

    :cond_9
    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v9

    if-eqz v9, :cond_a

    invoke-virtual {p0, v8}, Ly0/a0;->r(I)V

    :cond_a
    if-nez p2, :cond_c

    if-nez v7, :cond_c

    invoke-virtual {p0}, Ly0/a0;->q()V

    goto :goto_2

    :cond_b
    invoke-static {p0}, Ly2/v;->i(Ly0/a0;)Z

    if-lez p2, :cond_c

    invoke-static {p0}, Ly2/v;->o(Ly0/a0;)V

    :cond_c
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto/16 :goto_0

    :cond_d
    return-void
.end method

.method private static n(Ly0/a0;I)V
    .locals 10

    .prologue
    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v0

    const/4 v1, 0x5

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    const/4 v4, 0x7

    if-eqz v0, :cond_1

    move v1, v4

    :cond_1
    if-eqz v0, :cond_2

    const/16 v0, 0x8

    goto :goto_1

    :cond_2
    const/4 v0, 0x6

    :goto_1
    const/4 v5, 0x0

    move v6, v5

    :goto_2
    if-ge v6, p1, :cond_7

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v7

    const/16 v8, 0xb4

    if-eqz v7, :cond_3

    invoke-virtual {p0, v4}, Ly0/a0;->r(I)V

    move v7, v5

    goto :goto_3

    :cond_3
    const/4 v7, 0x2

    invoke-virtual {p0, v7}, Ly0/a0;->h(I)I

    move-result v7

    const/4 v9, 0x3

    if-ne v7, v9, :cond_4

    invoke-virtual {p0, v1}, Ly0/a0;->h(I)I

    move-result v7

    mul-int/2addr v7, v3

    if-eqz v7, :cond_4

    invoke-virtual {p0}, Ly0/a0;->q()V

    :cond_4
    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result v7

    mul-int/2addr v7, v3

    if-eqz v7, :cond_5

    if-eq v7, v8, :cond_5

    invoke-virtual {p0}, Ly0/a0;->q()V

    :cond_5
    invoke-virtual {p0}, Ly0/a0;->q()V

    :goto_3
    if-eqz v7, :cond_6

    if-eq v7, v8, :cond_6

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v7

    if-eqz v7, :cond_6

    add-int/lit8 v6, v6, 0x1

    :cond_6
    add-int/2addr v6, v2

    goto :goto_2

    :cond_7
    return-void
.end method

.method private static o(Ly0/a0;)V
    .locals 2

    .prologue
    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v0

    invoke-virtual {p0}, Ly0/a0;->g()Z

    move-result v1

    if-eqz v0, :cond_0

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    :cond_0
    if-eqz v1, :cond_1

    const/4 v0, 0x6

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    :cond_1
    return-void
.end method

.method private static p(Ly0/a0;)V
    .locals 5

    .prologue
    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Ly0/a0;->h(I)I

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x6

    invoke-virtual {p0, v0}, Ly0/a0;->r(I)V

    return-void

    :cond_0
    const/16 v2, 0x8

    const/16 v3, 0x10

    const/4 v4, 0x5

    invoke-static {p0, v4, v2, v3}, Ly2/v;->k(Ly0/a0;III)I

    move-result v2

    const/4 v3, 0x1

    add-int/2addr v2, v3

    if-ne v1, v3, :cond_1

    mul-int/lit8 v2, v2, 0x7

    invoke-virtual {p0, v2}, Ly0/a0;->r(I)V

    goto :goto_0

    :cond_1
    if-ne v1, v0, :cond_2

    invoke-static {p0, v2}, Ly2/v;->n(Ly0/a0;I)V

    :cond_2
    :goto_0
    return-void
.end method
