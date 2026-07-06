.class public final Lio/appmetrica/analytics/impl/h;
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

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->p:Lio/appmetrica/analytics/impl/i2;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->o:Lio/appmetrica/analytics/impl/Vi;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->r:Lio/appmetrica/analytics/impl/Ui;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->g:Lio/appmetrica/analytics/impl/Vg;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pa;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/qi;->q:Lio/appmetrica/analytics/impl/bn;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
