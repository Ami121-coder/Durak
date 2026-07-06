.class public final Lio/appmetrica/analytics/impl/Rg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/e6;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/b4;

.field public final c:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/b4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Rg;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Rg;->b:Lio/appmetrica/analytics/impl/b4;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/oa;->w()Lio/appmetrica/analytics/impl/jk;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/jk;->d()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Rg;->c:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Q3;Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/q4;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Rg;->b:Lio/appmetrica/analytics/impl/b4;

    invoke-virtual {v0, p1, p3}, Lio/appmetrica/analytics/impl/b4;->a(Lio/appmetrica/analytics/impl/Q3;Lio/appmetrica/analytics/impl/q4;)Lio/appmetrica/analytics/impl/g4;

    move-result-object v0

    invoke-interface {v0, p2, p3}, Lio/appmetrica/analytics/impl/g4;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/q4;)V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/Rg;->b:Lio/appmetrica/analytics/impl/b4;

    iget-object p3, p1, Lio/appmetrica/analytics/impl/Q3;->b:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/Q3;->c:Ljava/lang/Integer;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Q3;->d:Ljava/lang/String;

    invoke-virtual {p2, p3, v0, p1}, Lio/appmetrica/analytics/impl/b4;->a(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Landroid/os/Bundle;)V
    .locals 4

    .prologue
    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Q5;->m()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Rg;->c:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/kh;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Rg;->a:Landroid/content/Context;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Rg;->b:Lio/appmetrica/analytics/impl/b4;

    invoke-direct {v1, v2, p1, p2, v3}, Lio/appmetrica/analytics/impl/kh;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Q5;Landroid/os/Bundle;Lio/appmetrica/analytics/impl/b4;)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
