.class public final Lio/appmetrica/analytics/impl/Zc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/modulesapi/internal/common/ModuleSelfReporter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Pj;

.field public final b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/y1;->a()Lio/appmetrica/analytics/impl/Pj;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    const/4 v0, 0x4

    iput v0, p0, Lio/appmetrica/analytics/impl/Zc;->b:I

    return-void
.end method


# virtual methods
.method public final reportError(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/impl/Pj;->reportError(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final reportError(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/oj;

    invoke-direct {v1, p1, p2}, Lio/appmetrica/analytics/impl/oj;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method

.method public final reportEvent(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    invoke-static {p1}, Lio/appmetrica/analytics/ModuleEvent;->newBuilder(I)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withName(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1, p3}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withValue(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->build()Lio/appmetrica/analytics/ModuleEvent;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lio/appmetrica/analytics/impl/Ej;

    invoke-direct {p2, p1}, Lio/appmetrica/analytics/impl/Ej;-><init>(Lio/appmetrica/analytics/ModuleEvent;)V

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method

.method public final reportEvent(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    iget v1, p0, Lio/appmetrica/analytics/impl/Zc;->b:I

    invoke-static {v1}, Lio/appmetrica/analytics/ModuleEvent;->newBuilder(I)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withName(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->build()Lio/appmetrica/analytics/ModuleEvent;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/Ej;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/Ej;-><init>(Lio/appmetrica/analytics/ModuleEvent;)V

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method

.method public final reportEvent(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    iget v1, p0, Lio/appmetrica/analytics/impl/Zc;->b:I

    invoke-static {v1}, Lio/appmetrica/analytics/ModuleEvent;->newBuilder(I)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withName(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withValue(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->build()Lio/appmetrica/analytics/ModuleEvent;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lio/appmetrica/analytics/impl/Ej;

    invoke-direct {p2, p1}, Lio/appmetrica/analytics/impl/Ej;-><init>(Lio/appmetrica/analytics/ModuleEvent;)V

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method

.method public final reportEvent(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zc;->a:Lio/appmetrica/analytics/impl/Pj;

    iget v1, p0, Lio/appmetrica/analytics/impl/Zc;->b:I

    invoke-static {v1}, Lio/appmetrica/analytics/ModuleEvent;->newBuilder(I)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withName(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1, p2}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withAttributes(Ljava/util/Map;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->build()Lio/appmetrica/analytics/ModuleEvent;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lio/appmetrica/analytics/impl/Ej;

    invoke-direct {p2, p1}, Lio/appmetrica/analytics/impl/Ej;-><init>(Lio/appmetrica/analytics/ModuleEvent;)V

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method
