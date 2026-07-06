.class public final Lio/appmetrica/analytics/impl/ef;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/qf;

.field public final b:Lio/appmetrica/analytics/impl/Ze;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/qf;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/qf;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/Ze;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/Ze;-><init>()V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/ef;-><init>(Lio/appmetrica/analytics/impl/qf;Lio/appmetrica/analytics/impl/Ze;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/qf;Lio/appmetrica/analytics/impl/Ze;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ef;->a:Lio/appmetrica/analytics/impl/qf;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/ef;->b:Lio/appmetrica/analytics/impl/Ze;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/mf;)Lio/appmetrica/analytics/impl/cf;
    .locals 6

    .prologue
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/mf;->b:[Lio/appmetrica/analytics/impl/lf;

    array-length v1, v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/mf;->b:[Lio/appmetrica/analytics/impl/lf;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    iget-object v5, p0, Lio/appmetrica/analytics/impl/ef;->b:Lio/appmetrica/analytics/impl/Ze;

    invoke-virtual {v5, v4}, Lio/appmetrica/analytics/impl/Ze;->a(Lio/appmetrica/analytics/impl/lf;)Lio/appmetrica/analytics/impl/bf;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    new-instance v1, Lio/appmetrica/analytics/impl/cf;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/mf;->a:Lio/appmetrica/analytics/impl/kf;

    if-nez p1, :cond_1

    iget-object p1, p0, Lio/appmetrica/analytics/impl/ef;->a:Lio/appmetrica/analytics/impl/qf;

    new-instance v2, Lio/appmetrica/analytics/impl/kf;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/kf;-><init>()V

    invoke-virtual {p1, v2}, Lio/appmetrica/analytics/impl/qf;->a(Lio/appmetrica/analytics/impl/kf;)Lio/appmetrica/analytics/impl/pf;

    move-result-object p1

    goto :goto_1

    :cond_1
    iget-object v2, p0, Lio/appmetrica/analytics/impl/ef;->a:Lio/appmetrica/analytics/impl/qf;

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/impl/qf;->a(Lio/appmetrica/analytics/impl/kf;)Lio/appmetrica/analytics/impl/pf;

    move-result-object p1

    :goto_1
    invoke-direct {v1, p1, v0}, Lio/appmetrica/analytics/impl/cf;-><init>(Lio/appmetrica/analytics/impl/pf;Ljava/util/List;)V

    return-object v1
.end method

.method public final a(Lio/appmetrica/analytics/impl/cf;)Lio/appmetrica/analytics/impl/mf;
    .locals 5

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/mf;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/mf;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ef;->a:Lio/appmetrica/analytics/impl/qf;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/cf;->a:Lio/appmetrica/analytics/impl/pf;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/qf;->a(Lio/appmetrica/analytics/impl/pf;)Lio/appmetrica/analytics/impl/kf;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/mf;->a:Lio/appmetrica/analytics/impl/kf;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/cf;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    new-array v1, v1, [Lio/appmetrica/analytics/impl/lf;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/mf;->b:[Lio/appmetrica/analytics/impl/lf;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/cf;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/impl/bf;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/mf;->b:[Lio/appmetrica/analytics/impl/lf;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/ef;->b:Lio/appmetrica/analytics/impl/Ze;

    invoke-virtual {v4, v2}, Lio/appmetrica/analytics/impl/Ze;->a(Lio/appmetrica/analytics/impl/bf;)Lio/appmetrica/analytics/impl/lf;

    move-result-object v2

    aput-object v2, v3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/cf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ef;->a(Lio/appmetrica/analytics/impl/cf;)Lio/appmetrica/analytics/impl/mf;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/mf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ef;->a(Lio/appmetrica/analytics/impl/mf;)Lio/appmetrica/analytics/impl/cf;

    move-result-object p1

    return-object p1
.end method
