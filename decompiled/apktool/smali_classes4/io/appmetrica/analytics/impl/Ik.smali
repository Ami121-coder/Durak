.class public final Lio/appmetrica/analytics/impl/Ik;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Mk;

.field public final b:Ljava/util/Map;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/R4;->a()Ljava/lang/String;

    new-instance v0, Lio/appmetrica/analytics/impl/Mk;

    invoke-direct {v0, p1, p2}, Lio/appmetrica/analytics/impl/Mk;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Ik;->a:Lio/appmetrica/analytics/impl/Mk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Mk;->a()Ljava/util/Map;

    move-result-object p1

    invoke-static {p1}, Lkotlin/collections/c;->B(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ik;->b:Ljava/util/Map;

    return-void
.end method
