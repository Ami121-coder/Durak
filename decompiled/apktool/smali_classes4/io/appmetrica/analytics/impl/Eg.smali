.class public final Lio/appmetrica/analytics/impl/Eg;
.super Lio/appmetrica/analytics/impl/W4;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/zm;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/W4;-><init>(Lio/appmetrica/analytics/impl/zm;)V

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/Jl;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C::",
            "Lio/appmetrica/analytics/impl/Fa;",
            ">()",
            "Lio/appmetrica/analytics/impl/Jl;"
        }
    .end annotation

    new-instance v0, Lio/appmetrica/analytics/impl/Hg;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/W4;->a:Lio/appmetrica/analytics/impl/zm;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Hg;-><init>(Lio/appmetrica/analytics/impl/zm;)V

    return-object v0
.end method
