.class public final Lio/appmetrica/analytics/impl/W7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/H8;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/A8;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/A8;

    sget-object v1, Lio/appmetrica/analytics/impl/J8;->b:Lio/appmetrica/analytics/impl/J8;

    invoke-direct {v0, p1, v1}, Lio/appmetrica/analytics/impl/A8;-><init>(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/J8;)V

    return-object v0
.end method

.method public final a()Lio/appmetrica/analytics/impl/J8;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/J8;->b:Lio/appmetrica/analytics/impl/J8;

    return-object v0
.end method

.method public final a([B)[B
    .locals 0

    return-object p1
.end method
