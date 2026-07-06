.class public final Lio/appmetrica/analytics/impl/yl;
.super Lio/appmetrica/analytics/impl/pa;
.source "SourceFile"


# instance fields
.field public final b:Lio/appmetrica/analytics/impl/Qg;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/qi;Lio/appmetrica/analytics/impl/Qg;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/pa;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/yl;->b:Lio/appmetrica/analytics/impl/Qg;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Qg;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/yl;->b:Lio/appmetrica/analytics/impl/Qg;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
