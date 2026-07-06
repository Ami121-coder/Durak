.class public final Lio/appmetrica/analytics/impl/Zj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceComponentModuleReporter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Y4;

.field public final b:Lio/appmetrica/analytics/impl/sk;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/sk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Zj;->a:Lio/appmetrica/analytics/impl/Y4;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Zj;->b:Lio/appmetrica/analytics/impl/sk;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/sk;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    new-instance p2, Lio/appmetrica/analytics/impl/sk;

    invoke-direct {p2}, Lio/appmetrica/analytics/impl/sk;-><init>()V

    :cond_0
    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/impl/Zj;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/sk;)V

    return-void
.end method


# virtual methods
.method public final handleReport(Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceModuleCounterReport;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zj;->b:Lio/appmetrica/analytics/impl/sk;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/sk;->a(Lio/appmetrica/analytics/coreapi/internal/servicecomponents/ServiceModuleCounterReport;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Zj;->a:Lio/appmetrica/analytics/impl/Y4;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Y4;->a(Lio/appmetrica/analytics/impl/Q5;)V

    return-void
.end method
