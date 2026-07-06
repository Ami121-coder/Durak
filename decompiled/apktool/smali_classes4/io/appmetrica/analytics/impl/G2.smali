.class public abstract Lio/appmetrica/analytics/impl/G2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ef;

.field public final b:Lio/appmetrica/analytics/impl/Fa;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Ef;Lio/appmetrica/analytics/impl/Fa;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/G2;->a:Lio/appmetrica/analytics/impl/Ef;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/G2;->b:Lio/appmetrica/analytics/impl/Fa;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/Fa;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/Fa;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/G2;->b:Lio/appmetrica/analytics/impl/Fa;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/F2;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Q5;",
            "Lio/appmetrica/analytics/impl/F2;",
            ")Z"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/G2;->a:Lio/appmetrica/analytics/impl/Ef;

    iget v1, p1, Lio/appmetrica/analytics/impl/Q5;->d:I

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ef;->a(I)Lio/appmetrica/analytics/impl/X8;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/W8;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/W8;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p2, v1, p1}, Lio/appmetrica/analytics/impl/F2;->a(Ljava/lang/Object;Lio/appmetrica/analytics/impl/Q5;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final b()Lio/appmetrica/analytics/impl/Ef;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/Ef;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/G2;->a:Lio/appmetrica/analytics/impl/Ef;

    return-object v0
.end method
