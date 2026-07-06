.class public final Lio/appmetrica/analytics/impl/u3;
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

.method public static a(Lio/appmetrica/analytics/impl/v3;)Lio/appmetrica/analytics/impl/s3;
    .locals 6

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/v3;->a:Lio/appmetrica/analytics/impl/x3;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/x3;->a:[Lio/appmetrica/analytics/impl/w3;

    array-length v1, v0

    invoke-static {v1}, Lkotlin/collections/c;->f(I)I

    move-result v1

    const/16 v2, 0x10

    invoke-static {v1, v2}, Lr7/i;->d(II)I

    move-result v1

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    array-length v1, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    iget-object v5, v4, Lio/appmetrica/analytics/impl/w3;->a:Ljava/lang/String;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/w3;->b:Ljava/lang/String;

    invoke-static {v5, v4}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    invoke-virtual {v4}, Lkotlin/Pair;->c()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4}, Lkotlin/Pair;->d()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    iget p0, p0, Lio/appmetrica/analytics/impl/v3;->b:I

    if-eqz p0, :cond_5

    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    sget-object p0, Lio/appmetrica/analytics/impl/T7;->b:Lio/appmetrica/analytics/impl/T7;

    goto :goto_1

    :cond_2
    sget-object p0, Lio/appmetrica/analytics/impl/T7;->e:Lio/appmetrica/analytics/impl/T7;

    goto :goto_1

    :cond_3
    sget-object p0, Lio/appmetrica/analytics/impl/T7;->d:Lio/appmetrica/analytics/impl/T7;

    goto :goto_1

    :cond_4
    sget-object p0, Lio/appmetrica/analytics/impl/T7;->c:Lio/appmetrica/analytics/impl/T7;

    goto :goto_1

    :cond_5
    sget-object p0, Lio/appmetrica/analytics/impl/T7;->b:Lio/appmetrica/analytics/impl/T7;

    :goto_1
    new-instance v0, Lio/appmetrica/analytics/impl/s3;

    invoke-direct {v0, v2, p0}, Lio/appmetrica/analytics/impl/s3;-><init>(Ljava/util/Map;Lio/appmetrica/analytics/impl/T7;)V

    return-object v0
.end method

.method public static a(Lio/appmetrica/analytics/impl/s3;)Lio/appmetrica/analytics/impl/v3;
    .locals 9

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/v3;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/v3;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/s3;->a:Ljava/util/Map;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    new-instance v4, Lio/appmetrica/analytics/impl/x3;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/x3;-><init>()V

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v5

    new-array v6, v5, [Lio/appmetrica/analytics/impl/w3;

    move v7, v2

    :goto_0
    if-ge v7, v5, :cond_0

    new-instance v8, Lio/appmetrica/analytics/impl/w3;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/w3;-><init>()V

    aput-object v8, v6, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_0
    iput-object v6, v4, Lio/appmetrica/analytics/impl/x3;->a:[Lio/appmetrica/analytics/impl/w3;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v5, v2

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iget-object v8, v4, Lio/appmetrica/analytics/impl/x3;->a:[Lio/appmetrica/analytics/impl/w3;

    aget-object v8, v8, v5

    iput-object v7, v8, Lio/appmetrica/analytics/impl/w3;->a:Ljava/lang/String;

    iput-object v6, v8, Lio/appmetrica/analytics/impl/w3;->b:Ljava/lang/String;

    add-int/2addr v5, v3

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :cond_2
    iput-object v4, v0, Lio/appmetrica/analytics/impl/v3;->a:Lio/appmetrica/analytics/impl/x3;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/s3;->b:Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_5

    if-eq p0, v3, :cond_4

    const/4 v2, 0x2

    if-eq p0, v2, :cond_5

    const/4 v2, 0x3

    if-ne p0, v2, :cond_3

    goto :goto_2

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    move v2, v3

    :cond_5
    :goto_2
    iput v2, v0, Lio/appmetrica/analytics/impl/v3;->b:I

    return-object v0
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/y3;)Lio/appmetrica/analytics/impl/t3;
    .locals 5

    .prologue
    iget-object v0, p1, Lio/appmetrica/analytics/impl/y3;->a:Lio/appmetrica/analytics/impl/v3;

    if-nez v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/v3;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/v3;-><init>()V

    :cond_0
    invoke-static {v0}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/v3;)Lio/appmetrica/analytics/impl/s3;

    move-result-object v0

    iget-object p1, p1, Lio/appmetrica/analytics/impl/y3;->b:[Lio/appmetrica/analytics/impl/v3;

    new-instance v1, Ljava/util/ArrayList;

    array-length v2, p1

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, p1, v3

    invoke-static {v4}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/v3;)Lio/appmetrica/analytics/impl/s3;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    new-instance p1, Lio/appmetrica/analytics/impl/t3;

    invoke-direct {p1, v0, v1}, Lio/appmetrica/analytics/impl/t3;-><init>(Lio/appmetrica/analytics/impl/s3;Ljava/util/List;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/t3;)Lio/appmetrica/analytics/impl/y3;
    .locals 5

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/y3;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/y3;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/t3;->a:Lio/appmetrica/analytics/impl/s3;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/s3;)Lio/appmetrica/analytics/impl/v3;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/y3;->a:Lio/appmetrica/analytics/impl/v3;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/t3;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    new-array v2, v1, [Lio/appmetrica/analytics/impl/v3;

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    iget-object v4, p1, Lio/appmetrica/analytics/impl/t3;->b:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/appmetrica/analytics/impl/s3;

    invoke-static {v4}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/s3;)Lio/appmetrica/analytics/impl/v3;

    move-result-object v4

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput-object v2, v0, Lio/appmetrica/analytics/impl/y3;->b:[Lio/appmetrica/analytics/impl/v3;

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/t3;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/t3;)Lio/appmetrica/analytics/impl/y3;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/y3;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/u3;->a(Lio/appmetrica/analytics/impl/y3;)Lio/appmetrica/analytics/impl/t3;

    move-result-object p1

    return-object p1
.end method
