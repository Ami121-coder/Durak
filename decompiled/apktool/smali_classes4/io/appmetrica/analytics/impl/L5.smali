.class public final Lio/appmetrica/analytics/impl/L5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/K5;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/j5;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/j5;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/L5;->a:Lio/appmetrica/analytics/impl/j5;

    return-void
.end method


# virtual methods
.method public final getAdRevenueProcessorsHolder()Lio/appmetrica/analytics/impl/j5;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L5;->a:Lio/appmetrica/analytics/impl/j5;

    return-object v0
.end method

.method public final getAdRevenueProcessorsHolder()Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/ModuleAdRevenueProcessorsHolder;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L5;->a:Lio/appmetrica/analytics/impl/j5;

    return-object v0
.end method
