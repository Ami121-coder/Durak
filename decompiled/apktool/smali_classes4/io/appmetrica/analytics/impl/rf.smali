.class public final Lio/appmetrica/analytics/impl/rf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Hm;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/pf;Ljava/util/List;)Lio/appmetrica/analytics/impl/cf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/pf;",
            "Ljava/util/List<",
            "+",
            "Lio/appmetrica/analytics/impl/bf;",
            ">;)",
            "Lio/appmetrica/analytics/impl/cf;"
        }
    .end annotation

    new-instance v0, Lio/appmetrica/analytics/impl/cf;

    invoke-direct {v0, p1, p2}, Lio/appmetrica/analytics/impl/cf;-><init>(Lio/appmetrica/analytics/impl/pf;Ljava/util/List;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lio/appmetrica/analytics/impl/pf;

    check-cast p2, Ljava/util/List;

    new-instance v0, Lio/appmetrica/analytics/impl/cf;

    invoke-direct {v0, p1, p2}, Lio/appmetrica/analytics/impl/cf;-><init>(Lio/appmetrica/analytics/impl/pf;Ljava/util/List;)V

    return-object v0
.end method
