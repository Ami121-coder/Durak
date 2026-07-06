.class public final Lio/appmetrica/analytics/impl/bg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/rg;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/dg;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/dg;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/bg;->a:Lio/appmetrica/analytics/impl/dg;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/bg;->a:Lio/appmetrica/analytics/impl/dg;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/dg;->e:Lz6/f;

    invoke-interface {v1}, Lz6/f;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/Vf;

    invoke-static {v0, p1, v1}, Lio/appmetrica/analytics/impl/dg;->a(Lio/appmetrica/analytics/impl/dg;Lio/appmetrica/analytics/impl/mg;Lio/appmetrica/analytics/impl/Vf;)V

    return-void
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, Lio/appmetrica/analytics/impl/bg;->a:Lio/appmetrica/analytics/impl/dg;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/dg;->e:Lz6/f;

    invoke-interface {v0}, Lz6/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Vf;

    const/4 v1, 0x0

    invoke-static {p1, v1, v0}, Lio/appmetrica/analytics/impl/dg;->a(Lio/appmetrica/analytics/impl/dg;Lio/appmetrica/analytics/impl/mg;Lio/appmetrica/analytics/impl/Vf;)V

    return-void
.end method
