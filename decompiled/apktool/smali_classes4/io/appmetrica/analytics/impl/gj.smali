.class public final Lio/appmetrica/analytics/impl/gj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/g4;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ag;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Ag;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/gj;->a:Lio/appmetrica/analytics/impl/Ag;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/q4;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/gj;->a:Lio/appmetrica/analytics/impl/Ag;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/impl/Ag;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/q4;)V

    :cond_0
    return-void
.end method
