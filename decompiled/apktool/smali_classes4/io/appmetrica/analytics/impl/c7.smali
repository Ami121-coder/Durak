.class public final Lio/appmetrica/analytics/impl/c7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/le;

.field public final b:Lio/appmetrica/analytics/impl/k7;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lio/appmetrica/analytics/impl/c7;-><init>(Lio/appmetrica/analytics/impl/le;Lio/appmetrica/analytics/impl/k7;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/le;Lio/appmetrica/analytics/impl/k7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/c7;->a:Lio/appmetrica/analytics/impl/le;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/c7;->b:Lio/appmetrica/analytics/impl/k7;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/le;Lio/appmetrica/analytics/impl/k7;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/le;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/le;-><init>()V

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    new-instance p2, Lio/appmetrica/analytics/impl/k7;

    const/4 p3, 0x0

    const/4 p4, 0x1

    invoke-direct {p2, p3, p4, p3}, Lio/appmetrica/analytics/impl/k7;-><init>(Lio/appmetrica/analytics/impl/le;ILkotlin/jvm/internal/i;)V

    :cond_1
    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/impl/c7;-><init>(Lio/appmetrica/analytics/impl/le;Lio/appmetrica/analytics/impl/k7;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/n7;)Lio/appmetrica/analytics/impl/e7;
    .locals 26

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    new-instance v2, Lio/appmetrica/analytics/impl/n7;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/n7;-><init>()V

    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->a:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v5, v2, Lio/appmetrica/analytics/impl/n7;->a:I

    if-eq v3, v5, :cond_0

    move-object v8, v4

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->b:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->b:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    move-object v9, v3

    goto :goto_1

    :cond_1
    const/4 v9, 0x0

    :goto_1
    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->c:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->c:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    move-object v10, v3

    goto :goto_2

    :cond_2
    const/4 v10, 0x0

    :goto_2
    iget-wide v3, v1, Lio/appmetrica/analytics/impl/n7;->d:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    iget-wide v11, v2, Lio/appmetrica/analytics/impl/n7;->d:J

    cmp-long v3, v3, v11

    if-eqz v3, :cond_3

    move-object v11, v5

    goto :goto_3

    :cond_3
    const/4 v11, 0x0

    :goto_3
    iget-object v3, v0, Lio/appmetrica/analytics/impl/c7;->b:Lio/appmetrica/analytics/impl/k7;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/n7;->e:Lio/appmetrica/analytics/impl/o7;

    invoke-virtual {v3, v4}, Lio/appmetrica/analytics/impl/k7;->a(Lio/appmetrica/analytics/impl/o7;)Lio/appmetrica/analytics/impl/j7;

    move-result-object v12

    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->f:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->f:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    move-object v13, v3

    goto :goto_4

    :cond_4
    const/4 v13, 0x0

    :goto_4
    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->g:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->g:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    move-object v14, v3

    goto :goto_5

    :cond_5
    const/4 v14, 0x0

    :goto_5
    iget-wide v3, v1, Lio/appmetrica/analytics/impl/n7;->h:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    iget-wide v6, v2, Lio/appmetrica/analytics/impl/n7;->h:J

    cmp-long v3, v3, v6

    if-eqz v3, :cond_6

    goto :goto_6

    :cond_6
    const/4 v5, 0x0

    :goto_6
    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->i:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v6, v2, Lio/appmetrica/analytics/impl/n7;->i:I

    if-eq v3, v6, :cond_7

    move-object/from16 v16, v4

    goto :goto_7

    :cond_7
    const/16 v16, 0x0

    :goto_7
    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->j:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v6, v2, Lio/appmetrica/analytics/impl/n7;->j:I

    if-eq v3, v6, :cond_8

    move-object/from16 v17, v4

    goto :goto_8

    :cond_8
    const/16 v17, 0x0

    :goto_8
    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->k:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->k:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    move-object/from16 v18, v3

    goto :goto_9

    :cond_9
    const/16 v18, 0x0

    :goto_9
    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->l:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v6, v2, Lio/appmetrica/analytics/impl/n7;->l:I

    if-eq v3, v6, :cond_a

    goto :goto_a

    :cond_a
    const/4 v4, 0x0

    :goto_a
    if-eqz v4, :cond_b

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/impl/J8;->a(Ljava/lang/Integer;)Lio/appmetrica/analytics/impl/J8;

    move-result-object v3

    move-object/from16 v19, v3

    goto :goto_b

    :cond_b
    const/16 v19, 0x0

    :goto_b
    iget-object v3, v1, Lio/appmetrica/analytics/impl/n7;->m:Ljava/lang/String;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/n7;->m:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_c

    move-object/from16 v20, v3

    goto :goto_c

    :cond_c
    const/16 v20, 0x0

    :goto_c
    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->n:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v6, v2, Lio/appmetrica/analytics/impl/n7;->n:I

    if-eq v3, v6, :cond_d

    goto :goto_d

    :cond_d
    const/4 v4, 0x0

    :goto_d
    if-eqz v4, :cond_e

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v3}, Lio/appmetrica/analytics/impl/ea;->a(Ljava/lang/Integer;)Lio/appmetrica/analytics/impl/ea;

    move-result-object v3

    move-object/from16 v21, v3

    goto :goto_e

    :cond_e
    const/16 v21, 0x0

    :goto_e
    iget v3, v1, Lio/appmetrica/analytics/impl/n7;->o:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v6, v2, Lio/appmetrica/analytics/impl/n7;->o:I

    if-eq v3, v6, :cond_f

    goto :goto_f

    :cond_f
    const/4 v4, 0x0

    :goto_f
    if-eqz v4, :cond_12

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {}, Lio/appmetrica/analytics/impl/n9;->values()[Lio/appmetrica/analytics/impl/n9;

    move-result-object v4

    array-length v6, v4

    const/4 v7, 0x0

    :goto_10
    if-ge v7, v6, :cond_11

    aget-object v15, v4, v7

    move-object/from16 v23, v4

    iget v4, v15, Lio/appmetrica/analytics/impl/n9;->a:I

    if-ne v4, v3, :cond_10

    move-object v3, v15

    goto :goto_11

    :cond_10
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v4, v23

    goto :goto_10

    :cond_11
    sget-object v3, Lio/appmetrica/analytics/impl/n9;->b:Lio/appmetrica/analytics/impl/n9;

    goto :goto_11

    :cond_12
    const/4 v3, 0x0

    :goto_11
    iget-object v4, v0, Lio/appmetrica/analytics/impl/c7;->a:Lio/appmetrica/analytics/impl/le;

    iget v6, v1, Lio/appmetrica/analytics/impl/n7;->p:I

    invoke-virtual {v4, v6}, Lio/appmetrica/analytics/impl/le;->a(I)Ljava/lang/Boolean;

    move-result-object v23

    iget v4, v1, Lio/appmetrica/analytics/impl/n7;->q:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget v7, v2, Lio/appmetrica/analytics/impl/n7;->q:I

    if-eq v4, v7, :cond_13

    move-object/from16 v24, v6

    goto :goto_12

    :cond_13
    const/16 v24, 0x0

    :goto_12
    iget-object v1, v1, Lio/appmetrica/analytics/impl/n7;->r:[B

    iget-object v2, v2, Lio/appmetrica/analytics/impl/n7;->r:[B

    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    if-nez v2, :cond_14

    move-object/from16 v25, v1

    goto :goto_13

    :cond_14
    const/16 v25, 0x0

    :goto_13
    new-instance v1, Lio/appmetrica/analytics/impl/e7;

    move-object v7, v1

    move-object v15, v5

    move-object/from16 v22, v3

    invoke-direct/range {v7 .. v25}, Lio/appmetrica/analytics/impl/e7;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lio/appmetrica/analytics/impl/j7;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lio/appmetrica/analytics/impl/J8;Ljava/lang/String;Lio/appmetrica/analytics/impl/ea;Lio/appmetrica/analytics/impl/n9;Ljava/lang/Boolean;Ljava/lang/Integer;[B)V

    return-object v1
.end method

.method public final a(Lio/appmetrica/analytics/impl/e7;)Lio/appmetrica/analytics/impl/n7;
    .locals 3

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/n7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/n7;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->a:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->a:I

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->b:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->correctIllFormedString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->b:Ljava/lang/String;

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->c:Ljava/lang/String;

    if-eqz v1, :cond_2

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->correctIllFormedString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->c:Ljava/lang/String;

    :cond_2
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->d:Ljava/lang/Long;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/n7;->d:J

    :cond_3
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->e:Lio/appmetrica/analytics/impl/j7;

    if-eqz v1, :cond_4

    iget-object v2, p0, Lio/appmetrica/analytics/impl/c7;->b:Lio/appmetrica/analytics/impl/k7;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/k7;->a(Lio/appmetrica/analytics/impl/j7;)Lio/appmetrica/analytics/impl/o7;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->e:Lio/appmetrica/analytics/impl/o7;

    :cond_4
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->f:Ljava/lang/String;

    if-eqz v1, :cond_5

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->f:Ljava/lang/String;

    :cond_5
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->g:Ljava/lang/String;

    if-eqz v1, :cond_6

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->g:Ljava/lang/String;

    :cond_6
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->h:Ljava/lang/Long;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/n7;->h:J

    :cond_7
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->i:Ljava/lang/Integer;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->i:I

    :cond_8
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->j:Ljava/lang/Integer;

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->j:I

    :cond_9
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->k:Ljava/lang/String;

    if-eqz v1, :cond_a

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->k:Ljava/lang/String;

    :cond_a
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->l:Lio/appmetrica/analytics/impl/J8;

    if-eqz v1, :cond_b

    iget v1, v1, Lio/appmetrica/analytics/impl/J8;->a:I

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->l:I

    :cond_b
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->m:Ljava/lang/String;

    if-eqz v1, :cond_c

    iput-object v1, v0, Lio/appmetrica/analytics/impl/n7;->m:Ljava/lang/String;

    :cond_c
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->n:Lio/appmetrica/analytics/impl/ea;

    if-eqz v1, :cond_d

    iget v1, v1, Lio/appmetrica/analytics/impl/ea;->a:I

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->n:I

    :cond_d
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->o:Lio/appmetrica/analytics/impl/n9;

    if-eqz v1, :cond_e

    iget v1, v1, Lio/appmetrica/analytics/impl/n9;->a:I

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->o:I

    :cond_e
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->p:Ljava/lang/Boolean;

    if-eqz v1, :cond_f

    iget-object v2, p0, Lio/appmetrica/analytics/impl/c7;->a:Lio/appmetrica/analytics/impl/le;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/le;->a(Ljava/lang/Boolean;)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->p:I

    :cond_f
    iget-object v1, p1, Lio/appmetrica/analytics/impl/e7;->q:Ljava/lang/Integer;

    if-eqz v1, :cond_10

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/n7;->q:I

    :cond_10
    iget-object p1, p1, Lio/appmetrica/analytics/impl/e7;->r:[B

    if-eqz p1, :cond_11

    iput-object p1, v0, Lio/appmetrica/analytics/impl/n7;->r:[B

    :cond_11
    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/e7;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/c7;->a(Lio/appmetrica/analytics/impl/e7;)Lio/appmetrica/analytics/impl/n7;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/n7;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/c7;->a(Lio/appmetrica/analytics/impl/n7;)Lio/appmetrica/analytics/impl/e7;

    move-result-object p1

    return-object p1
.end method
