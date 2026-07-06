.class public final Lio/appmetrica/analytics/impl/m0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ue;

.field public final b:Lio/appmetrica/analytics/impl/w0;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Ue;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/m0;->a:Lio/appmetrica/analytics/impl/Ue;

    new-instance p1, Lio/appmetrica/analytics/impl/w0;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/w0;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/m0;->b:Lio/appmetrica/analytics/impl/w0;

    return-void
.end method
