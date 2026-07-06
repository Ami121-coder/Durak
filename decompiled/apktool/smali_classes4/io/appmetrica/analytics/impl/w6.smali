.class public final Lio/appmetrica/analytics/impl/w6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Dg;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Dg;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Dg;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/w6;-><init>(Lio/appmetrica/analytics/impl/Dg;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Dg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/w6;->a:Lio/appmetrica/analytics/impl/Dg;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/v6;)Lio/appmetrica/analytics/impl/Y5;
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/w6;->a:Lio/appmetrica/analytics/impl/Dg;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/v6;->a:Lio/appmetrica/analytics/impl/Cg;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Dg;->a(Lio/appmetrica/analytics/impl/Cg;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object v0

    const/4 v1, 0x1

    iput v1, v0, Lio/appmetrica/analytics/impl/Y5;->g:I

    new-instance v1, Lio/appmetrica/analytics/impl/X5;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/X5;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->h:Lio/appmetrica/analytics/impl/X5;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/v6;->b:Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->correctIllFormedString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lio/appmetrica/analytics/impl/X5;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Y5;)Lio/appmetrica/analytics/impl/v6;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/v6;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/w6;->a(Lio/appmetrica/analytics/impl/v6;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Y5;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
