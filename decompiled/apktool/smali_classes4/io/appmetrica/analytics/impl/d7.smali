.class public final Lio/appmetrica/analytics/impl/d7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/c7;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lio/appmetrica/analytics/impl/d7;-><init>(Lio/appmetrica/analytics/impl/c7;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/c7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/d7;->a:Lio/appmetrica/analytics/impl/c7;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/c7;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/c7;

    const/4 p2, 0x3

    const/4 p3, 0x0

    invoke-direct {p1, p3, p3, p2, p3}, Lio/appmetrica/analytics/impl/c7;-><init>(Lio/appmetrica/analytics/impl/le;Lio/appmetrica/analytics/impl/k7;ILkotlin/jvm/internal/i;)V

    :cond_0
    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/d7;-><init>(Lio/appmetrica/analytics/impl/c7;)V

    return-void
.end method


# virtual methods
.method public final a([B)Lio/appmetrica/analytics/impl/e7;
    .locals 1

    .prologue
    if-eqz p1, :cond_0

    :try_start_0
    new-instance v0, Lio/appmetrica/analytics/impl/n7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/n7;-><init>()V

    invoke-static {v0, p1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->mergeFrom(Lio/appmetrica/analytics/protobuf/nano/MessageNano;[B)Lio/appmetrica/analytics/protobuf/nano/MessageNano;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/n7;

    if-nez p1, :cond_1

    :cond_0
    new-instance p1, Lio/appmetrica/analytics/impl/n7;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/n7;-><init>()V
    :try_end_0
    .catch Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance p1, Lio/appmetrica/analytics/impl/n7;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/n7;-><init>()V

    :cond_1
    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/d7;->a:Lio/appmetrica/analytics/impl/c7;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/c7;->a(Lio/appmetrica/analytics/impl/n7;)Lio/appmetrica/analytics/impl/e7;

    move-result-object p1

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/e7;)[B
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/d7;->a:Lio/appmetrica/analytics/impl/c7;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/c7;->a(Lio/appmetrica/analytics/impl/e7;)Lio/appmetrica/analytics/impl/n7;

    move-result-object p1

    invoke-static {p1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object p1

    return-object p1
.end method

.method public final fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lio/appmetrica/analytics/impl/e7;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/d7;->a:Lio/appmetrica/analytics/impl/c7;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/c7;->a(Lio/appmetrica/analytics/impl/e7;)Lio/appmetrica/analytics/impl/n7;

    move-result-object p1

    invoke-static {p1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, [B

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/d7;->a([B)Lio/appmetrica/analytics/impl/e7;

    move-result-object p1

    return-object p1
.end method
