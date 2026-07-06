.class public final Lio/appmetrica/analytics/impl/B3;
.super Lio/appmetrica/analytics/impl/S7;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lio/appmetrica/analytics/impl/S7;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/s3;Lio/appmetrica/analytics/impl/s3;)Z
    .locals 2

    .prologue
    iget-object v0, p2, Lio/appmetrica/analytics/impl/s3;->a:Ljava/util/Map;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lio/appmetrica/analytics/impl/s3;->a:Ljava/util/Map;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-object p1, p1, Lio/appmetrica/analytics/impl/s3;->b:Lio/appmetrica/analytics/impl/T7;

    sget-object v0, Lio/appmetrica/analytics/impl/T7;->c:Lio/appmetrica/analytics/impl/T7;

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/S7;->a:Lio/appmetrica/analytics/impl/Ec;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Ec;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/S7;->a:Lio/appmetrica/analytics/impl/Ec;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/s3;->b:Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Ec;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-lt p1, p2, :cond_3

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/S7;->a:Lio/appmetrica/analytics/impl/Ec;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Ec;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/S7;->a:Lio/appmetrica/analytics/impl/Ec;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/s3;->b:Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Ec;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-le p1, p2, :cond_3

    :goto_0
    const/4 v1, 0x1

    :cond_3
    return v1
.end method

.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/s3;

    check-cast p2, Lio/appmetrica/analytics/impl/s3;

    invoke-virtual {p0, p1, p2}, Lio/appmetrica/analytics/impl/B3;->a(Lio/appmetrica/analytics/impl/s3;Lio/appmetrica/analytics/impl/s3;)Z

    move-result p1

    return p1
.end method
