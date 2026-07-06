.class public final Lio/appmetrica/analytics/impl/xf;
.super Lio/appmetrica/analytics/impl/ra;
.source "SourceFile"


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/ra;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Z;)I
    .locals 0

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lio/appmetrica/analytics/impl/Z;->b:Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUtf8BytesLength(Ljava/lang/String;)I

    move-result p1

    add-int/lit8 p1, p1, 0xc

    :goto_0
    return p1
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Z;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/xf;->a(Lio/appmetrica/analytics/impl/Z;)I

    move-result p1

    return p1
.end method
