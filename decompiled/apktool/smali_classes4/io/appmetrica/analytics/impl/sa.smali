.class public final Lio/appmetrica/analytics/impl/sa;
.super Lio/appmetrica/analytics/impl/ra;
.source "SourceFile"


# direct methods
.method public constructor <init>(II)V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/ta;

    invoke-direct {v0, p2}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    invoke-direct {p0, p1, v0}, Lio/appmetrica/analytics/impl/sa;-><init>(ILio/appmetrica/analytics/impl/ta;)V

    return-void
.end method

.method public constructor <init>(ILio/appmetrica/analytics/impl/ta;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/impl/ra;-><init>(ILio/appmetrica/analytics/impl/ua;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)I
    .locals 0

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object p1

    array-length p1, p1

    return p1
.end method

.method public final b(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object p1

    array-length p1, p1

    return p1
.end method
