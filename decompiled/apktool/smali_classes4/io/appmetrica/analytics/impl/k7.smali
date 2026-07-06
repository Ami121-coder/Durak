.class public final Lio/appmetrica/analytics/impl/k7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/le;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lio/appmetrica/analytics/impl/k7;-><init>(Lio/appmetrica/analytics/impl/le;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/le;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/k7;->a:Lio/appmetrica/analytics/impl/le;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/le;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/le;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/le;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/k7;-><init>(Lio/appmetrica/analytics/impl/le;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/o7;)Lio/appmetrica/analytics/impl/j7;
    .locals 14

    .prologue
    if-nez p1, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/j7;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v10}, Lio/appmetrica/analytics/impl/j7;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    :cond_0
    new-instance v0, Lio/appmetrica/analytics/impl/o7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/o7;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/k7;->a:Lio/appmetrica/analytics/impl/le;

    iget v2, p1, Lio/appmetrica/analytics/impl/o7;->a:I

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/le;->a(I)Ljava/lang/Boolean;

    move-result-object v4

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/o7;->c:D

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    iget-wide v5, v0, Lio/appmetrica/analytics/impl/o7;->c:D

    cmpg-double v1, v1, v5

    const/4 v2, 0x0

    const/4 v5, 0x1

    if-nez v1, :cond_1

    move v1, v5

    goto :goto_0

    :cond_1
    move v1, v2

    :goto_0
    const/4 v6, 0x0

    if-nez v1, :cond_2

    move-object v1, v3

    goto :goto_1

    :cond_2
    move-object v1, v6

    :goto_1
    iget-wide v7, p1, Lio/appmetrica/analytics/impl/o7;->b:D

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    iget-wide v9, v0, Lio/appmetrica/analytics/impl/o7;->b:D

    cmpg-double v7, v7, v9

    if-nez v7, :cond_3

    move v2, v5

    :cond_3
    if-nez v2, :cond_4

    move-object v5, v3

    goto :goto_2

    :cond_4
    move-object v5, v6

    :goto_2
    iget-wide v2, p1, Lio/appmetrica/analytics/impl/o7;->h:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    iget-wide v8, v0, Lio/appmetrica/analytics/impl/o7;->h:J

    cmp-long v2, v2, v8

    if-eqz v2, :cond_5

    move-object v11, v7

    goto :goto_3

    :cond_5
    move-object v11, v6

    :goto_3
    iget v2, p1, Lio/appmetrica/analytics/impl/o7;->f:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v7, v0, Lio/appmetrica/analytics/impl/o7;->f:I

    if-eq v2, v7, :cond_6

    move-object v9, v3

    goto :goto_4

    :cond_6
    move-object v9, v6

    :goto_4
    iget v2, p1, Lio/appmetrica/analytics/impl/o7;->e:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v7, v0, Lio/appmetrica/analytics/impl/o7;->e:I

    if-eq v2, v7, :cond_7

    move-object v8, v3

    goto :goto_5

    :cond_7
    move-object v8, v6

    :goto_5
    iget v2, p1, Lio/appmetrica/analytics/impl/o7;->g:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v7, v0, Lio/appmetrica/analytics/impl/o7;->g:I

    if-eq v2, v7, :cond_8

    move-object v10, v3

    goto :goto_6

    :cond_8
    move-object v10, v6

    :goto_6
    iget v2, p1, Lio/appmetrica/analytics/impl/o7;->d:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v7, v0, Lio/appmetrica/analytics/impl/o7;->d:I

    if-eq v2, v7, :cond_9

    move-object v7, v3

    goto :goto_7

    :cond_9
    move-object v7, v6

    :goto_7
    iget-object v2, p1, Lio/appmetrica/analytics/impl/o7;->i:Ljava/lang/String;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/o7;->i:Ljava/lang/String;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    move-object v12, v2

    goto :goto_8

    :cond_a
    move-object v12, v6

    :goto_8
    iget-object p1, p1, Lio/appmetrica/analytics/impl/o7;->j:Ljava/lang/String;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/o7;->j:Ljava/lang/String;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    move-object v13, p1

    goto :goto_9

    :cond_b
    move-object v13, v6

    :goto_9
    new-instance p1, Lio/appmetrica/analytics/impl/j7;

    move-object v3, p1

    move-object v6, v1

    invoke-direct/range {v3 .. v13}, Lio/appmetrica/analytics/impl/j7;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/j7;)Lio/appmetrica/analytics/impl/o7;
    .locals 3

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/o7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/o7;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->a:Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/k7;->a:Lio/appmetrica/analytics/impl/le;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/le;->a(Ljava/lang/Boolean;)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/o7;->a:I

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->c:Ljava/lang/Double;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/o7;->c:D

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->b:Ljava/lang/Double;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/o7;->b:D

    :cond_2
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->h:Ljava/lang/Long;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/o7;->h:J

    :cond_3
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->f:Ljava/lang/Integer;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/o7;->f:I

    :cond_4
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->e:Ljava/lang/Integer;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/o7;->e:I

    :cond_5
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->g:Ljava/lang/Integer;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/o7;->g:I

    :cond_6
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->d:Ljava/lang/Integer;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/o7;->d:I

    :cond_7
    iget-object v1, p1, Lio/appmetrica/analytics/impl/j7;->i:Ljava/lang/String;

    if-eqz v1, :cond_8

    iput-object v1, v0, Lio/appmetrica/analytics/impl/o7;->i:Ljava/lang/String;

    :cond_8
    iget-object p1, p1, Lio/appmetrica/analytics/impl/j7;->j:Ljava/lang/String;

    if-eqz p1, :cond_9

    iput-object p1, v0, Lio/appmetrica/analytics/impl/o7;->j:Ljava/lang/String;

    :cond_9
    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/j7;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/k7;->a(Lio/appmetrica/analytics/impl/j7;)Lio/appmetrica/analytics/impl/o7;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/o7;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/k7;->a(Lio/appmetrica/analytics/impl/o7;)Lio/appmetrica/analytics/impl/j7;

    move-result-object p1

    return-object p1
.end method
