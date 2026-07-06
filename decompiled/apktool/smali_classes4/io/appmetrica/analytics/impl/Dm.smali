.class public final Lio/appmetrica/analytics/impl/Dm;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Cm;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Cm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Cm;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/Dm;-><init>(Lio/appmetrica/analytics/impl/Cm;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Cm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Dm;->a:Lio/appmetrica/analytics/impl/Cm;

    return-void
.end method
