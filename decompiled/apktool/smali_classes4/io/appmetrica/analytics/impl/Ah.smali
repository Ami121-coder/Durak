.class public final Lio/appmetrica/analytics/impl/Ah;
.super Lio/appmetrica/analytics/impl/k6;
.source "SourceFile"


# instance fields
.field public final d:Lio/appmetrica/analytics/impl/Vn;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Vn;Lio/appmetrica/analytics/impl/j6;Lio/appmetrica/analytics/ICrashTransformer;)V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/N9;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/N9;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p2, p3, p4, v0}, Lio/appmetrica/analytics/impl/Ah;-><init>(Lio/appmetrica/analytics/impl/Vn;Lio/appmetrica/analytics/impl/j6;Lio/appmetrica/analytics/ICrashTransformer;Lio/appmetrica/analytics/impl/N9;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Vn;Lio/appmetrica/analytics/impl/j6;Lio/appmetrica/analytics/ICrashTransformer;Lio/appmetrica/analytics/impl/N9;)V
    .locals 0

    invoke-direct {p0, p2, p3, p4}, Lio/appmetrica/analytics/impl/k6;-><init>(Lio/appmetrica/analytics/impl/j6;Lio/appmetrica/analytics/ICrashTransformer;Lio/appmetrica/analytics/impl/N9;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ah;->d:Lio/appmetrica/analytics/impl/Vn;

    return-void
.end method
