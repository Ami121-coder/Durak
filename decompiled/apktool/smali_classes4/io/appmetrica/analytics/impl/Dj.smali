.class public final Lio/appmetrica/analytics/impl/Dj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ra;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/Sj;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Sj;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Dj;->a:Lio/appmetrica/analytics/impl/Sj;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Sa;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Dj;->a:Lio/appmetrica/analytics/impl/Sj;

    check-cast v0, Lio/appmetrica/analytics/impl/ed;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/ed;->a()Lio/appmetrica/analytics/impl/Rj;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Rj;->a:Ljava/lang/String;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Rj;->b:Ljava/lang/String;

    invoke-interface {p1, v1, v0}, Lio/appmetrica/analytics/IReporter;->reportEvent(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
