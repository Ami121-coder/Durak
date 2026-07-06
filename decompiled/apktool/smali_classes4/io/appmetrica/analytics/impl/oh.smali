.class public final Lio/appmetrica/analytics/impl/oh;
.super Lio/appmetrica/analytics/impl/Qg;
.source "SourceFile"


# instance fields
.field public final b:Lio/appmetrica/analytics/impl/si;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;)V
    .locals 2

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/Qg;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    new-instance v0, Lio/appmetrica/analytics/impl/si;

    new-instance v1, Lio/appmetrica/analytics/impl/m9;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/m9;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    invoke-direct {v0, v1, p1}, Lio/appmetrica/analytics/impl/si;-><init>(Lio/appmetrica/analytics/impl/Ef;Lio/appmetrica/analytics/impl/Y4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/oh;->b:Lio/appmetrica/analytics/impl/si;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Q5;)Z
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/oh;->b:Lio/appmetrica/analytics/impl/si;

    new-instance v1, Lio/appmetrica/analytics/impl/ri;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/ri;-><init>()V

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/G2;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/F2;)Z

    move-result p1

    return p1
.end method
