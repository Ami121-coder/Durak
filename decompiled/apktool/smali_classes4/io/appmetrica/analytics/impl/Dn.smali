.class public Lio/appmetrica/analytics/impl/Dn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/ro;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/ro;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/ro;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/ro;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Dn;->a:Lio/appmetrica/analytics/impl/ro;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lio/appmetrica/analytics/impl/po;"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Dn;->a:Lio/appmetrica/analytics/impl/ro;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/ro;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object p1

    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Lio/appmetrica/analytics/ValidationException;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/po;->b:Ljava/lang/String;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/ValidationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final a()Lio/appmetrica/analytics/impl/ro;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/ro;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Dn;->a:Lio/appmetrica/analytics/impl/ro;

    return-object v0
.end method
