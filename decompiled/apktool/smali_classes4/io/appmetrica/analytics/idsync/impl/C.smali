.class public final Lio/appmetrica/analytics/idsync/impl/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;)Lio/appmetrica/analytics/idsync/impl/k;
    .locals 11

    .prologue
    new-instance v0, Lio/appmetrica/analytics/idsync/impl/k;

    invoke-direct {v0}, Lio/appmetrica/analytics/idsync/impl/k;-><init>()V

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getType()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->a:[B

    new-instance v1, Lio/appmetrica/analytics/idsync/impl/j;

    invoke-direct {v1}, Lio/appmetrica/analytics/idsync/impl/j;-><init>()V

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getPreconditions()Lio/appmetrica/analytics/idsync/internal/model/Preconditions;

    move-result-object v3

    invoke-virtual {v3}, Lio/appmetrica/analytics/idsync/internal/model/Preconditions;->getNetworkType()Lio/appmetrica/analytics/idsync/internal/model/NetworkType;

    move-result-object v3

    sget-object v4, Lio/appmetrica/analytics/idsync/impl/B;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v4, v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v3, v5, :cond_0

    goto :goto_0

    :cond_0
    move v5, v4

    :goto_0
    iput v5, v1, Lio/appmetrica/analytics/idsync/impl/j;->a:I

    iput-object v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->b:Lio/appmetrica/analytics/idsync/impl/j;

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->c:[B

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getHeaders()Ljava/util/Map;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    new-instance v6, Lio/appmetrica/analytics/idsync/impl/i;

    invoke-direct {v6}, Lio/appmetrica/analytics/idsync/impl/i;-><init>()V

    sget-object v7, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-virtual {v5, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v5

    iput-object v5, v6, Lio/appmetrica/analytics/idsync/impl/i;->a:[B

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    new-array v7, v5, [[B

    move v8, v4

    :goto_2
    if-ge v8, v5, :cond_1

    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    sget-object v10, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-virtual {v9, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v9

    aput-object v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_1
    iput-object v7, v6, Lio/appmetrica/analytics/idsync/impl/i;->b:[[B

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-array v1, v4, [Lio/appmetrica/analytics/idsync/impl/i;

    invoke-interface {v2, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_4

    check-cast v1, [Lio/appmetrica/analytics/idsync/impl/i;

    iput-object v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->d:[Lio/appmetrica/analytics/idsync/impl/i;

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getResendIntervalForValidResponse()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->e:J

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getResendIntervalForInvalidResponse()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->f:J

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getValidResponseCodes()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, La7/r;->D0(Ljava/util/Collection;)[I

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->g:[I

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getReportEventEnabled()Z

    move-result v1

    iput-boolean v1, v0, Lio/appmetrica/analytics/idsync/impl/k;->h:Z

    invoke-virtual {p1}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;->getReportUrl()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    const-string p1, ""

    :cond_3
    iput-object p1, v0, Lio/appmetrica/analytics/idsync/impl/k;->i:Ljava/lang/String;

    return-object v0

    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "\uf667"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/idsync/impl/k;)Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;
    .locals 16

    .prologue
    move-object/from16 v0, p1

    new-instance v1, Ljava/lang/String;

    iget-object v2, v0, Lio/appmetrica/analytics/idsync/impl/k;->a:[B

    sget-object v3, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-direct {v1, v2, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    new-instance v4, Lio/appmetrica/analytics/idsync/internal/model/Preconditions;

    iget-object v2, v0, Lio/appmetrica/analytics/idsync/impl/k;->b:Lio/appmetrica/analytics/idsync/impl/j;

    if-eqz v2, :cond_1

    iget v2, v2, Lio/appmetrica/analytics/idsync/impl/j;->a:I

    const/4 v5, 0x1

    if-ne v2, v5, :cond_0

    sget-object v2, Lio/appmetrica/analytics/idsync/internal/model/NetworkType;->CELL:Lio/appmetrica/analytics/idsync/internal/model/NetworkType;

    goto :goto_0

    :cond_0
    sget-object v2, Lio/appmetrica/analytics/idsync/internal/model/NetworkType;->ANY:Lio/appmetrica/analytics/idsync/internal/model/NetworkType;

    :goto_0
    if-nez v2, :cond_2

    :cond_1
    sget-object v2, Lio/appmetrica/analytics/idsync/internal/model/NetworkType;->ANY:Lio/appmetrica/analytics/idsync/internal/model/NetworkType;

    :cond_2
    invoke-direct {v4, v2}, Lio/appmetrica/analytics/idsync/internal/model/Preconditions;-><init>(Lio/appmetrica/analytics/idsync/internal/model/NetworkType;)V

    new-instance v2, Ljava/lang/String;

    iget-object v5, v0, Lio/appmetrica/analytics/idsync/impl/k;->c:[B

    invoke-direct {v2, v5, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    iget-object v3, v0, Lio/appmetrica/analytics/idsync/impl/k;->d:[Lio/appmetrica/analytics/idsync/impl/i;

    array-length v5, v3

    invoke-static {v5}, Lkotlin/collections/c;->f(I)I

    move-result v5

    const/16 v6, 0x10

    invoke-static {v5, v6}, Lr7/i;->d(II)I

    move-result v5

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    array-length v5, v3

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v5, :cond_4

    aget-object v9, v3, v8

    new-instance v10, Ljava/lang/String;

    iget-object v11, v9, Lio/appmetrica/analytics/idsync/impl/i;->a:[B

    sget-object v12, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-direct {v10, v11, v12}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    iget-object v9, v9, Lio/appmetrica/analytics/idsync/impl/i;->b:[[B

    new-instance v11, Ljava/util/ArrayList;

    array-length v12, v9

    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    array-length v12, v9

    const/4 v13, 0x0

    :goto_2
    if-ge v13, v12, :cond_3

    aget-object v14, v9, v13

    new-instance v15, Ljava/lang/String;

    sget-object v7, Lt7/a;->b:Ljava/nio/charset/Charset;

    invoke-direct {v15, v14, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-interface {v11, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_3
    invoke-static {v10, v11}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v7

    invoke-virtual {v7}, Lkotlin/Pair;->c()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v7}, Lkotlin/Pair;->d()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v6, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_4
    iget-wide v7, v0, Lio/appmetrica/analytics/idsync/impl/k;->e:J

    iget-wide v9, v0, Lio/appmetrica/analytics/idsync/impl/k;->f:J

    iget-object v3, v0, Lio/appmetrica/analytics/idsync/impl/k;->g:[I

    invoke-static {v3}, La7/j;->k0([I)Ljava/util/List;

    move-result-object v11

    iget-boolean v12, v0, Lio/appmetrica/analytics/idsync/impl/k;->h:Z

    iget-object v0, v0, Lio/appmetrica/analytics/idsync/impl/k;->i:Ljava/lang/String;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-lez v3, :cond_5

    :goto_3
    move-object v13, v0

    goto :goto_4

    :cond_5
    const/4 v0, 0x0

    goto :goto_3

    :goto_4
    new-instance v14, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;

    move-object v0, v14

    move-object v3, v4

    move-object v4, v6

    move-wide v5, v7

    move-wide v7, v9

    move-object v9, v11

    move v10, v12

    move-object v11, v13

    invoke-direct/range {v0 .. v11}, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/idsync/internal/model/Preconditions;Ljava/util/Map;JJLjava/util/List;ZLjava/lang/String;)V

    return-object v14
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/idsync/impl/C;->a(Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;)Lio/appmetrica/analytics/idsync/impl/k;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/idsync/impl/k;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/idsync/impl/C;->a(Lio/appmetrica/analytics/idsync/impl/k;)Lio/appmetrica/analytics/idsync/internal/model/RequestConfig;

    move-result-object p1

    return-object p1
.end method
