.class public abstract Lio/appmetrica/analytics/impl/u4;
.super Lio/appmetrica/analytics/impl/Ad;
.source "SourceFile"


# instance fields
.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/Object;Lio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/K2;)V
    .locals 0

    invoke-direct {p0, p1, p2, p4, p5}, Lio/appmetrica/analytics/impl/Ad;-><init>(ILjava/lang/String;Lio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/K2;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/u4;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/co;)V
    .locals 4

    .prologue
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Ad;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ad;->d:Lio/appmetrica/analytics/impl/K2;

    iget v1, p0, Lio/appmetrica/analytics/impl/Ad;->b:I

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/co;->a:Landroid/util/SparseArray;

    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/eo;

    invoke-virtual {v0, p1, v1, p0}, Lio/appmetrica/analytics/impl/K2;->a(Lio/appmetrica/analytics/impl/co;Lio/appmetrica/analytics/impl/eo;Lio/appmetrica/analytics/impl/j2;)Lio/appmetrica/analytics/impl/eo;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/u4;->a(Lio/appmetrica/analytics/impl/eo;)V

    :cond_0
    return-void
.end method

.method public abstract a(Lio/appmetrica/analytics/impl/eo;)V
.end method

.method public final g()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/u4;->f:Ljava/lang/Object;

    return-object v0
.end method
