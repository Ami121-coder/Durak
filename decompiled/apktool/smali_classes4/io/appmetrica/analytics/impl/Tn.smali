.class public final Lio/appmetrica/analytics/impl/Tn;
.super Lio/appmetrica/analytics/impl/pa;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/qi;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/pa;-><init>(Lio/appmetrica/analytics/impl/qi;)V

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

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->a:Lio/appmetrica/analytics/impl/dh;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->b:Lio/appmetrica/analytics/impl/mh;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->n:Lio/appmetrica/analytics/impl/Sg;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->d:Lio/appmetrica/analytics/impl/ph;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
