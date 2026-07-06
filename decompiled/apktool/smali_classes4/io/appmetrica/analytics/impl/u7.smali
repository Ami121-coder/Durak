.class public final Lio/appmetrica/analytics/impl/u7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/r7;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lio/appmetrica/analytics/impl/u7;-><init>(Lio/appmetrica/analytics/impl/r7;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/r7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/u7;->a:Lio/appmetrica/analytics/impl/r7;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/r7;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    const/4 p3, 0x1

    and-int/2addr p2, p3

    if-eqz p2, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/r7;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p3, p2}, Lio/appmetrica/analytics/impl/r7;-><init>(Lio/appmetrica/analytics/impl/q7;ILkotlin/jvm/internal/i;)V

    :cond_0
    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/u7;-><init>(Lio/appmetrica/analytics/impl/r7;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/t7;)Landroid/content/ContentValues;
    .locals 3

    .prologue
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/t7;->a:Ljava/lang/Long;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "\ufd48"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/t7;->b:Lio/appmetrica/analytics/impl/Uk;

    if-eqz v1, :cond_1

    iget v1, v1, Lio/appmetrica/analytics/impl/Uk;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "\ufd49"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/t7;->c:Ljava/lang/String;

    if-eqz v1, :cond_2

    const-string v2, "\ufd4a"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    iget-object v1, p0, Lio/appmetrica/analytics/impl/u7;->a:Lio/appmetrica/analytics/impl/r7;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/t7;->d:Lio/appmetrica/analytics/impl/s7;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/r7;->a:Lio/appmetrica/analytics/impl/q7;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/q7;->a(Lio/appmetrica/analytics/impl/s7;)Lio/appmetrica/analytics/impl/p7;

    move-result-object p1

    invoke-static {p1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object p1

    const-string v1, "\ufd4b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    return-object v0
.end method

.method public final a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/t7;
    .locals 5

    .prologue
    const-string v0, "\ufd48"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/ContentValues;->getAsLong(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "\ufd49"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    sget-object v2, Lio/appmetrica/analytics/impl/Uk;->b:Lio/appmetrica/analytics/impl/Uk;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    sget-object v2, Lio/appmetrica/analytics/impl/Uk;->c:Lio/appmetrica/analytics/impl/Uk;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :cond_2
    :goto_0
    const-string v1, "\ufd4a"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lio/appmetrica/analytics/impl/u7;->a:Lio/appmetrica/analytics/impl/r7;

    const-string v4, "\ufd4b"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Landroid/content/ContentValues;->getAsByteArray(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/r7;->a([B)Lio/appmetrica/analytics/impl/s7;

    move-result-object p1

    new-instance v3, Lio/appmetrica/analytics/impl/t7;

    invoke-direct {v3, v0, v2, v1, p1}, Lio/appmetrica/analytics/impl/t7;-><init>(Ljava/lang/Long;Lio/appmetrica/analytics/impl/Uk;Ljava/lang/String;Lio/appmetrica/analytics/impl/s7;)V

    return-object v3
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/t7;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/u7;->a(Lio/appmetrica/analytics/impl/t7;)Landroid/content/ContentValues;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroid/content/ContentValues;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/u7;->a(Landroid/content/ContentValues;)Lio/appmetrica/analytics/impl/t7;

    move-result-object p1

    return-object p1
.end method
