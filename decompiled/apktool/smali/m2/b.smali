.class abstract Lm2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm2/b$g;,
        Lm2/b$d;,
        Lm2/b$e;,
        Lm2/b$f;,
        Lm2/b$c;,
        Lm2/b$a;,
        Lm2/b$b;
    }
.end annotation


# static fields
.field private static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "OpusHead"

    invoke-static {v0}, Ly0/n0;->o0(Ljava/lang/String;)[B

    move-result-object v0

    sput-object v0, Lm2/b;->a:[B

    return-void
.end method

.method private static A(Lm2/a$a;Lm2/a$b;JLandroidx/media3/common/DrmInitData;ZZ)Lm2/s;
    .locals 18

    .prologue
    move-object/from16 v0, p0

    const v1, 0x6d646961

    invoke-virtual {v0, v1}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm2/a$a;

    const v2, 0x68646c72    # 4.3148E24f

    invoke-virtual {v1, v2}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v2

    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm2/a$b;

    iget-object v2, v2, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v2}, Lm2/b;->m(Ly0/b0;)I

    move-result v2

    invoke-static {v2}, Lm2/b;->e(I)I

    move-result v5

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-ne v5, v2, :cond_0

    return-object v3

    :cond_0
    const v2, 0x746b6864

    invoke-virtual {v0, v2}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v2

    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm2/a$b;

    iget-object v2, v2, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v2}, Lm2/b;->z(Ly0/b0;)Lm2/b$g;

    move-result-object v2

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, p2, v6

    if-nez v4, :cond_1

    invoke-static {v2}, Lm2/b$g;->a(Lm2/b$g;)J

    move-result-wide v8

    move-object/from16 v4, p1

    move-wide v10, v8

    goto :goto_0

    :cond_1
    move-object/from16 v4, p1

    move-wide/from16 v10, p2

    :goto_0
    iget-object v4, v4, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v4}, Lm2/b;->r(Ly0/b0;)Landroidx/media3/container/Mp4TimestampData;

    move-result-object v4

    iget-wide v8, v4, Landroidx/media3/container/Mp4TimestampData;->d:J

    cmp-long v4, v10, v6

    if-nez v4, :cond_2

    :goto_1
    move-wide v10, v6

    goto :goto_2

    :cond_2
    const-wide/32 v12, 0xf4240

    move-wide v14, v8

    invoke-static/range {v10 .. v15}, Ly0/n0;->S0(JJJ)J

    move-result-wide v6

    goto :goto_1

    :goto_2
    const v4, 0x6d696e66

    invoke-virtual {v1, v4}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v4

    invoke-static {v4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm2/a$a;

    const v6, 0x7374626c

    invoke-virtual {v4, v6}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v4

    invoke-static {v4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm2/a$a;

    const v6, 0x6d646864

    invoke-virtual {v1, v6}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm2/a$b;

    iget-object v1, v1, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v1}, Lm2/b;->o(Ly0/b0;)Landroid/util/Pair;

    move-result-object v1

    const v6, 0x73747364

    invoke-virtual {v4, v6}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v4

    if-eqz v4, :cond_5

    iget-object v12, v4, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v2}, Lm2/b$g;->b(Lm2/b$g;)I

    move-result v13

    invoke-static {v2}, Lm2/b$g;->c(Lm2/b$g;)I

    move-result v14

    iget-object v4, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v15, v4

    check-cast v15, Ljava/lang/String;

    move-object/from16 v16, p4

    move/from16 v17, p6

    invoke-static/range {v12 .. v17}, Lm2/b;->x(Ly0/b0;IILjava/lang/String;Landroidx/media3/common/DrmInitData;Z)Lm2/b$d;

    move-result-object v4

    if-nez p5, :cond_3

    const v6, 0x65647473

    invoke-virtual {v0, v6}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Lm2/b;->j(Lm2/a$a;)Landroid/util/Pair;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v6, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v6, [J

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, [J

    move-object/from16 v17, v0

    move-object/from16 v16, v6

    goto :goto_3

    :cond_3
    move-object/from16 v16, v3

    move-object/from16 v17, v16

    :goto_3
    iget-object v0, v4, Lm2/b$d;->b:Landroidx/media3/common/a;

    if-nez v0, :cond_4

    goto :goto_4

    :cond_4
    new-instance v0, Lm2/s;

    invoke-static {v2}, Lm2/b$g;->b(Lm2/b$g;)I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    iget-object v12, v4, Lm2/b$d;->b:Landroidx/media3/common/a;

    iget v13, v4, Lm2/b$d;->d:I

    iget-object v14, v4, Lm2/b$d;->a:[Lm2/t;

    iget v15, v4, Lm2/b$d;->c:I

    move-object v3, v0

    move v4, v2

    invoke-direct/range {v3 .. v17}, Lm2/s;-><init>(IIJJJLandroidx/media3/common/a;I[Lm2/t;I[J[J)V

    :goto_4
    return-object v3

    :cond_5
    const-string v0, "Malformed sample table (stbl) missing sample description (stsd)"

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0
.end method

.method public static B(Lm2/a$a;Lv1/e0;JLandroidx/media3/common/DrmInitData;ZZLcom/google/common/base/Function;)Ljava/util/List;
    .locals 11

    .prologue
    move-object v0, p0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    :goto_0
    iget-object v3, v0, Lm2/a$a;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_2

    iget-object v3, v0, Lm2/a$a;->d:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm2/a$a;

    iget v4, v3, Lm2/a;->a:I

    const v5, 0x7472616b

    if-eq v4, v5, :cond_0

    move-object v6, p1

    move-object/from16 v5, p7

    goto :goto_1

    :cond_0
    const v4, 0x6d766864

    invoke-virtual {p0, v4}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v4

    invoke-static {v4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lm2/a$b;

    move-object v4, v3

    move-wide v6, p2

    move-object v8, p4

    move/from16 v9, p5

    move/from16 v10, p6

    invoke-static/range {v4 .. v10}, Lm2/b;->A(Lm2/a$a;Lm2/a$b;JLandroidx/media3/common/DrmInitData;ZZ)Lm2/s;

    move-result-object v4

    move-object/from16 v5, p7

    invoke-interface {v5, v4}, Lcom/google/common/base/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm2/s;

    if-nez v4, :cond_1

    move-object v6, p1

    goto :goto_1

    :cond_1
    const v6, 0x6d646961

    invoke-virtual {v3, v6}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v3

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm2/a$a;

    const v6, 0x6d696e66

    invoke-virtual {v3, v6}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v3

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm2/a$a;

    const v6, 0x7374626c

    invoke-virtual {v3, v6}, Lm2/a$a;->f(I)Lm2/a$a;

    move-result-object v3

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm2/a$a;

    move-object v6, p1

    invoke-static {v4, v3, p1}, Lm2/b;->w(Lm2/s;Lm2/a$a;Lv1/e0;)Lm2/v;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method public static C(Lm2/a$b;)Landroidx/media3/common/Metadata;
    .locals 6

    .prologue
    iget-object p0, p0, Lm2/a$b;->b:Ly0/b0;

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    new-instance v1, Landroidx/media3/common/Metadata;

    const/4 v2, 0x0

    new-array v2, v2, [Landroidx/media3/common/Metadata$Entry;

    invoke-direct {v1, v2}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    :goto_0
    invoke-virtual {p0}, Ly0/b0;->a()I

    move-result v2

    if-lt v2, v0, :cond_3

    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v2

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v3

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v4

    const v5, 0x6d657461

    if-ne v4, v5, :cond_0

    invoke-virtual {p0, v2}, Ly0/b0;->U(I)V

    add-int v4, v2, v3

    invoke-static {p0, v4}, Lm2/b;->D(Ly0/b0;I)Landroidx/media3/common/Metadata;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/Metadata;->b(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v1

    goto :goto_1

    :cond_0
    const v5, 0x736d7461

    if-ne v4, v5, :cond_1

    invoke-virtual {p0, v2}, Ly0/b0;->U(I)V

    add-int v4, v2, v3

    invoke-static {p0, v4}, Lm2/q;->b(Ly0/b0;I)Landroidx/media3/common/Metadata;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/Metadata;->b(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v1

    goto :goto_1

    :cond_1
    const v5, -0x56878686

    if-ne v4, v5, :cond_2

    invoke-static {p0}, Lm2/b;->F(Ly0/b0;)Landroidx/media3/common/Metadata;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/Metadata;->b(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v1

    :cond_2
    :goto_1
    add-int/2addr v2, v3

    invoke-virtual {p0, v2}, Ly0/b0;->U(I)V

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method private static D(Ly0/b0;I)Landroidx/media3/common/Metadata;
    .locals 4

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    invoke-static {p0}, Lm2/b;->f(Ly0/b0;)V

    :goto_0
    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v0

    if-ge v0, p1, :cond_1

    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v0

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v2

    const v3, 0x696c7374

    if-ne v2, v3, :cond_0

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    add-int/2addr v0, v1

    invoke-static {p0, v0}, Lm2/b;->n(Ly0/b0;I)Landroidx/media3/common/Metadata;

    move-result-object p0

    return-object p0

    :cond_0
    add-int/2addr v0, v1

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static E(Ly0/b0;IIIIILandroidx/media3/common/DrmInitData;Lm2/b$d;I)V
    .locals 37

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    add-int/lit8 v5, v1, 0x10

    invoke-virtual {v0, v5}, Ly0/b0;->U(I)V

    const/16 v5, 0x10

    invoke-virtual {v0, v5}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v5

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v6

    const/16 v7, 0x32

    invoke-virtual {v0, v7}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v7

    const v8, 0x656e6376

    move/from16 v10, p1

    if-ne v10, v8, :cond_2

    invoke-static {v0, v1, v2}, Lm2/b;->u(Ly0/b0;II)Landroid/util/Pair;

    move-result-object v8

    if-eqz v8, :cond_1

    iget-object v10, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-nez v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    iget-object v11, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v11, Lm2/t;

    iget-object v11, v11, Lm2/t;->b:Ljava/lang/String;

    invoke-virtual {v3, v11}, Landroidx/media3/common/DrmInitData;->c(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v3

    :goto_0
    iget-object v11, v4, Lm2/b$d;->a:[Lm2/t;

    iget-object v8, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v8, Lm2/t;

    aput-object v8, v11, p8

    :cond_1
    invoke-virtual {v0, v7}, Ly0/b0;->U(I)V

    :cond_2
    const v8, 0x6d317620

    const-string v11, "video/3gpp"

    if-ne v10, v8, :cond_3

    const-string v8, "video/mpeg"

    goto :goto_1

    :cond_3
    const v8, 0x48323633

    if-ne v10, v8, :cond_4

    move-object v8, v11

    goto :goto_1

    :cond_4
    const/4 v8, 0x0

    :goto_1
    const/high16 v14, 0x3f800000    # 1.0f

    const/16 v15, 0x8

    move/from16 v16, v15

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, -0x1

    const/16 v21, -0x1

    const/16 v22, -0x1

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    :goto_2
    sub-int v12, v7, v1

    if-ge v12, v2, :cond_5

    invoke-virtual {v0, v7}, Ly0/b0;->U(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v13

    if-nez v13, :cond_6

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v28

    sub-int v9, v28, v1

    if-ne v9, v2, :cond_6

    :cond_5
    move-object/from16 v31, v3

    move/from16 v36, v14

    move/from16 v30, v15

    move/from16 v1, v22

    move/from16 v4, v24

    const/4 v2, 0x0

    goto/16 :goto_17

    :cond_6
    if-lez v13, :cond_7

    const/4 v9, 0x1

    goto :goto_3

    :cond_7
    const/4 v9, 0x0

    :goto_3
    const-string v1, "childAtomSize must be positive"

    invoke-static {v9, v1}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v1

    const v9, 0x61766343

    if-ne v1, v9, :cond_a

    const/4 v1, 0x0

    if-nez v8, :cond_8

    const/4 v9, 0x1

    goto :goto_4

    :cond_8
    const/4 v9, 0x0

    :goto_4
    invoke-static {v9, v1}, Lv1/u;->a(ZLjava/lang/String;)V

    add-int/lit8 v12, v12, 0x8

    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    invoke-static/range {p0 .. p0}, Lv1/d;->b(Ly0/b0;)Lv1/d;

    move-result-object v1

    iget-object v8, v1, Lv1/d;->a:Ljava/util/List;

    iget v9, v1, Lv1/d;->b:I

    iput v9, v4, Lm2/b$d;->c:I

    if-nez v27, :cond_9

    iget v14, v1, Lv1/d;->k:F

    :cond_9
    iget-object v9, v1, Lv1/d;->l:Ljava/lang/String;

    iget v12, v1, Lv1/d;->j:I

    iget v15, v1, Lv1/d;->g:I

    iget v2, v1, Lv1/d;->h:I

    move/from16 v16, v2

    iget v2, v1, Lv1/d;->i:I

    move/from16 v17, v2

    iget v2, v1, Lv1/d;->e:I

    iget v1, v1, Lv1/d;->f:I

    const-string v18, "video/avc"

    move-object/from16 v31, v3

    move/from16 v28, v10

    move-object/from16 v29, v11

    move/from16 v21, v12

    move/from16 v22, v15

    move/from16 v23, v16

    move/from16 v24, v17

    const/4 v3, -0x1

    move/from16 v16, v1

    move v15, v2

    move-object/from16 v17, v8

    move-object/from16 v8, v18

    const/4 v2, 0x0

    move-object/from16 v18, v9

    goto/16 :goto_16

    :cond_a
    const v2, 0x68766343

    if-ne v1, v2, :cond_d

    const/4 v1, 0x0

    if-nez v8, :cond_b

    const/4 v9, 0x1

    goto :goto_5

    :cond_b
    const/4 v9, 0x0

    :goto_5
    invoke-static {v9, v1}, Lv1/u;->a(ZLjava/lang/String;)V

    add-int/lit8 v12, v12, 0x8

    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    invoke-static/range {p0 .. p0}, Lv1/f0;->a(Ly0/b0;)Lv1/f0;

    move-result-object v1

    iget-object v2, v1, Lv1/f0;->a:Ljava/util/List;

    iget v8, v1, Lv1/f0;->b:I

    iput v8, v4, Lm2/b$d;->c:I

    if-nez v27, :cond_c

    iget v14, v1, Lv1/f0;->j:F

    :cond_c
    iget v8, v1, Lv1/f0;->k:I

    iget-object v9, v1, Lv1/f0;->l:Ljava/lang/String;

    iget v12, v1, Lv1/f0;->g:I

    iget v15, v1, Lv1/f0;->h:I

    move-object/from16 v16, v2

    iget v2, v1, Lv1/f0;->i:I

    move/from16 v17, v2

    iget v2, v1, Lv1/f0;->e:I

    iget v1, v1, Lv1/f0;->f:I

    const-string v18, "video/hevc"

    move-object/from16 v31, v3

    move/from16 v21, v8

    move/from16 v28, v10

    move-object/from16 v29, v11

    move/from16 v22, v12

    move/from16 v23, v15

    move/from16 v24, v17

    move-object/from16 v8, v18

    const/4 v3, -0x1

    move v15, v2

    move-object/from16 v18, v9

    move-object/from16 v17, v16

    const/4 v2, 0x0

    move/from16 v16, v1

    goto/16 :goto_16

    :cond_d
    const v2, 0x64766343

    if-eq v1, v2, :cond_e

    const v2, 0x64767643

    if-ne v1, v2, :cond_f

    :cond_e
    move-object/from16 v31, v3

    move/from16 v28, v10

    move-object/from16 v29, v11

    move/from16 v36, v14

    move/from16 v30, v15

    move/from16 v1, v22

    move/from16 v4, v24

    const/4 v2, 0x0

    const/4 v3, -0x1

    goto/16 :goto_15

    :cond_f
    const v2, 0x76706343

    const/4 v9, 0x2

    if-ne v1, v2, :cond_14

    if-nez v8, :cond_10

    const/4 v1, 0x1

    :goto_6
    const/4 v2, 0x0

    goto :goto_7

    :cond_10
    const/4 v1, 0x0

    goto :goto_6

    :goto_7
    invoke-static {v1, v2}, Lv1/u;->a(ZLjava/lang/String;)V

    const v1, 0x76703038

    if-ne v10, v1, :cond_11

    const-string v1, "video/x-vnd.on2.vp8"

    goto :goto_8

    :cond_11
    const-string v1, "video/x-vnd.on2.vp9"

    :goto_8
    add-int/lit8 v12, v12, 0xc

    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    invoke-virtual {v0, v9}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v2

    shr-int/lit8 v8, v2, 0x4

    const/4 v12, 0x1

    and-int/2addr v2, v12

    if-eqz v2, :cond_12

    const/4 v2, 0x1

    goto :goto_9

    :cond_12
    const/4 v2, 0x0

    :goto_9
    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v15

    invoke-static {v12}, Lv0/h;->j(I)I

    move-result v22

    if-eqz v2, :cond_13

    const/16 v23, 0x1

    goto :goto_a

    :cond_13
    move/from16 v23, v9

    :goto_a
    invoke-static {v15}, Lv0/h;->k(I)I

    move-result v24

    move-object/from16 v31, v3

    move v15, v8

    move/from16 v16, v15

    move/from16 v28, v10

    move-object/from16 v29, v11

    const/4 v2, 0x0

    const/4 v3, -0x1

    move-object v8, v1

    goto/16 :goto_16

    :cond_14
    const v2, 0x61763143

    if-ne v1, v2, :cond_15

    add-int/lit8 v1, v13, -0x8

    new-array v2, v1, [B

    const/4 v8, 0x0

    invoke-virtual {v0, v2, v8, v1}, Ly0/b0;->l([BII)V

    invoke-static {v2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v17

    add-int/lit8 v12, v12, 0x8

    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    invoke-static/range {p0 .. p0}, Lm2/b;->h(Ly0/b0;)Lv0/h;

    move-result-object v1

    iget v2, v1, Lv0/h;->e:I

    iget v9, v1, Lv0/h;->f:I

    iget v12, v1, Lv0/h;->a:I

    iget v15, v1, Lv0/h;->b:I

    iget v1, v1, Lv0/h;->c:I

    const-string v16, "video/av01"

    move/from16 v24, v1

    move-object/from16 v31, v3

    move/from16 v28, v10

    move-object/from16 v29, v11

    move/from16 v22, v12

    move/from16 v23, v15

    move-object/from16 v8, v16

    const/4 v3, -0x1

    move v15, v2

    move/from16 v16, v9

    const/4 v2, 0x0

    goto/16 :goto_16

    :cond_15
    const v2, 0x636c6c69

    if-ne v1, v2, :cond_17

    if-nez v25, :cond_16

    invoke-static {}, Lm2/b;->a()Ljava/nio/ByteBuffer;

    move-result-object v25

    :cond_16
    move-object/from16 v1, v25

    const/16 v2, 0x15

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v25, v1

    move-object/from16 v31, v3

    move/from16 v28, v10

    move-object/from16 v29, v11

    :goto_b
    const/4 v2, 0x0

    :goto_c
    const/4 v3, -0x1

    goto/16 :goto_16

    :cond_17
    const v2, 0x6d646376

    if-ne v1, v2, :cond_19

    if-nez v25, :cond_18

    invoke-static {}, Lm2/b;->a()Ljava/nio/ByteBuffer;

    move-result-object v25

    :cond_18
    move-object/from16 v1, v25

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v2

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v9

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v12

    move/from16 v28, v10

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v10

    move-object/from16 v29, v11

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v11

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v4

    move/from16 v30, v15

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v15

    move-object/from16 v31, v3

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->D()S

    move-result v3

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->J()J

    move-result-wide v32

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->J()J

    move-result-wide v34

    move/from16 v36, v14

    const/4 v14, 0x1

    invoke-virtual {v1, v14}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v1, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v12}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v15}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x2710

    div-long v9, v32, v2

    long-to-int v4, v9

    int-to-short v4, v4

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    div-long v2, v34, v2

    long-to-int v2, v2

    int-to-short v2, v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v25, v1

    move/from16 v15, v30

    move/from16 v14, v36

    goto :goto_b

    :cond_19
    move-object/from16 v31, v3

    move/from16 v28, v10

    move-object/from16 v29, v11

    move/from16 v36, v14

    move/from16 v30, v15

    const v2, 0x64323633

    if-ne v1, v2, :cond_1c

    const/4 v2, 0x0

    if-nez v8, :cond_1a

    const/4 v9, 0x1

    goto :goto_d

    :cond_1a
    const/4 v9, 0x0

    :goto_d
    invoke-static {v9, v2}, Lv1/u;->a(ZLjava/lang/String;)V

    move-object/from16 v8, v29

    :cond_1b
    :goto_e
    move/from16 v15, v30

    move/from16 v14, v36

    goto/16 :goto_c

    :cond_1c
    const/4 v2, 0x0

    const v3, 0x65736473

    if-ne v1, v3, :cond_1f

    if-nez v8, :cond_1d

    const/4 v9, 0x1

    goto :goto_f

    :cond_1d
    const/4 v9, 0x0

    :goto_f
    invoke-static {v9, v2}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-static {v0, v12}, Lm2/b;->k(Ly0/b0;I)Lm2/b$b;

    move-result-object v26

    invoke-static/range {v26 .. v26}, Lm2/b$b;->a(Lm2/b$b;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {v26 .. v26}, Lm2/b$b;->b(Lm2/b$b;)[B

    move-result-object v3

    if-eqz v3, :cond_1e

    invoke-static {v3}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v17

    :cond_1e
    move-object v8, v1

    goto :goto_e

    :cond_1f
    const v3, 0x70617370

    if-ne v1, v3, :cond_20

    invoke-static {v0, v12}, Lm2/b;->s(Ly0/b0;I)F

    move-result v1

    move v14, v1

    move/from16 v15, v30

    const/4 v3, -0x1

    const/16 v27, 0x1

    goto/16 :goto_16

    :cond_20
    const v3, 0x73763364

    if-ne v1, v3, :cond_21

    invoke-static {v0, v12, v13}, Lm2/b;->t(Ly0/b0;II)[B

    move-result-object v19

    goto :goto_e

    :cond_21
    const v3, 0x73743364

    if-ne v1, v3, :cond_26

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v1

    const/4 v3, 0x3

    invoke-virtual {v0, v3}, Ly0/b0;->V(I)V

    if-nez v1, :cond_1b

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v1

    if-eqz v1, :cond_25

    const/4 v12, 0x1

    if-eq v1, v12, :cond_24

    if-eq v1, v9, :cond_23

    if-eq v1, v3, :cond_22

    goto :goto_e

    :cond_22
    move/from16 v20, v3

    goto :goto_e

    :cond_23
    move/from16 v20, v9

    goto :goto_e

    :cond_24
    move/from16 v20, v12

    goto :goto_e

    :cond_25
    const/16 v20, 0x0

    goto :goto_e

    :cond_26
    const/4 v12, 0x1

    const v3, 0x636f6c72

    if-ne v1, v3, :cond_2b

    move/from16 v1, v22

    const/4 v3, -0x1

    move/from16 v4, v24

    if-ne v1, v3, :cond_2c

    if-ne v4, v3, :cond_2c

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v10

    const v11, 0x6e636c78

    if-eq v10, v11, :cond_28

    const v11, 0x6e636c63

    if-ne v10, v11, :cond_27

    goto :goto_10

    :cond_27
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Unsupported color type: "

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v10}, Lm2/a;->a(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v10, "AtomParsers"

    invoke-static {v10, v9}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_14

    :cond_28
    :goto_10
    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v1

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v4

    invoke-virtual {v0, v9}, Ly0/b0;->V(I)V

    const/16 v10, 0x13

    if-ne v13, v10, :cond_29

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v10

    and-int/lit16 v10, v10, 0x80

    if-eqz v10, :cond_29

    move v10, v12

    goto :goto_11

    :cond_29
    const/4 v10, 0x0

    :goto_11
    invoke-static {v1}, Lv0/h;->j(I)I

    move-result v22

    if-eqz v10, :cond_2a

    move/from16 v23, v12

    goto :goto_12

    :cond_2a
    move/from16 v23, v9

    :goto_12
    invoke-static {v4}, Lv0/h;->k(I)I

    move-result v24

    :goto_13
    move/from16 v15, v30

    move/from16 v14, v36

    goto :goto_16

    :cond_2b
    move/from16 v1, v22

    move/from16 v4, v24

    const/4 v3, -0x1

    :cond_2c
    :goto_14
    move/from16 v22, v1

    move/from16 v24, v4

    goto :goto_13

    :goto_15
    invoke-static/range {p0 .. p0}, Lv1/o;->a(Ly0/b0;)Lv1/o;

    move-result-object v9

    if-eqz v9, :cond_2c

    iget-object v8, v9, Lv1/o;->c:Ljava/lang/String;

    const-string v9, "video/dolby-vision"

    move-object/from16 v18, v8

    move-object v8, v9

    goto :goto_14

    :goto_16
    add-int/2addr v7, v13

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v4, p7

    move/from16 v10, v28

    move-object/from16 v11, v29

    move-object/from16 v3, v31

    goto/16 :goto_2

    :goto_17
    if-nez v8, :cond_2d

    return-void

    :cond_2d
    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    move/from16 v3, p4

    invoke-virtual {v0, v3}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v8}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    move-object/from16 v9, v18

    invoke-virtual {v0, v9}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroidx/media3/common/a$b;->v0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v6}, Landroidx/media3/common/a$b;->Y(I)Landroidx/media3/common/a$b;

    move-result-object v0

    move/from16 v14, v36

    invoke-virtual {v0, v14}, Landroidx/media3/common/a$b;->k0(F)Landroidx/media3/common/a$b;

    move-result-object v0

    move/from16 v3, p5

    invoke-virtual {v0, v3}, Landroidx/media3/common/a$b;->n0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    move-object/from16 v9, v19

    invoke-virtual {v0, v9}, Landroidx/media3/common/a$b;->l0([B)Landroidx/media3/common/a$b;

    move-result-object v0

    move/from16 v12, v20

    invoke-virtual {v0, v12}, Landroidx/media3/common/a$b;->r0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    move-object/from16 v9, v17

    invoke-virtual {v0, v9}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object v0

    move/from16 v12, v21

    invoke-virtual {v0, v12}, Landroidx/media3/common/a$b;->g0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    move-object/from16 v3, v31

    invoke-virtual {v0, v3}, Landroidx/media3/common/a$b;->U(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a$b;

    move-result-object v0

    new-instance v3, Lv0/h$b;

    invoke-direct {v3}, Lv0/h$b;-><init>()V

    invoke-virtual {v3, v1}, Lv0/h$b;->d(I)Lv0/h$b;

    move-result-object v1

    move/from16 v12, v23

    invoke-virtual {v1, v12}, Lv0/h$b;->c(I)Lv0/h$b;

    move-result-object v1

    invoke-virtual {v1, v4}, Lv0/h$b;->e(I)Lv0/h$b;

    move-result-object v1

    if-eqz v25, :cond_2e

    invoke-virtual/range {v25 .. v25}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v9

    goto :goto_18

    :cond_2e
    move-object v9, v2

    :goto_18
    invoke-virtual {v1, v9}, Lv0/h$b;->f([B)Lv0/h$b;

    move-result-object v1

    move/from16 v15, v30

    invoke-virtual {v1, v15}, Lv0/h$b;->g(I)Lv0/h$b;

    move-result-object v1

    move/from16 v15, v16

    invoke-virtual {v1, v15}, Lv0/h$b;->b(I)Lv0/h$b;

    move-result-object v1

    invoke-virtual {v1}, Lv0/h$b;->a()Lv0/h;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->P(Lv0/h;)Landroidx/media3/common/a$b;

    move-result-object v0

    if-eqz v26, :cond_2f

    invoke-static/range {v26 .. v26}, Lm2/b$b;->d(Lm2/b$b;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/Ints;->saturatedCast(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->M(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-static/range {v26 .. v26}, Lm2/b$b;->c(Lm2/b$b;)J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/google/common/primitives/Ints;->saturatedCast(J)I

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/media3/common/a$b;->j0(I)Landroidx/media3/common/a$b;

    :cond_2f
    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    move-object/from16 v1, p7

    iput-object v0, v1, Lm2/b$d;->b:Landroidx/media3/common/a;

    return-void
.end method

.method private static F(Ly0/b0;)Landroidx/media3/common/Metadata;
    .locals 5

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-virtual {p0}, Ly0/b0;->D()S

    move-result v2

    const/4 v3, 0x2

    invoke-virtual {p0, v3}, Ly0/b0;->V(I)V

    invoke-virtual {p0, v2}, Ly0/b0;->E(I)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x2b

    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v2

    const/16 v3, 0x2d

    invoke-virtual {p0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    :try_start_0
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v3

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    sub-int/2addr v4, v0

    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p0

    new-instance v2, Landroidx/media3/common/Metadata;

    new-instance v4, Landroidx/media3/container/Mp4LocationData;

    invoke-direct {v4, v3, p0}, Landroidx/media3/container/Mp4LocationData;-><init>(FF)V

    new-array p0, v0, [Landroidx/media3/common/Metadata$Entry;

    aput-object v4, p0, v1

    invoke-direct {v2, p0}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method private static a()Ljava/nio/ByteBuffer;
    .locals 2

    const/16 v0, 0x19

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method private static b([JJJJ)Z
    .locals 7

    .prologue
    array-length v0, p0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x4

    const/4 v3, 0x0

    invoke-static {v2, v3, v0}, Ly0/n0;->o(III)I

    move-result v4

    array-length v5, p0

    sub-int/2addr v5, v2

    invoke-static {v5, v3, v0}, Ly0/n0;->o(III)I

    move-result v0

    aget-wide v5, p0, v3

    cmp-long v2, v5, p3

    if-gtz v2, :cond_0

    aget-wide v4, p0, v4

    cmp-long p3, p3, v4

    if-gez p3, :cond_0

    aget-wide p3, p0, v0

    cmp-long p0, p3, p5

    if-gez p0, :cond_0

    cmp-long p0, p5, p1

    if-gtz p0, :cond_0

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    return v1
.end method

.method private static c(I)Z
    .locals 1

    .prologue
    const/4 v0, 0x1

    if-eq p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private static d(Ly0/b0;III)I
    .locals 6

    .prologue
    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-lt v0, p2, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    const/4 v4, 0x0

    invoke-static {v3, v4}, Lv1/u;->a(ZLjava/lang/String;)V

    :goto_1
    sub-int v3, v0, p2

    if-ge v3, p3, :cond_3

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v3

    if-lez v3, :cond_1

    move v4, v2

    goto :goto_2

    :cond_1
    move v4, v1

    :goto_2
    const-string v5, "childAtomSize must be positive"

    invoke-static {v4, v5}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v4

    if-ne v4, p1, :cond_2

    return v0

    :cond_2
    add-int/2addr v0, v3

    goto :goto_1

    :cond_3
    const/4 p0, -0x1

    return p0
.end method

.method private static e(I)I
    .locals 1

    .prologue
    const v0, 0x736f756e

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const v0, 0x76696465

    if-ne p0, v0, :cond_1

    const/4 p0, 0x2

    return p0

    :cond_1
    const v0, 0x74657874

    if-eq p0, v0, :cond_4

    const v0, 0x7362746c

    if-eq p0, v0, :cond_4

    const v0, 0x73756274

    if-eq p0, v0, :cond_4

    const v0, 0x636c6370

    if-ne p0, v0, :cond_2

    goto :goto_0

    :cond_2
    const v0, 0x6d657461

    if-ne p0, v0, :cond_3

    const/4 p0, 0x5

    return p0

    :cond_3
    const/4 p0, -0x1

    return p0

    :cond_4
    :goto_0
    const/4 p0, 0x3

    return p0
.end method

.method public static f(Ly0/b0;)V
    .locals 3

    .prologue
    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v0

    const/4 v1, 0x4

    invoke-virtual {p0, v1}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    const v2, 0x68646c72    # 4.3148E24f

    if-eq v1, v2, :cond_0

    add-int/lit8 v0, v0, 0x4

    :cond_0
    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    return-void
.end method

.method private static g(Ly0/b0;IIIILjava/lang/String;ZLandroidx/media3/common/DrmInitData;Lm2/b$d;I)V
    .locals 24

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    const/4 v7, 0x1

    const/16 v8, 0x10

    add-int/lit8 v9, v1, 0x10

    invoke-virtual {v0, v9}, Ly0/b0;->U(I)V

    const/4 v9, 0x6

    const/16 v10, 0x8

    if-eqz p6, :cond_0

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v12

    invoke-virtual {v0, v9}, Ly0/b0;->V(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v10}, Ly0/b0;->V(I)V

    const/4 v12, 0x0

    :goto_0
    const/4 v15, -0x1

    const/4 v13, 0x4

    const/4 v14, 0x2

    if-eqz v12, :cond_d

    if-ne v12, v7, :cond_1

    goto/16 :goto_4

    :cond_1
    if-ne v12, v14, :cond_c

    invoke-virtual {v0, v8}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->o()D

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->round(D)J

    move-result-wide v11

    long-to-int v9, v11

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->L()I

    move-result v11

    invoke-virtual {v0, v13}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->L()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->L()I

    move-result v17

    and-int/lit8 v18, v17, 0x1

    if-eqz v18, :cond_2

    move/from16 v18, v7

    goto :goto_1

    :cond_2
    const/16 v18, 0x0

    :goto_1
    and-int/lit8 v17, v17, 0x2

    if-eqz v17, :cond_3

    move/from16 v17, v7

    goto :goto_2

    :cond_3
    const/16 v17, 0x0

    :goto_2
    const/16 v14, 0x20

    if-nez v18, :cond_a

    if-ne v12, v10, :cond_4

    const/4 v8, 0x3

    goto :goto_3

    :cond_4
    if-ne v12, v8, :cond_6

    if-eqz v17, :cond_5

    const/high16 v8, 0x10000000

    goto :goto_3

    :cond_5
    const/4 v8, 0x2

    goto :goto_3

    :cond_6
    const/16 v8, 0x18

    if-ne v12, v8, :cond_8

    if-eqz v17, :cond_7

    const/high16 v8, 0x50000000

    goto :goto_3

    :cond_7
    const/16 v8, 0x15

    goto :goto_3

    :cond_8
    if-ne v12, v14, :cond_b

    if-eqz v17, :cond_9

    const/high16 v8, 0x60000000

    goto :goto_3

    :cond_9
    const/16 v8, 0x16

    goto :goto_3

    :cond_a
    if-ne v12, v14, :cond_b

    move v8, v13

    goto :goto_3

    :cond_b
    move v8, v15

    :goto_3
    invoke-virtual {v0, v10}, Ly0/b0;->V(I)V

    const/4 v14, 0x0

    goto :goto_5

    :cond_c
    return-void

    :cond_d
    :goto_4
    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v11

    invoke-virtual {v0, v9}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->I()I

    move-result v9

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v14

    sub-int/2addr v14, v13

    invoke-virtual {v0, v14}, Ly0/b0;->U(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v14

    if-ne v12, v7, :cond_e

    invoke-virtual {v0, v8}, Ly0/b0;->V(I)V

    :cond_e
    move v8, v15

    :goto_5
    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v12

    const v13, 0x656e6361

    move/from16 v7, p1

    if-ne v7, v13, :cond_11

    invoke-static {v0, v1, v2}, Lm2/b;->u(Ly0/b0;II)Landroid/util/Pair;

    move-result-object v13

    if-eqz v13, :cond_10

    iget-object v7, v13, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-nez v5, :cond_f

    const/4 v5, 0x0

    goto :goto_6

    :cond_f
    iget-object v10, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v10, Lm2/t;

    iget-object v10, v10, Lm2/t;->b:Ljava/lang/String;

    invoke-virtual {v5, v10}, Landroidx/media3/common/DrmInitData;->c(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v5

    :goto_6
    iget-object v10, v6, Lm2/b$d;->a:[Lm2/t;

    iget-object v13, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v13, Lm2/t;

    aput-object v13, v10, p9

    :cond_10
    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    :cond_11
    const v10, 0x61632d33

    const-string v13, "audio/mhm1"

    if-ne v7, v10, :cond_12

    const-string v7, "audio/ac3"

    goto/16 :goto_a

    :cond_12
    const v10, 0x65632d33

    if-ne v7, v10, :cond_13

    const-string v7, "audio/eac3"

    goto/16 :goto_a

    :cond_13
    const v10, 0x61632d34

    if-ne v7, v10, :cond_14

    const-string v7, "audio/ac4"

    goto/16 :goto_a

    :cond_14
    const v10, 0x64747363

    if-ne v7, v10, :cond_15

    const-string v7, "audio/vnd.dts"

    goto/16 :goto_a

    :cond_15
    const v10, 0x64747368

    if-eq v7, v10, :cond_29

    const v10, 0x6474736c

    if-ne v7, v10, :cond_16

    goto/16 :goto_9

    :cond_16
    const v10, 0x64747365

    if-ne v7, v10, :cond_17

    const-string v7, "audio/vnd.dts.hd;profile=lbr"

    goto/16 :goto_a

    :cond_17
    const v10, 0x64747378

    if-ne v7, v10, :cond_18

    const-string v7, "audio/vnd.dts.uhd;profile=p2"

    goto/16 :goto_a

    :cond_18
    const v10, 0x73616d72

    if-ne v7, v10, :cond_19

    const-string v7, "audio/3gpp"

    goto/16 :goto_a

    :cond_19
    const v10, 0x73617762

    if-ne v7, v10, :cond_1a

    const-string v7, "audio/amr-wb"

    goto/16 :goto_a

    :cond_1a
    const v10, 0x736f7774

    const-string v22, "audio/raw"

    if-ne v7, v10, :cond_1b

    :goto_7
    move-object/from16 v7, v22

    const/4 v8, 0x2

    goto/16 :goto_a

    :cond_1b
    const v10, 0x74776f73

    if-ne v7, v10, :cond_1c

    move-object/from16 v7, v22

    const/high16 v8, 0x10000000

    goto/16 :goto_a

    :cond_1c
    const v10, 0x6c70636d

    if-ne v7, v10, :cond_1e

    if-ne v8, v15, :cond_1d

    goto :goto_7

    :cond_1d
    move-object/from16 v7, v22

    goto :goto_a

    :cond_1e
    const v10, 0x2e6d7032

    if-eq v7, v10, :cond_28

    const v10, 0x2e6d7033

    if-ne v7, v10, :cond_1f

    goto :goto_8

    :cond_1f
    const v10, 0x6d686131

    if-ne v7, v10, :cond_20

    const-string v7, "audio/mha1"

    goto :goto_a

    :cond_20
    const v10, 0x6d686d31

    if-ne v7, v10, :cond_21

    move-object v7, v13

    goto :goto_a

    :cond_21
    const v10, 0x616c6163

    if-ne v7, v10, :cond_22

    const-string v7, "audio/alac"

    goto :goto_a

    :cond_22
    const v10, 0x616c6177

    if-ne v7, v10, :cond_23

    const-string v7, "audio/g711-alaw"

    goto :goto_a

    :cond_23
    const v10, 0x756c6177

    if-ne v7, v10, :cond_24

    const-string v7, "audio/g711-mlaw"

    goto :goto_a

    :cond_24
    const v10, 0x4f707573

    if-ne v7, v10, :cond_25

    const-string v7, "audio/opus"

    goto :goto_a

    :cond_25
    const v10, 0x664c6143

    if-ne v7, v10, :cond_26

    const-string v7, "audio/flac"

    goto :goto_a

    :cond_26
    const v10, 0x6d6c7061

    if-ne v7, v10, :cond_27

    const-string v7, "audio/true-hd"

    goto :goto_a

    :cond_27
    const/4 v7, 0x0

    goto :goto_a

    :cond_28
    :goto_8
    const-string v7, "audio/mpeg"

    goto :goto_a

    :cond_29
    :goto_9
    const-string v7, "audio/vnd.dts.hd"

    :goto_a
    move/from16 p7, v8

    const/4 v10, 0x0

    const/4 v15, 0x0

    const/16 v22, 0x0

    :goto_b
    sub-int v8, v12, v1

    if-ge v8, v2, :cond_41

    invoke-virtual {v0, v12}, Ly0/b0;->U(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v8

    if-lez v8, :cond_2a

    const/4 v1, 0x1

    goto :goto_c

    :cond_2a
    const/4 v1, 0x0

    :goto_c
    const-string v2, "childAtomSize must be positive"

    invoke-static {v1, v2}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v1

    const v2, 0x6d686143

    if-ne v1, v2, :cond_2e

    const/16 v2, 0x8

    add-int/lit8 v10, v12, 0x8

    invoke-virtual {v0, v10}, Ly0/b0;->U(I)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ly0/b0;->V(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v2

    invoke-virtual {v0, v1}, Ly0/b0;->V(I)V

    invoke-static {v7, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2b

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-array v10, v1, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object v2, v10, v1

    const-string v2, "mhm1.%02X"

    invoke-static {v2, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    move-object v10, v2

    move-object/from16 p9, v13

    goto :goto_d

    :cond_2b
    const/4 v1, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object/from16 p9, v13

    const/4 v10, 0x1

    new-array v13, v10, [Ljava/lang/Object;

    aput-object v2, v13, v1

    const-string v2, "mha1.%02X"

    invoke-static {v2, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    move-object v10, v2

    :goto_d
    invoke-virtual/range {p0 .. p0}, Ly0/b0;->N()I

    move-result v2

    new-array v13, v2, [B

    invoke-virtual {v0, v13, v1, v2}, Ly0/b0;->l([BII)V

    if-nez v15, :cond_2c

    invoke-static {v13}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v2

    move-object v15, v2

    goto :goto_e

    :cond_2c
    invoke-interface {v15, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    invoke-static {v13, v2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v1

    move-object v15, v1

    :cond_2d
    :goto_e
    const/4 v2, -0x1

    :goto_f
    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const v19, 0x616c6163

    const/16 v20, 0x2

    const/16 v21, 0x8

    goto/16 :goto_16

    :cond_2e
    move-object/from16 p9, v13

    const v2, 0x6d686150

    if-ne v1, v2, :cond_30

    const/16 v2, 0x8

    add-int/lit8 v1, v12, 0x8

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->H()I

    move-result v1

    if-lez v1, :cond_2d

    new-array v2, v1, [B

    const/4 v13, 0x0

    invoke-virtual {v0, v2, v13, v1}, Ly0/b0;->l([BII)V

    if-nez v15, :cond_2f

    invoke-static {v2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v15

    goto :goto_e

    :cond_2f
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    invoke-static {v1, v2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v15

    goto :goto_e

    :cond_30
    const v2, 0x65736473

    if-eq v1, v2, :cond_31

    if-eqz p6, :cond_32

    const v13, 0x77617665

    if-ne v1, v13, :cond_32

    :cond_31
    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const v19, 0x616c6163

    const/16 v20, 0x2

    const/16 v21, 0x8

    goto/16 :goto_13

    :cond_32
    const v2, 0x64616333

    if-ne v1, v2, :cond_33

    const/16 v2, 0x8

    add-int/lit8 v1, v12, 0x8

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v4, v5}, Lv1/b;->d(Ly0/b0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a;

    move-result-object v1

    iput-object v1, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    :goto_10
    move/from16 v21, v2

    const v2, 0x616c6163

    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/16 v20, 0x2

    goto/16 :goto_12

    :cond_33
    const/16 v2, 0x8

    const v13, 0x64656333

    if-ne v1, v13, :cond_34

    add-int/lit8 v1, v12, 0x8

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v4, v5}, Lv1/b;->h(Ly0/b0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a;

    move-result-object v1

    iput-object v1, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    goto :goto_10

    :cond_34
    const v13, 0x64616334

    if-ne v1, v13, :cond_35

    add-int/lit8 v1, v12, 0x8

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v4, v5}, Lv1/c;->b(Ly0/b0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a;

    move-result-object v1

    iput-object v1, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    const v2, 0x616c6163

    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/16 v20, 0x2

    const/16 v21, 0x8

    goto/16 :goto_12

    :cond_35
    const v2, 0x646d6c70

    if-ne v1, v2, :cond_37

    if-lez v14, :cond_36

    move v9, v14

    const/4 v2, -0x1

    const/4 v11, 0x2

    goto/16 :goto_f

    :cond_36
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v13, 0x0

    invoke-static {v0, v13}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_37
    const/4 v13, 0x0

    const v2, 0x64647473

    if-eq v1, v2, :cond_38

    const v2, 0x75647473

    if-ne v1, v2, :cond_39

    :cond_38
    const v2, 0x616c6163

    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/16 v20, 0x2

    const/16 v21, 0x8

    goto/16 :goto_11

    :cond_39
    const v2, 0x644f7073

    if-ne v1, v2, :cond_3a

    const/16 v21, 0x8

    add-int/lit8 v1, v8, -0x8

    sget-object v2, Lm2/b;->a:[B

    array-length v15, v2

    add-int/2addr v15, v1

    invoke-static {v2, v15}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v15

    add-int/lit8 v13, v12, 0x8

    invoke-virtual {v0, v13}, Ly0/b0;->U(I)V

    array-length v2, v2

    invoke-virtual {v0, v15, v2, v1}, Ly0/b0;->l([BII)V

    invoke-static {v15}, Lv1/k0;->a([B)Ljava/util/List;

    move-result-object v15

    const/4 v2, -0x1

    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x0

    const/16 v18, 0x1

    const v19, 0x616c6163

    const/16 v20, 0x2

    goto/16 :goto_16

    :cond_3a
    const/16 v21, 0x8

    const v2, 0x64664c61

    if-ne v1, v2, :cond_3b

    add-int/lit8 v1, v8, -0xc

    add-int/lit8 v2, v8, -0x8

    new-array v2, v2, [B

    const/16 v13, 0x66

    const/4 v15, 0x0

    aput-byte v13, v2, v15

    const/16 v13, 0x4c

    const/16 v18, 0x1

    aput-byte v13, v2, v18

    const/16 v13, 0x61

    const/16 v20, 0x2

    aput-byte v13, v2, v20

    const/16 v13, 0x43

    const/16 v16, 0x3

    aput-byte v13, v2, v16

    add-int/lit8 v13, v12, 0xc

    invoke-virtual {v0, v13}, Ly0/b0;->U(I)V

    const/4 v13, 0x4

    invoke-virtual {v0, v2, v13, v1}, Ly0/b0;->l([BII)V

    invoke-static {v2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v15

    const/4 v2, -0x1

    const/16 v17, 0x0

    const v19, 0x616c6163

    goto/16 :goto_16

    :cond_3b
    const v2, 0x616c6163

    const/4 v13, 0x4

    const/16 v16, 0x3

    const/16 v18, 0x1

    const/16 v20, 0x2

    if-ne v1, v2, :cond_3c

    add-int/lit8 v1, v8, -0xc

    new-array v9, v1, [B

    add-int/lit8 v11, v12, 0xc

    invoke-virtual {v0, v11}, Ly0/b0;->U(I)V

    const/4 v11, 0x0

    invoke-virtual {v0, v9, v11, v1}, Ly0/b0;->l([BII)V

    invoke-static {v9}, Ly0/e;->e([B)Landroid/util/Pair;

    move-result-object v1

    iget-object v15, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v15, Ljava/lang/Integer;

    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    move-result v15

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v9}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v9

    move/from16 v19, v2

    move/from16 v17, v11

    const/4 v2, -0x1

    move v11, v1

    move/from16 v23, v15

    move-object v15, v9

    move/from16 v9, v23

    goto/16 :goto_16

    :cond_3c
    const/16 v17, 0x0

    goto :goto_12

    :goto_11
    new-instance v1, Landroidx/media3/common/a$b;

    invoke-direct {v1}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {v1, v3}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1, v11}, Landroidx/media3/common/a$b;->N(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1, v9}, Landroidx/media3/common/a$b;->p0(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1, v5}, Landroidx/media3/common/a$b;->U(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v1

    iput-object v1, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    :goto_12
    move/from16 v19, v2

    const/4 v2, -0x1

    goto :goto_16

    :goto_13
    if-ne v1, v2, :cond_3d

    move v1, v12

    :goto_14
    const/4 v2, -0x1

    goto :goto_15

    :cond_3d
    invoke-static {v0, v2, v12, v8}, Lm2/b;->d(Ly0/b0;III)I

    move-result v1

    goto :goto_14

    :goto_15
    if-eq v1, v2, :cond_40

    invoke-static {v0, v1}, Lm2/b;->k(Ly0/b0;I)Lm2/b$b;

    move-result-object v22

    invoke-static/range {v22 .. v22}, Lm2/b$b;->a(Lm2/b$b;)Ljava/lang/String;

    move-result-object v7

    invoke-static/range {v22 .. v22}, Lm2/b$b;->b(Lm2/b$b;)[B

    move-result-object v1

    if-eqz v1, :cond_40

    const-string v15, "audio/vorbis"

    invoke-virtual {v15, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_3e

    invoke-static {v1}, Lv1/v0;->e([B)Lcom/google/common/collect/ImmutableList;

    move-result-object v15

    goto :goto_16

    :cond_3e
    const-string v15, "audio/mp4a-latm"

    invoke-virtual {v15, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_3f

    invoke-static {v1}, Lv1/a;->e([B)Lv1/a$b;

    move-result-object v9

    iget v10, v9, Lv1/a$b;->a:I

    iget v11, v9, Lv1/a$b;->b:I

    iget-object v9, v9, Lv1/a$b;->c:Ljava/lang/String;

    move/from16 v23, v10

    move-object v10, v9

    move/from16 v9, v23

    :cond_3f
    invoke-static {v1}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v15

    :cond_40
    :goto_16
    add-int/2addr v12, v8

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v13, p9

    goto/16 :goto_b

    :cond_41
    iget-object v0, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    if-nez v0, :cond_43

    if-eqz v7, :cond_43

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {v0, v3}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v7}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v10}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v11}, Landroidx/media3/common/a$b;->N(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v9}, Landroidx/media3/common/a$b;->p0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    move/from16 v8, p7

    invoke-virtual {v0, v8}, Landroidx/media3/common/a$b;->i0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v15}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroidx/media3/common/a$b;->U(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    if-eqz v22, :cond_42

    invoke-static/range {v22 .. v22}, Lm2/b$b;->d(Lm2/b$b;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/Ints;->saturatedCast(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->M(I)Landroidx/media3/common/a$b;

    move-result-object v1

    invoke-static/range {v22 .. v22}, Lm2/b$b;->c(Lm2/b$b;)J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/google/common/primitives/Ints;->saturatedCast(J)I

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/media3/common/a$b;->j0(I)Landroidx/media3/common/a$b;

    :cond_42
    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    iput-object v0, v6, Lm2/b$d;->b:Landroidx/media3/common/a;

    :cond_43
    return-void
.end method

.method private static h(Ly0/b0;)Lv0/h;
    .locals 15

    .prologue
    new-instance v0, Lv0/h$b;

    invoke-direct {v0}, Lv0/h$b;-><init>()V

    new-instance v1, Ly0/a0;

    invoke-virtual {p0}, Ly0/b0;->e()[B

    move-result-object v2

    invoke-direct {v1, v2}, Ly0/a0;-><init>([B)V

    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result p0

    const/16 v2, 0x8

    mul-int/2addr p0, v2

    invoke-virtual {v1, p0}, Ly0/a0;->p(I)V

    const/4 p0, 0x1

    invoke-virtual {v1, p0}, Ly0/a0;->s(I)V

    const/4 v3, 0x3

    invoke-virtual {v1, v3}, Ly0/a0;->h(I)I

    move-result v4

    const/4 v5, 0x6

    invoke-virtual {v1, v5}, Ly0/a0;->r(I)V

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v5

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v6

    const/16 v7, 0xc

    const/16 v8, 0xa

    const/4 v9, 0x2

    if-ne v4, v9, :cond_2

    if-eqz v5, :cond_2

    if-eqz v6, :cond_0

    move v4, v7

    goto :goto_0

    :cond_0
    move v4, v8

    :goto_0
    invoke-virtual {v0, v4}, Lv0/h$b;->g(I)Lv0/h$b;

    if-eqz v6, :cond_1

    move v8, v7

    :cond_1
    invoke-virtual {v0, v8}, Lv0/h$b;->b(I)Lv0/h$b;

    goto :goto_3

    :cond_2
    if-gt v4, v9, :cond_5

    if-eqz v5, :cond_3

    move v4, v8

    goto :goto_1

    :cond_3
    move v4, v2

    :goto_1
    invoke-virtual {v0, v4}, Lv0/h$b;->g(I)Lv0/h$b;

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    move v8, v2

    :goto_2
    invoke-virtual {v0, v8}, Lv0/h$b;->b(I)Lv0/h$b;

    :cond_5
    :goto_3
    const/16 v4, 0xd

    invoke-virtual {v1, v4}, Ly0/a0;->r(I)V

    invoke-virtual {v1}, Ly0/a0;->q()V

    const/4 v5, 0x4

    invoke-virtual {v1, v5}, Ly0/a0;->h(I)I

    move-result v6

    const-string v8, "AtomParsers"

    if-eq v6, p0, :cond_6

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unsupported obu_type: "

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_6
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v6

    if-eqz v6, :cond_7

    const-string p0, "Unsupported obu_extension_flag"

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_7
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v6

    invoke-virtual {v1}, Ly0/a0;->q()V

    if-eqz v6, :cond_8

    invoke-virtual {v1, v2}, Ly0/a0;->h(I)I

    move-result v6

    const/16 v10, 0x7f

    if-le v6, v10, :cond_8

    const-string p0, "Excessive obu_size"

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_8
    invoke-virtual {v1, v3}, Ly0/a0;->h(I)I

    move-result v6

    invoke-virtual {v1}, Ly0/a0;->q()V

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v10

    if-eqz v10, :cond_9

    const-string p0, "Unsupported reduced_still_picture_header"

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_9
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v10

    if-eqz v10, :cond_a

    const-string p0, "Unsupported timing_info_present_flag"

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_a
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v10

    if-eqz v10, :cond_b

    const-string p0, "Unsupported initial_display_delay_present_flag"

    invoke-static {v8, p0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0

    :cond_b
    const/4 v8, 0x5

    invoke-virtual {v1, v8}, Ly0/a0;->h(I)I

    move-result v10

    const/4 v11, 0x0

    move v12, v11

    :goto_4
    const/4 v13, 0x7

    if-gt v12, v10, :cond_d

    invoke-virtual {v1, v7}, Ly0/a0;->r(I)V

    invoke-virtual {v1, v8}, Ly0/a0;->h(I)I

    move-result v14

    if-le v14, v13, :cond_c

    invoke-virtual {v1}, Ly0/a0;->q()V

    :cond_c
    add-int/lit8 v12, v12, 0x1

    goto :goto_4

    :cond_d
    invoke-virtual {v1, v5}, Ly0/a0;->h(I)I

    move-result v7

    invoke-virtual {v1, v5}, Ly0/a0;->h(I)I

    move-result v5

    add-int/2addr v7, p0

    invoke-virtual {v1, v7}, Ly0/a0;->r(I)V

    add-int/2addr v5, p0

    invoke-virtual {v1, v5}, Ly0/a0;->r(I)V

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-virtual {v1, v13}, Ly0/a0;->r(I)V

    :cond_e
    invoke-virtual {v1, v13}, Ly0/a0;->r(I)V

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-virtual {v1, v9}, Ly0/a0;->r(I)V

    :cond_f
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v7

    if-eqz v7, :cond_10

    move v7, v9

    goto :goto_5

    :cond_10
    invoke-virtual {v1, p0}, Ly0/a0;->h(I)I

    move-result v7

    :goto_5
    if-lez v7, :cond_11

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v7

    if-nez v7, :cond_11

    invoke-virtual {v1, p0}, Ly0/a0;->r(I)V

    :cond_11
    if-eqz v5, :cond_12

    invoke-virtual {v1, v3}, Ly0/a0;->r(I)V

    :cond_12
    invoke-virtual {v1, v3}, Ly0/a0;->r(I)V

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v3

    if-ne v6, v9, :cond_13

    if-eqz v3, :cond_13

    invoke-virtual {v1}, Ly0/a0;->q()V

    :cond_13
    if-eq v6, p0, :cond_14

    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v3

    if-eqz v3, :cond_14

    move v11, p0

    :cond_14
    invoke-virtual {v1}, Ly0/a0;->g()Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v1, v2}, Ly0/a0;->h(I)I

    move-result v3

    invoke-virtual {v1, v2}, Ly0/a0;->h(I)I

    move-result v5

    invoke-virtual {v1, v2}, Ly0/a0;->h(I)I

    move-result v2

    if-nez v11, :cond_15

    if-ne v3, p0, :cond_15

    if-ne v5, v4, :cond_15

    if-nez v2, :cond_15

    move v1, p0

    goto :goto_6

    :cond_15
    invoke-virtual {v1, p0}, Ly0/a0;->h(I)I

    move-result v1

    :goto_6
    invoke-static {v3}, Lv0/h;->j(I)I

    move-result v2

    invoke-virtual {v0, v2}, Lv0/h$b;->d(I)Lv0/h$b;

    move-result-object v2

    if-ne v1, p0, :cond_16

    goto :goto_7

    :cond_16
    move p0, v9

    :goto_7
    invoke-virtual {v2, p0}, Lv0/h$b;->c(I)Lv0/h$b;

    move-result-object p0

    invoke-static {v5}, Lv0/h;->k(I)I

    move-result v1

    invoke-virtual {p0, v1}, Lv0/h$b;->e(I)Lv0/h$b;

    :cond_17
    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object p0

    return-object p0
.end method

.method static i(Ly0/b0;II)Landroid/util/Pair;
    .locals 11

    .prologue
    add-int/lit8 v0, p1, 0x8

    const/4 v1, -0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v1

    move v7, v2

    move-object v4, v3

    move-object v6, v4

    :goto_0
    sub-int v8, v0, p1

    if-ge v8, p2, :cond_3

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v8

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v9

    const v10, 0x66726d61

    if-ne v9, v10, :cond_0

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_1

    :cond_0
    const v10, 0x7363686d

    if-ne v9, v10, :cond_1

    const/4 v4, 0x4

    invoke-virtual {p0, v4}, Ly0/b0;->V(I)V

    invoke-virtual {p0, v4}, Ly0/b0;->E(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    const v10, 0x73636869

    if-ne v9, v10, :cond_2

    move v5, v0

    move v7, v8

    :cond_2
    :goto_1
    add-int/2addr v0, v8

    goto :goto_0

    :cond_3
    const-string p1, "cenc"

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "cbc1"

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "cens"

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "cbcs"

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    return-object v3

    :cond_5
    :goto_2
    const/4 p1, 0x1

    if-eqz v6, :cond_6

    move p2, p1

    goto :goto_3

    :cond_6
    move p2, v2

    :goto_3
    const-string v0, "frma atom is mandatory"

    invoke-static {p2, v0}, Lv1/u;->a(ZLjava/lang/String;)V

    if-eq v5, v1, :cond_7

    move p2, p1

    goto :goto_4

    :cond_7
    move p2, v2

    :goto_4
    const-string v0, "schi atom is mandatory"

    invoke-static {p2, v0}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-static {p0, v5, v7, v4}, Lm2/b;->v(Ly0/b0;IILjava/lang/String;)Lm2/t;

    move-result-object p0

    if-eqz p0, :cond_8

    move v2, p1

    :cond_8
    const-string p1, "tenc atom is mandatory"

    invoke-static {v2, p1}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-static {p0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lm2/t;

    invoke-static {v6, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0
.end method

.method private static j(Lm2/a$a;)Landroid/util/Pair;
    .locals 8

    .prologue
    const v0, 0x656c7374

    invoke-virtual {p0, v0}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    iget-object p0, p0, Lm2/a$b;->b:Ly0/b0;

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v0

    invoke-static {v0}, Lm2/a;->c(I)I

    move-result v0

    invoke-virtual {p0}, Ly0/b0;->L()I

    move-result v1

    new-array v2, v1, [J

    new-array v3, v1, [J

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_4

    const/4 v5, 0x1

    if-ne v0, v5, :cond_1

    invoke-virtual {p0}, Ly0/b0;->M()J

    move-result-wide v6

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v6

    :goto_1
    aput-wide v6, v2, v4

    if-ne v0, v5, :cond_2

    invoke-virtual {p0}, Ly0/b0;->A()J

    move-result-wide v6

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v6

    int-to-long v6, v6

    :goto_2
    aput-wide v6, v3, v4

    invoke-virtual {p0}, Ly0/b0;->D()S

    move-result v6

    if-ne v6, v5, :cond_3

    const/4 v5, 0x2

    invoke-virtual {p0, v5}, Ly0/b0;->V(I)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unsupported media rate."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0
.end method

.method private static k(Ly0/b0;I)Lm2/b$b;
    .locals 12

    .prologue
    add-int/lit8 p1, p1, 0xc

    invoke-virtual {p0, p1}, Ly0/b0;->U(I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ly0/b0;->V(I)V

    invoke-static {p0}, Lm2/b;->l(Ly0/b0;)I

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v1

    and-int/lit16 v2, v1, 0x80

    if-eqz v2, :cond_0

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    :cond_0
    and-int/lit8 v2, v1, 0x40

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v2

    invoke-virtual {p0, v2}, Ly0/b0;->V(I)V

    :cond_1
    and-int/lit8 v1, v1, 0x20

    if-eqz v1, :cond_2

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    :cond_2
    invoke-virtual {p0, p1}, Ly0/b0;->V(I)V

    invoke-static {p0}, Lm2/b;->l(Ly0/b0;)I

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v0

    invoke-static {v0}, Lv0/u;->f(I)Ljava/lang/String;

    move-result-object v2

    const-string v0, "audio/mpeg"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "audio/vnd.dts"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "audio/vnd.dts.hd"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v0

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v3

    invoke-virtual {p0, p1}, Ly0/b0;->V(I)V

    invoke-static {p0}, Lm2/b;->l(Ly0/b0;)I

    move-result p1

    new-array v5, p1, [B

    const/4 v6, 0x0

    invoke-virtual {p0, v5, v6, p1}, Ly0/b0;->l([BII)V

    new-instance p0, Lm2/b$b;

    const-wide/16 v6, 0x0

    cmp-long p1, v3, v6

    const-wide/16 v8, -0x1

    if-lez p1, :cond_4

    move-wide v10, v3

    goto :goto_0

    :cond_4
    move-wide v10, v8

    :goto_0
    cmp-long p1, v0, v6

    if-lez p1, :cond_5

    move-wide v6, v0

    goto :goto_1

    :cond_5
    move-wide v6, v8

    :goto_1
    move-object v1, p0

    move-object v3, v5

    move-wide v4, v10

    invoke-direct/range {v1 .. v7}, Lm2/b$b;-><init>(Ljava/lang/String;[BJJ)V

    return-object p0

    :cond_6
    :goto_2
    new-instance p0, Lm2/b$b;

    const-wide/16 v4, -0x1

    const-wide/16 v6, -0x1

    const/4 v3, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lm2/b$b;-><init>(Ljava/lang/String;[BJJ)V

    return-object p0
.end method

.method private static l(Ly0/b0;)I
    .locals 3

    .prologue
    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v0

    and-int/lit8 v1, v0, 0x7f

    :goto_0
    const/16 v2, 0x80

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_0

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v0

    shl-int/lit8 v1, v1, 0x7

    and-int/lit8 v2, v0, 0x7f

    or-int/2addr v1, v2

    goto :goto_0

    :cond_0
    return v1
.end method

.method private static m(Ly0/b0;)I
    .locals 1

    const/16 v0, 0x10

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result p0

    return p0
.end method

.method private static n(Ly0/b0;I)Landroidx/media3/common/Metadata;
    .locals 2

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    :goto_0
    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v1

    if-ge v1, p1, :cond_1

    invoke-static {p0}, Lm2/j;->c(Ly0/b0;)Landroidx/media3/common/Metadata$Entry;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_2

    const/4 p0, 0x0

    goto :goto_1

    :cond_2
    new-instance p0, Landroidx/media3/common/Metadata;

    invoke-direct {p0, v0}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    :goto_1
    return-object p0
.end method

.method private static o(Ly0/b0;)Landroid/util/Pair;
    .locals 4

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-static {v1}, Lm2/a;->c(I)I

    move-result v1

    if-nez v1, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    const/16 v2, 0x10

    :goto_0
    invoke-virtual {p0, v2}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v2

    if-nez v1, :cond_1

    const/4 v0, 0x4

    :cond_1
    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->N()I

    move-result p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    shr-int/lit8 v1, p0, 0xa

    and-int/lit8 v1, v1, 0x1f

    add-int/lit8 v1, v1, 0x60

    int-to-char v1, v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    shr-int/lit8 v1, p0, 0x5

    and-int/lit8 v1, v1, 0x1f

    add-int/lit8 v1, v1, 0x60

    int-to-char v1, v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 p0, p0, 0x1f

    add-int/lit8 p0, p0, 0x60

    int-to-char p0, p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0
.end method

.method public static p(Lm2/a$a;)Landroidx/media3/common/Metadata;
    .locals 10

    .prologue
    const v0, 0x68646c72    # 4.3148E24f

    invoke-virtual {p0, v0}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v0

    const v1, 0x6b657973

    invoke-virtual {p0, v1}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v1

    const v2, 0x696c7374

    invoke-virtual {p0, v2}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object p0

    const/4 v2, 0x0

    if-eqz v0, :cond_6

    if-eqz v1, :cond_6

    if-eqz p0, :cond_6

    iget-object v0, v0, Lm2/a$b;->b:Ly0/b0;

    invoke-static {v0}, Lm2/b;->m(Ly0/b0;)I

    move-result v0

    const v3, 0x6d647461

    if-eq v0, v3, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, v1, Lm2/a$b;->b:Ly0/b0;

    const/16 v1, 0xc

    invoke-virtual {v0, v1}, Ly0/b0;->U(I)V

    invoke-virtual {v0}, Ly0/b0;->q()I

    move-result v1

    new-array v3, v1, [Ljava/lang/String;

    const/4 v4, 0x0

    :goto_0
    const/16 v5, 0x8

    if-ge v4, v1, :cond_1

    invoke-virtual {v0}, Ly0/b0;->q()I

    move-result v6

    const/4 v7, 0x4

    invoke-virtual {v0, v7}, Ly0/b0;->V(I)V

    sub-int/2addr v6, v5

    invoke-virtual {v0, v6}, Ly0/b0;->E(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iget-object p0, p0, Lm2/a$b;->b:Ly0/b0;

    invoke-virtual {p0, v5}, Ly0/b0;->U(I)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_1
    invoke-virtual {p0}, Ly0/b0;->a()I

    move-result v4

    if-le v4, v5, :cond_4

    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v4

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v6

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    if-ltz v7, :cond_2

    if-ge v7, v1, :cond_2

    aget-object v7, v3, v7

    add-int v8, v4, v6

    invoke-static {p0, v8, v7}, Lm2/j;->h(Ly0/b0;ILjava/lang/String;)Landroidx/media3/container/MdtaMetadataEntry;

    move-result-object v7

    if-eqz v7, :cond_3

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Skipped metadata with unknown key index: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v8, "AtomParsers"

    invoke-static {v8, v7}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_2
    add-int/2addr v4, v6

    invoke-virtual {p0, v4}, Ly0/b0;->U(I)V

    goto :goto_1

    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_5

    goto :goto_3

    :cond_5
    new-instance v2, Landroidx/media3/common/Metadata;

    invoke-direct {v2, v0}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    :cond_6
    :goto_3
    return-object v2
.end method

.method private static q(Ly0/b0;IIILm2/b$d;)V
    .locals 0

    .prologue
    add-int/lit8 p2, p2, 0x10

    invoke-virtual {p0, p2}, Ly0/b0;->U(I)V

    const p2, 0x6d657474

    if-ne p1, p2, :cond_0

    invoke-virtual {p0}, Ly0/b0;->B()Ljava/lang/String;

    invoke-virtual {p0}, Ly0/b0;->B()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    new-instance p1, Landroidx/media3/common/a$b;

    invoke-direct {p1}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {p1, p3}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p0

    iput-object p0, p4, Lm2/b$d;->b:Landroidx/media3/common/a;

    :cond_0
    return-void
.end method

.method public static r(Ly0/b0;)Landroidx/media3/container/Mp4TimestampData;
    .locals 11

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v0

    invoke-static {v0}, Lm2/a;->c(I)I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v0

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v2

    :goto_0
    move-wide v5, v0

    move-wide v7, v2

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Ly0/b0;->A()J

    move-result-wide v0

    invoke-virtual {p0}, Ly0/b0;->A()J

    move-result-wide v2

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v9

    new-instance p0, Landroidx/media3/container/Mp4TimestampData;

    move-object v4, p0

    invoke-direct/range {v4 .. v10}, Landroidx/media3/container/Mp4TimestampData;-><init>(JJJ)V

    return-object p0
.end method

.method private static s(Ly0/b0;I)F
    .locals 0

    add-int/lit8 p1, p1, 0x8

    invoke-virtual {p0, p1}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->L()I

    move-result p1

    invoke-virtual {p0}, Ly0/b0;->L()I

    move-result p0

    int-to-float p1, p1

    int-to-float p0, p0

    div-float/2addr p1, p0

    return p1
.end method

.method private static t(Ly0/b0;II)[B
    .locals 4

    .prologue
    add-int/lit8 v0, p1, 0x8

    :goto_0
    sub-int v1, v0, p1

    if-ge v1, p2, :cond_1

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v2

    const v3, 0x70726f6a

    if-ne v2, v3, :cond_0

    invoke-virtual {p0}, Ly0/b0;->e()[B

    move-result-object p0

    add-int/2addr v1, v0

    invoke-static {p0, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object p0

    return-object p0

    :cond_0
    add-int/2addr v0, v1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static u(Ly0/b0;II)Landroid/util/Pair;
    .locals 4

    .prologue
    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v0

    :goto_0
    sub-int v1, v0, p1

    if-ge v1, p2, :cond_2

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    if-lez v1, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    const-string v3, "childAtomSize must be positive"

    invoke-static {v2, v3}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v2

    const v3, 0x73696e66

    if-ne v2, v3, :cond_1

    invoke-static {p0, v0, v1}, Lm2/b;->i(Ly0/b0;II)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_1

    return-object v2

    :cond_1
    add-int/2addr v0, v1

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private static v(Ly0/b0;IILjava/lang/String;)Lm2/t;
    .locals 11

    .prologue
    add-int/lit8 v0, p1, 0x8

    :goto_0
    sub-int v1, v0, p1

    const/4 v2, 0x0

    if-ge v1, p2, :cond_4

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v3

    const v4, 0x74656e63

    if-ne v3, v4, :cond_3

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result p1

    invoke-static {p1}, Lm2/a;->c(I)I

    move-result p1

    const/4 p2, 0x1

    invoke-virtual {p0, p2}, Ly0/b0;->V(I)V

    const/4 v0, 0x0

    if-nez p1, :cond_0

    invoke-virtual {p0, p2}, Ly0/b0;->V(I)V

    move v8, v0

    move v9, v8

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result p1

    and-int/lit16 v1, p1, 0xf0

    shr-int/lit8 v1, v1, 0x4

    and-int/lit8 p1, p1, 0xf

    move v9, p1

    move v8, v1

    :goto_1
    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result p1

    if-ne p1, p2, :cond_1

    move v4, p2

    goto :goto_2

    :cond_1
    move v4, v0

    :goto_2
    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v6

    const/16 p1, 0x10

    new-array v7, p1, [B

    invoke-virtual {p0, v7, v0, p1}, Ly0/b0;->l([BII)V

    if-eqz v4, :cond_2

    if-nez v6, :cond_2

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result p1

    new-array v2, p1, [B

    invoke-virtual {p0, v2, v0, p1}, Ly0/b0;->l([BII)V

    :cond_2
    move-object v10, v2

    new-instance p0, Lm2/t;

    move-object v3, p0

    move-object v5, p3

    invoke-direct/range {v3 .. v10}, Lm2/t;-><init>(ZLjava/lang/String;I[BII[B)V

    return-object p0

    :cond_3
    add-int/2addr v0, v1

    goto :goto_0

    :cond_4
    return-object v2
.end method

.method private static w(Lm2/s;Lm2/a$a;Lv1/e0;)Lm2/v;
    .locals 37

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    const v3, 0x7374737a

    invoke-virtual {v0, v3}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v3

    if-eqz v3, :cond_0

    new-instance v5, Lm2/b$e;

    iget-object v6, v1, Lm2/s;->f:Landroidx/media3/common/a;

    invoke-direct {v5, v3, v6}, Lm2/b$e;-><init>(Lm2/a$b;Landroidx/media3/common/a;)V

    goto :goto_0

    :cond_0
    const v3, 0x73747a32

    invoke-virtual {v0, v3}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v3

    if-eqz v3, :cond_32

    new-instance v5, Lm2/b$f;

    invoke-direct {v5, v3}, Lm2/b$f;-><init>(Lm2/a$b;)V

    :goto_0
    invoke-interface {v5}, Lm2/b$c;->c()I

    move-result v3

    const/4 v6, 0x0

    if-nez v3, :cond_1

    new-instance v9, Lm2/v;

    new-array v2, v6, [J

    new-array v3, v6, [I

    new-array v5, v6, [J

    new-array v6, v6, [I

    const-wide/16 v7, 0x0

    const/4 v4, 0x0

    move-object v0, v9

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v8}, Lm2/v;-><init>(Lm2/s;[J[II[J[IJ)V

    return-object v9

    :cond_1
    const v7, 0x7374636f

    invoke-virtual {v0, v7}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v7

    const/4 v8, 0x1

    if-nez v7, :cond_2

    const v7, 0x636f3634

    invoke-virtual {v0, v7}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v7

    invoke-static {v7}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lm2/a$b;

    move v9, v8

    goto :goto_1

    :cond_2
    move v9, v6

    :goto_1
    iget-object v7, v7, Lm2/a$b;->b:Ly0/b0;

    const v10, 0x73747363

    invoke-virtual {v0, v10}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v10

    invoke-static {v10}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lm2/a$b;

    iget-object v10, v10, Lm2/a$b;->b:Ly0/b0;

    const v11, 0x73747473

    invoke-virtual {v0, v11}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v11

    invoke-static {v11}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lm2/a$b;

    iget-object v11, v11, Lm2/a$b;->b:Ly0/b0;

    const v12, 0x73747373

    invoke-virtual {v0, v12}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v12

    if-eqz v12, :cond_3

    iget-object v12, v12, Lm2/a$b;->b:Ly0/b0;

    goto :goto_2

    :cond_3
    const/4 v12, 0x0

    :goto_2
    const v13, 0x63747473

    invoke-virtual {v0, v13}, Lm2/a$a;->g(I)Lm2/a$b;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, Lm2/a$b;->b:Ly0/b0;

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    :goto_3
    new-instance v13, Lm2/b$a;

    invoke-direct {v13, v10, v7, v9}, Lm2/b$a;-><init>(Ly0/b0;Ly0/b0;Z)V

    const/16 v7, 0xc

    invoke-virtual {v11, v7}, Ly0/b0;->U(I)V

    invoke-virtual {v11}, Ly0/b0;->L()I

    move-result v9

    sub-int/2addr v9, v8

    invoke-virtual {v11}, Ly0/b0;->L()I

    move-result v10

    invoke-virtual {v11}, Ly0/b0;->L()I

    move-result v14

    if-eqz v0, :cond_5

    invoke-virtual {v0, v7}, Ly0/b0;->U(I)V

    invoke-virtual {v0}, Ly0/b0;->L()I

    move-result v15

    goto :goto_4

    :cond_5
    move v15, v6

    :goto_4
    const/4 v4, -0x1

    if-eqz v12, :cond_7

    invoke-virtual {v12, v7}, Ly0/b0;->U(I)V

    invoke-virtual {v12}, Ly0/b0;->L()I

    move-result v7

    if-lez v7, :cond_6

    invoke-virtual {v12}, Ly0/b0;->L()I

    move-result v16

    add-int/lit8 v16, v16, -0x1

    goto :goto_5

    :cond_6
    move/from16 v16, v4

    const/4 v12, 0x0

    goto :goto_5

    :cond_7
    move/from16 v16, v4

    move v7, v6

    :goto_5
    invoke-interface {v5}, Lm2/b$c;->b()I

    move-result v6

    iget-object v8, v1, Lm2/s;->f:Landroidx/media3/common/a;

    iget-object v8, v8, Landroidx/media3/common/a;->n:Ljava/lang/String;

    if-eq v6, v4, :cond_9

    const-string v4, "audio/raw"

    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    const-string v4, "audio/g711-mlaw"

    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    const-string v4, "audio/g711-alaw"

    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    :cond_8
    if-nez v9, :cond_9

    if-nez v15, :cond_9

    if-nez v7, :cond_9

    move/from16 p1, v7

    const/4 v4, 0x1

    goto :goto_6

    :cond_9
    move/from16 p1, v7

    const/4 v4, 0x0

    :goto_6
    if-eqz v4, :cond_b

    iget v0, v13, Lm2/b$a;->a:I

    new-array v4, v0, [J

    new-array v0, v0, [I

    :goto_7
    invoke-virtual {v13}, Lm2/b$a;->a()Z

    move-result v5

    if-eqz v5, :cond_a

    iget v5, v13, Lm2/b$a;->b:I

    iget-wide v9, v13, Lm2/b$a;->d:J

    aput-wide v9, v4, v5

    iget v9, v13, Lm2/b$a;->c:I

    aput v9, v0, v5

    goto :goto_7

    :cond_a
    int-to-long v9, v14

    invoke-static {v6, v4, v0, v9, v10}, Lm2/e;->a(I[J[IJ)Lm2/e$b;

    move-result-object v0

    iget-object v4, v0, Lm2/e$b;->a:[J

    iget-object v5, v0, Lm2/e$b;->b:[I

    iget v6, v0, Lm2/e$b;->c:I

    iget-object v9, v0, Lm2/e$b;->d:[J

    iget-object v10, v0, Lm2/e$b;->e:[I

    iget-wide v11, v0, Lm2/e$b;->f:J

    move-object v14, v1

    move v0, v3

    move-object v2, v4

    move-object v3, v5

    move v4, v6

    move-object v13, v10

    move-wide v15, v11

    move-object v12, v9

    goto/16 :goto_14

    :cond_b
    new-array v4, v3, [J

    new-array v6, v3, [I

    new-array v7, v3, [J

    new-array v8, v3, [I

    move-object/from16 v24, v11

    move/from16 v2, v16

    const/4 v1, 0x0

    const/4 v11, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    move/from16 v16, v15

    move v15, v14

    move v14, v10

    move/from16 v36, v9

    move/from16 v9, p1

    :goto_8
    move/from16 p1, v36

    const-string v10, "AtomParsers"

    if-ge v1, v3, :cond_14

    move-wide/from16 v28, v27

    move/from16 v27, v22

    const/16 v22, 0x1

    :goto_9
    if-nez v27, :cond_c

    invoke-virtual {v13}, Lm2/b$a;->a()Z

    move-result v22

    if-eqz v22, :cond_c

    move/from16 v30, v14

    move/from16 v31, v15

    iget-wide v14, v13, Lm2/b$a;->d:J

    move/from16 v32, v3

    iget v3, v13, Lm2/b$a;->c:I

    move/from16 v27, v3

    move-wide/from16 v28, v14

    move/from16 v14, v30

    move/from16 v15, v31

    move/from16 v3, v32

    goto :goto_9

    :cond_c
    move/from16 v32, v3

    move/from16 v30, v14

    move/from16 v31, v15

    if-nez v22, :cond_d

    const-string v2, "Unexpected end of chunk data"

    invoke-static {v10, v2}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v4, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    invoke-static {v6, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v6

    invoke-static {v7, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v7

    invoke-static {v8, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v8

    move v3, v1

    move/from16 v2, v21

    move/from16 v1, v27

    goto/16 :goto_e

    :cond_d
    if-eqz v0, :cond_f

    :goto_a
    if-nez v23, :cond_e

    if-lez v16, :cond_e

    invoke-virtual {v0}, Ly0/b0;->L()I

    move-result v23

    invoke-virtual {v0}, Ly0/b0;->q()I

    move-result v21

    add-int/lit8 v16, v16, -0x1

    goto :goto_a

    :cond_e
    add-int/lit8 v23, v23, -0x1

    :cond_f
    move/from16 v3, v21

    aput-wide v28, v4, v1

    invoke-interface {v5}, Lm2/b$c;->a()I

    move-result v10

    aput v10, v6, v1

    if-le v10, v11, :cond_10

    move v11, v10

    :cond_10
    int-to-long v14, v3

    add-long v14, v25, v14

    aput-wide v14, v7, v1

    if-nez v12, :cond_11

    const/4 v10, 0x1

    goto :goto_b

    :cond_11
    const/4 v10, 0x0

    :goto_b
    aput v10, v8, v1

    if-ne v1, v2, :cond_12

    const/4 v10, 0x1

    aput v10, v8, v1

    add-int/lit8 v9, v9, -0x1

    if-lez v9, :cond_12

    invoke-static {v12}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ly0/b0;

    invoke-virtual {v2}, Ly0/b0;->L()I

    move-result v2

    sub-int/2addr v2, v10

    :cond_12
    move v15, v2

    move v10, v3

    move/from16 v14, v31

    int-to-long v2, v14

    add-long v25, v25, v2

    add-int/lit8 v2, v30, -0x1

    if-nez v2, :cond_13

    if-lez p1, :cond_13

    invoke-virtual/range {v24 .. v24}, Ly0/b0;->L()I

    move-result v2

    invoke-virtual/range {v24 .. v24}, Ly0/b0;->q()I

    move-result v3

    add-int/lit8 v14, p1, -0x1

    :goto_c
    move/from16 p1, v2

    goto :goto_d

    :cond_13
    move v3, v14

    move/from16 v14, p1

    goto :goto_c

    :goto_d
    aget v2, v6, v1

    move/from16 v21, v3

    int-to-long v2, v2

    add-long v2, v28, v2

    add-int/lit8 v22, v27, -0x1

    add-int/lit8 v1, v1, 0x1

    move-wide/from16 v27, v2

    move v2, v15

    move/from16 v15, v21

    move/from16 v3, v32

    move/from16 v21, v10

    move/from16 v36, v14

    move/from16 v14, p1

    goto/16 :goto_8

    :cond_14
    move/from16 v32, v3

    move/from16 v30, v14

    move/from16 v2, v21

    move/from16 v1, v22

    :goto_e
    int-to-long v12, v2

    add-long v12, v25, v12

    if-eqz v0, :cond_16

    :goto_f
    if-lez v16, :cond_16

    invoke-virtual {v0}, Ly0/b0;->L()I

    move-result v2

    if-eqz v2, :cond_15

    const/4 v0, 0x0

    goto :goto_10

    :cond_15
    invoke-virtual {v0}, Ly0/b0;->q()I

    add-int/lit8 v16, v16, -0x1

    goto :goto_f

    :cond_16
    const/4 v0, 0x1

    :goto_10
    if-nez v9, :cond_18

    if-nez v30, :cond_18

    if-nez v1, :cond_18

    if-nez p1, :cond_18

    move/from16 v2, v23

    if-nez v2, :cond_19

    if-nez v0, :cond_17

    goto :goto_11

    :cond_17
    move-object/from16 v14, p0

    goto :goto_13

    :cond_18
    move/from16 v2, v23

    :cond_19
    :goto_11
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "Inconsistent stbl box for track "

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v14, p0

    iget v15, v14, Lm2/s;->a:I

    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v15, ": remainingSynchronizationSamples "

    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, ", remainingSamplesAtTimestampDelta "

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v9, v30

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, ", remainingSamplesInChunk "

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", remainingTimestampDeltaChanges "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v9, p1

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", remainingSamplesAtTimestampOffset "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v0, :cond_1a

    const-string v0, ", ctts invalid"

    goto :goto_12

    :cond_1a
    const-string v0, ""

    :goto_12
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :goto_13
    move v0, v3

    move-object v2, v4

    move-object v3, v6

    move v4, v11

    move-wide v15, v12

    move-object v12, v7

    move-object v13, v8

    :goto_14
    const-wide/32 v7, 0xf4240

    iget-wide v9, v14, Lm2/s;->c:J

    move-wide v5, v15

    invoke-static/range {v5 .. v10}, Ly0/n0;->S0(JJJ)J

    move-result-wide v7

    iget-object v1, v14, Lm2/s;->h:[J

    const-wide/32 v10, 0xf4240

    if-nez v1, :cond_1b

    iget-wide v0, v14, Lm2/s;->c:J

    invoke-static {v12, v10, v11, v0, v1}, Ly0/n0;->T0([JJJ)V

    new-instance v9, Lm2/v;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v0 .. v8}, Lm2/v;-><init>(Lm2/s;[J[II[J[IJ)V

    return-object v9

    :cond_1b
    array-length v1, v1

    const/4 v5, 0x1

    if-ne v1, v5, :cond_1e

    iget v1, v14, Lm2/s;->b:I

    if-ne v1, v5, :cond_1e

    array-length v1, v12

    const/4 v5, 0x2

    if-lt v1, v5, :cond_1e

    iget-object v1, v14, Lm2/s;->i:[J

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [J

    const/4 v5, 0x0

    aget-wide v21, v1, v5

    iget-object v1, v14, Lm2/s;->h:[J

    aget-wide v23, v1, v5

    iget-wide v5, v14, Lm2/s;->c:J

    iget-wide v7, v14, Lm2/s;->d:J

    move-wide/from16 v25, v5

    move-wide/from16 v27, v7

    invoke-static/range {v23 .. v28}, Ly0/n0;->S0(JJJ)J

    move-result-wide v5

    add-long v23, v21, v5

    move-object v5, v12

    move-wide v6, v15

    move-wide/from16 v8, v21

    move/from16 v25, v0

    move-wide v0, v10

    move-wide/from16 v10, v23

    invoke-static/range {v5 .. v11}, Lm2/b;->b([JJJJ)Z

    move-result v5

    if-eqz v5, :cond_1d

    sub-long v6, v15, v23

    const/4 v5, 0x0

    aget-wide v8, v12, v5

    sub-long v26, v21, v8

    iget-object v5, v14, Lm2/s;->f:Landroidx/media3/common/a;

    iget v5, v5, Landroidx/media3/common/a;->C:I

    int-to-long v8, v5

    iget-wide v10, v14, Lm2/s;->c:J

    move-wide/from16 v28, v8

    move-wide/from16 v30, v10

    invoke-static/range {v26 .. v31}, Ly0/n0;->S0(JJJ)J

    move-result-wide v10

    iget-object v5, v14, Lm2/s;->f:Landroidx/media3/common/a;

    iget v5, v5, Landroidx/media3/common/a;->C:I

    int-to-long v8, v5

    iget-wide v0, v14, Lm2/s;->c:J

    move/from16 p1, v4

    move-wide v4, v10

    move-wide v10, v0

    invoke-static/range {v6 .. v11}, Ly0/n0;->S0(JJJ)J

    move-result-wide v0

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-nez v8, :cond_1c

    cmp-long v8, v0, v6

    if-eqz v8, :cond_1f

    :cond_1c
    const-wide/32 v6, 0x7fffffff

    cmp-long v8, v4, v6

    if-gtz v8, :cond_1f

    cmp-long v6, v0, v6

    if-gtz v6, :cond_1f

    long-to-int v4, v4

    move-object/from16 v5, p2

    iput v4, v5, Lv1/e0;->a:I

    long-to-int v0, v0

    iput v0, v5, Lv1/e0;->b:I

    iget-wide v0, v14, Lm2/s;->c:J

    const-wide/32 v4, 0xf4240

    invoke-static {v12, v4, v5, v0, v1}, Ly0/n0;->T0([JJJ)V

    iget-object v0, v14, Lm2/s;->h:[J

    const/4 v1, 0x0

    aget-wide v4, v0, v1

    const-wide/32 v6, 0xf4240

    iget-wide v8, v14, Lm2/s;->d:J

    invoke-static/range {v4 .. v9}, Ly0/n0;->S0(JJJ)J

    move-result-wide v7

    new-instance v9, Lm2/v;

    move-object v0, v9

    move-object/from16 v1, p0

    move/from16 v4, p1

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v0 .. v8}, Lm2/v;-><init>(Lm2/s;[J[II[J[IJ)V

    return-object v9

    :cond_1d
    :goto_15
    move/from16 p1, v4

    goto :goto_16

    :cond_1e
    move/from16 v25, v0

    goto :goto_15

    :cond_1f
    :goto_16
    iget-object v0, v14, Lm2/s;->h:[J

    array-length v1, v0

    const/4 v4, 0x1

    if-ne v1, v4, :cond_21

    const/4 v1, 0x0

    aget-wide v4, v0, v1

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-nez v4, :cond_21

    iget-object v0, v14, Lm2/s;->i:[J

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    aget-wide v4, v0, v1

    const/4 v6, 0x0

    :goto_17
    array-length v0, v12

    if-ge v6, v0, :cond_20

    aget-wide v0, v12, v6

    sub-long v17, v0, v4

    const-wide/32 v19, 0xf4240

    iget-wide v0, v14, Lm2/s;->c:J

    move-wide/from16 v21, v0

    invoke-static/range {v17 .. v22}, Ly0/n0;->S0(JJJ)J

    move-result-wide v0

    aput-wide v0, v12, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_17

    :cond_20
    sub-long v17, v15, v4

    const-wide/32 v19, 0xf4240

    iget-wide v0, v14, Lm2/s;->c:J

    move-wide/from16 v21, v0

    invoke-static/range {v17 .. v22}, Ly0/n0;->S0(JJJ)J

    move-result-wide v7

    new-instance v9, Lm2/v;

    move-object v0, v9

    move-object/from16 v1, p0

    move/from16 v4, p1

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v0 .. v8}, Lm2/v;-><init>(Lm2/s;[J[II[J[IJ)V

    return-object v9

    :cond_21
    iget v1, v14, Lm2/s;->b:I

    const/4 v4, 0x1

    if-ne v1, v4, :cond_22

    const/4 v10, 0x1

    goto :goto_18

    :cond_22
    const/4 v10, 0x0

    :goto_18
    array-length v1, v0

    new-array v1, v1, [I

    array-length v0, v0

    new-array v0, v0, [I

    iget-object v4, v14, Lm2/s;->i:[J

    invoke-static {v4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [J

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_19
    iget-object v9, v14, Lm2/s;->h:[J

    array-length v11, v9

    if-ge v5, v11, :cond_26

    move-object v11, v2

    move-object v15, v3

    aget-wide v2, v4, v5

    const-wide/16 v21, -0x1

    cmp-long v16, v2, v21

    if-eqz v16, :cond_25

    aget-wide v26, v9, v5

    move/from16 v16, v8

    iget-wide v8, v14, Lm2/s;->c:J

    move/from16 p2, v6

    move/from16 v21, v7

    iget-wide v6, v14, Lm2/s;->d:J

    move-wide/from16 v28, v8

    move-wide/from16 v30, v6

    invoke-static/range {v26 .. v31}, Ly0/n0;->S0(JJJ)J

    move-result-wide v6

    const/4 v8, 0x1

    invoke-static {v12, v2, v3, v8, v8}, Ly0/n0;->g([JJZZ)I

    move-result v9

    aput v9, v1, v5

    add-long/2addr v2, v6

    const/4 v6, 0x0

    invoke-static {v12, v2, v3, v10, v6}, Ly0/n0;->d([JJZZ)I

    move-result v2

    aput v2, v0, v5

    :goto_1a
    aget v2, v1, v5

    aget v3, v0, v5

    if-ge v2, v3, :cond_23

    aget v7, v13, v2

    and-int/2addr v7, v8

    if-nez v7, :cond_23

    add-int/lit8 v2, v2, 0x1

    aput v2, v1, v5

    goto :goto_1a

    :cond_23
    sub-int v7, v3, v2

    add-int v7, v21, v7

    move/from16 v9, v16

    if-eq v9, v2, :cond_24

    move v2, v8

    goto :goto_1b

    :cond_24
    move v2, v6

    :goto_1b
    or-int v2, p2, v2

    goto :goto_1c

    :cond_25
    move/from16 p2, v6

    move/from16 v21, v7

    move v9, v8

    const/4 v6, 0x0

    const/4 v8, 0x1

    move/from16 v2, p2

    move v3, v9

    :goto_1c
    add-int/lit8 v5, v5, 0x1

    move v6, v2

    move v8, v3

    move-object v2, v11

    move-object v3, v15

    goto :goto_19

    :cond_26
    move-object v11, v2

    move-object v15, v3

    move/from16 p2, v6

    move/from16 v3, v25

    const/4 v6, 0x0

    const/4 v8, 0x1

    if-eq v7, v3, :cond_27

    goto :goto_1d

    :cond_27
    move v8, v6

    :goto_1d
    or-int v2, p2, v8

    if-eqz v2, :cond_28

    new-array v3, v7, [J

    goto :goto_1e

    :cond_28
    move-object v3, v11

    :goto_1e
    if-eqz v2, :cond_29

    new-array v4, v7, [I

    goto :goto_1f

    :cond_29
    move-object v4, v15

    :goto_1f
    if-eqz v2, :cond_2a

    move v5, v6

    goto :goto_20

    :cond_2a
    move/from16 v5, p1

    :goto_20
    if-eqz v2, :cond_2b

    new-array v8, v7, [I

    goto :goto_21

    :cond_2b
    move-object v8, v13

    :goto_21
    new-array v7, v7, [J

    move/from16 p2, v5

    move-object/from16 p1, v15

    const-wide/16 v9, 0x0

    move v15, v6

    :goto_22
    iget-object v5, v14, Lm2/s;->h:[J

    array-length v5, v5

    if-ge v6, v5, :cond_31

    iget-object v5, v14, Lm2/s;->i:[J

    aget-wide v16, v5, v6

    aget v5, v1, v6

    move-object/from16 v18, v1

    aget v1, v0, v6

    move-object/from16 v27, v0

    if-eqz v2, :cond_2c

    sub-int v0, v1, v5

    invoke-static {v11, v5, v3, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object/from16 v28, v11

    move-object/from16 v11, p1

    invoke-static {v11, v5, v4, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v13, v5, v8, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_23

    :cond_2c
    move-object/from16 v28, v11

    move-object/from16 v11, p1

    :goto_23
    move/from16 v0, p2

    :goto_24
    if-ge v5, v1, :cond_30

    const-wide/32 v23, 0xf4240

    move/from16 v29, v0

    move/from16 p1, v1

    iget-wide v0, v14, Lm2/s;->d:J

    move-wide/from16 v21, v9

    move-wide/from16 v25, v0

    invoke-static/range {v21 .. v26}, Ly0/n0;->S0(JJJ)J

    move-result-wide v0

    aget-wide v21, v12, v5

    sub-long v30, v21, v16

    const-wide/32 v32, 0xf4240

    move-object/from16 v21, v12

    move-object/from16 v22, v13

    iget-wide v12, v14, Lm2/s;->c:J

    move-wide/from16 v34, v12

    invoke-static/range {v30 .. v35}, Ly0/n0;->S0(JJJ)J

    move-result-wide v12

    move-object/from16 v30, v8

    iget v8, v14, Lm2/s;->b:I

    invoke-static {v8}, Lm2/b;->c(I)Z

    move-result v8

    move-wide/from16 v23, v9

    if-eqz v8, :cond_2d

    const-wide/16 v8, 0x0

    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    goto :goto_25

    :cond_2d
    const-wide/16 v8, 0x0

    :goto_25
    add-long/2addr v0, v12

    aput-wide v0, v7, v15

    if-eqz v2, :cond_2e

    aget v0, v4, v15

    move/from16 v1, v29

    if-le v0, v1, :cond_2f

    aget v0, v11, v5

    goto :goto_26

    :cond_2e
    move/from16 v1, v29

    :cond_2f
    move v0, v1

    :goto_26
    add-int/lit8 v15, v15, 0x1

    add-int/lit8 v5, v5, 0x1

    move/from16 v1, p1

    move-object/from16 v12, v21

    move-object/from16 v13, v22

    move-wide/from16 v9, v23

    move-object/from16 v8, v30

    goto :goto_24

    :cond_30
    move v1, v0

    move-object/from16 v30, v8

    move-wide/from16 v23, v9

    move-object/from16 v21, v12

    move-object/from16 v22, v13

    const-wide/16 v8, 0x0

    iget-object v0, v14, Lm2/s;->h:[J

    aget-wide v12, v0, v6

    add-long v12, v23, v12

    add-int/lit8 v6, v6, 0x1

    move/from16 p2, v1

    move-object/from16 p1, v11

    move-wide v9, v12

    move-object/from16 v1, v18

    move-object/from16 v12, v21

    move-object/from16 v13, v22

    move-object/from16 v0, v27

    move-object/from16 v11, v28

    move-object/from16 v8, v30

    goto/16 :goto_22

    :cond_31
    move-object/from16 v30, v8

    move-wide/from16 v23, v9

    const-wide/32 v0, 0xf4240

    iget-wide v5, v14, Lm2/s;->d:J

    move-wide/from16 v21, v23

    move-wide/from16 v23, v0

    move-wide/from16 v25, v5

    invoke-static/range {v21 .. v26}, Ly0/n0;->S0(JJJ)J

    move-result-wide v8

    new-instance v10, Lm2/v;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object v2, v3

    move-object v3, v4

    move/from16 v4, p2

    move-object v5, v7

    move-object/from16 v6, v30

    move-wide v7, v8

    invoke-direct/range {v0 .. v8}, Lm2/v;-><init>(Lm2/s;[J[II[J[IJ)V

    return-object v10

    :cond_32
    const-string v0, "Track has no sample table size information"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0
.end method

.method private static x(Ly0/b0;IILjava/lang/String;Landroidx/media3/common/DrmInitData;Z)Lm2/b$d;
    .locals 18

    .prologue
    move-object/from16 v10, p0

    move/from16 v11, p1

    const/16 v0, 0xc

    invoke-virtual {v10, v0}, Ly0/b0;->U(I)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v12

    new-instance v13, Lm2/b$d;

    invoke-direct {v13, v12}, Lm2/b$d;-><init>(I)V

    const/4 v14, 0x0

    move v15, v14

    :goto_0
    if-ge v15, v12, :cond_9

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->f()I

    move-result v9

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v16

    if-lez v16, :cond_0

    const/4 v0, 0x1

    goto :goto_1

    :cond_0
    move v0, v14

    :goto_1
    const-string v1, "childAtomSize must be positive"

    invoke-static {v0, v1}, Lv1/u;->a(ZLjava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Ly0/b0;->q()I

    move-result v1

    const v0, 0x61766331

    if-eq v1, v0, :cond_1

    const v0, 0x61766333

    if-eq v1, v0, :cond_1

    const v0, 0x656e6376

    if-eq v1, v0, :cond_1

    const v0, 0x6d317620

    if-eq v1, v0, :cond_1

    const v0, 0x6d703476

    if-eq v1, v0, :cond_1

    const v0, 0x68766331

    if-eq v1, v0, :cond_1

    const v0, 0x68657631

    if-eq v1, v0, :cond_1

    const v0, 0x73323633

    if-eq v1, v0, :cond_1

    const v0, 0x48323633

    if-eq v1, v0, :cond_1

    const v0, 0x76703038

    if-eq v1, v0, :cond_1

    const v0, 0x76703039

    if-eq v1, v0, :cond_1

    const v0, 0x61763031

    if-eq v1, v0, :cond_1

    const v0, 0x64766176

    if-eq v1, v0, :cond_1

    const v0, 0x64766131

    if-eq v1, v0, :cond_1

    const v0, 0x64766865

    if-eq v1, v0, :cond_1

    const v0, 0x64766831

    if-ne v1, v0, :cond_2

    :cond_1
    move/from16 v17, v9

    goto/16 :goto_5

    :cond_2
    const v0, 0x6d703461

    if-eq v1, v0, :cond_8

    const v0, 0x656e6361

    if-eq v1, v0, :cond_8

    const v0, 0x61632d33

    if-eq v1, v0, :cond_8

    const v0, 0x65632d33

    if-eq v1, v0, :cond_8

    const v0, 0x61632d34

    if-eq v1, v0, :cond_8

    const v0, 0x6d6c7061

    if-eq v1, v0, :cond_8

    const v0, 0x64747363

    if-eq v1, v0, :cond_8

    const v0, 0x64747365

    if-eq v1, v0, :cond_8

    const v0, 0x64747368

    if-eq v1, v0, :cond_8

    const v0, 0x6474736c

    if-eq v1, v0, :cond_8

    const v0, 0x64747378

    if-eq v1, v0, :cond_8

    const v0, 0x73616d72

    if-eq v1, v0, :cond_8

    const v0, 0x73617762

    if-eq v1, v0, :cond_8

    const v0, 0x6c70636d

    if-eq v1, v0, :cond_8

    const v0, 0x736f7774

    if-eq v1, v0, :cond_8

    const v0, 0x74776f73

    if-eq v1, v0, :cond_8

    const v0, 0x2e6d7032

    if-eq v1, v0, :cond_8

    const v0, 0x2e6d7033

    if-eq v1, v0, :cond_8

    const v0, 0x6d686131

    if-eq v1, v0, :cond_8

    const v0, 0x6d686d31

    if-eq v1, v0, :cond_8

    const v0, 0x616c6163

    if-eq v1, v0, :cond_8

    const v0, 0x616c6177

    if-eq v1, v0, :cond_8

    const v0, 0x756c6177

    if-eq v1, v0, :cond_8

    const v0, 0x4f707573

    if-eq v1, v0, :cond_8

    const v0, 0x664c6143

    if-ne v1, v0, :cond_3

    goto :goto_4

    :cond_3
    const v0, 0x54544d4c

    if-eq v1, v0, :cond_7

    const v0, 0x74783367

    if-eq v1, v0, :cond_7

    const v0, 0x77767474

    if-eq v1, v0, :cond_7

    const v0, 0x73747070

    if-eq v1, v0, :cond_7

    const v0, 0x63363038

    if-ne v1, v0, :cond_4

    goto :goto_3

    :cond_4
    const v0, 0x6d657474

    if-ne v1, v0, :cond_6

    invoke-static {v10, v1, v9, v11, v13}, Lm2/b;->q(Ly0/b0;IIILm2/b$d;)V

    :cond_5
    :goto_2
    move/from16 v17, v9

    goto :goto_6

    :cond_6
    const v0, 0x63616d6d

    if-ne v1, v0, :cond_5

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {v0, v11}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object v0

    const-string v1, "application/x-camera-motion"

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    iput-object v0, v13, Lm2/b$d;->b:Landroidx/media3/common/a;

    goto :goto_2

    :cond_7
    :goto_3
    move-object/from16 v0, p0

    move v2, v9

    move/from16 v3, v16

    move/from16 v4, p1

    move-object/from16 v5, p3

    move-object v6, v13

    invoke-static/range {v0 .. v6}, Lm2/b;->y(Ly0/b0;IIIILjava/lang/String;Lm2/b$d;)V

    goto :goto_2

    :cond_8
    :goto_4
    move-object/from16 v0, p0

    move v2, v9

    move/from16 v3, v16

    move/from16 v4, p1

    move-object/from16 v5, p3

    move/from16 v6, p5

    move-object/from16 v7, p4

    move-object v8, v13

    move/from16 v17, v9

    move v9, v15

    invoke-static/range {v0 .. v9}, Lm2/b;->g(Ly0/b0;IIIILjava/lang/String;ZLandroidx/media3/common/DrmInitData;Lm2/b$d;I)V

    goto :goto_6

    :goto_5
    move-object/from16 v0, p0

    move/from16 v2, v17

    move/from16 v3, v16

    move/from16 v4, p1

    move/from16 v5, p2

    move-object/from16 v6, p4

    move-object v7, v13

    move v8, v15

    invoke-static/range {v0 .. v8}, Lm2/b;->E(Ly0/b0;IIIIILandroidx/media3/common/DrmInitData;Lm2/b$d;I)V

    :goto_6
    add-int v9, v17, v16

    invoke-virtual {v10, v9}, Ly0/b0;->U(I)V

    add-int/lit8 v15, v15, 0x1

    goto/16 :goto_0

    :cond_9
    return-object v13
.end method

.method private static y(Ly0/b0;IIIILjava/lang/String;Lm2/b$d;)V
    .locals 4

    .prologue
    add-int/lit8 p2, p2, 0x10

    invoke-virtual {p0, p2}, Ly0/b0;->U(I)V

    const p2, 0x54544d4c

    const-string v0, "application/ttml+xml"

    const/4 v1, 0x0

    const-wide v2, 0x7fffffffffffffffL

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const p2, 0x74783367

    if-ne p1, p2, :cond_1

    add-int/lit8 p3, p3, -0x10

    new-array p1, p3, [B

    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2, p3}, Ly0/b0;->l([BII)V

    invoke-static {p1}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v1

    const-string v0, "application/x-quicktime-tx3g"

    goto :goto_0

    :cond_1
    const p0, 0x77767474

    if-ne p1, p0, :cond_2

    const-string v0, "application/x-mp4-vtt"

    goto :goto_0

    :cond_2
    const p0, 0x73747070

    if-ne p1, p0, :cond_3

    const-wide/16 v2, 0x0

    goto :goto_0

    :cond_3
    const p0, 0x63363038

    if-ne p1, p0, :cond_4

    const/4 p0, 0x1

    iput p0, p6, Lm2/b$d;->d:I

    const-string v0, "application/x-mp4-cea-608"

    :goto_0
    new-instance p0, Landroidx/media3/common/a$b;

    invoke-direct {p0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {p0, p4}, Landroidx/media3/common/a$b;->Z(I)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0, p5}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0, v2, v3}, Landroidx/media3/common/a$b;->s0(J)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0, v1}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p0

    iput-object p0, p6, Lm2/b$d;->b:Landroidx/media3/common/a;

    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0
.end method

.method private static z(Ly0/b0;)Lm2/b$g;
    .locals 12

    .prologue
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ly0/b0;->U(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-static {v1}, Lm2/a;->c(I)I

    move-result v1

    const/16 v2, 0x10

    if-nez v1, :cond_0

    move v3, v0

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    invoke-virtual {p0, v3}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v3

    const/4 v4, 0x4

    invoke-virtual {p0, v4}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->f()I

    move-result v5

    if-nez v1, :cond_1

    move v0, v4

    :cond_1
    const/4 v6, 0x0

    move v7, v6

    :goto_1
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v7, v0, :cond_5

    invoke-virtual {p0}, Ly0/b0;->e()[B

    move-result-object v10

    add-int v11, v5, v7

    aget-byte v10, v10, v11

    const/4 v11, -0x1

    if-eq v10, v11, :cond_4

    if-nez v1, :cond_2

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v0

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Ly0/b0;->M()J

    move-result-wide v0

    :goto_2
    const-wide/16 v10, 0x0

    cmp-long v5, v0, v10

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    move-wide v8, v0

    goto :goto_3

    :cond_4
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_5
    invoke-virtual {p0, v0}, Ly0/b0;->V(I)V

    :goto_3
    invoke-virtual {p0, v2}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v0

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v1

    invoke-virtual {p0, v4}, Ly0/b0;->V(I)V

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result v2

    invoke-virtual {p0}, Ly0/b0;->q()I

    move-result p0

    const/high16 v4, -0x10000

    const/high16 v5, 0x10000

    if-nez v0, :cond_6

    if-ne v1, v5, :cond_6

    if-ne v2, v4, :cond_6

    if-nez p0, :cond_6

    const/16 v6, 0x5a

    goto :goto_4

    :cond_6
    if-nez v0, :cond_7

    if-ne v1, v4, :cond_7

    if-ne v2, v5, :cond_7

    if-nez p0, :cond_7

    const/16 v6, 0x10e

    goto :goto_4

    :cond_7
    if-ne v0, v4, :cond_8

    if-nez v1, :cond_8

    if-nez v2, :cond_8

    if-ne p0, v4, :cond_8

    const/16 v6, 0xb4

    :cond_8
    :goto_4
    new-instance p0, Lm2/b$g;

    invoke-direct {p0, v3, v8, v9, v6}, Lm2/b$g;-><init>(IJI)V

    return-object p0
.end method
