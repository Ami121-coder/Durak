.class public final Lio/appmetrica/analytics/impl/I7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Sm;


# direct methods
.method public constructor <init>()V
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/Sm;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->g()Landroid/content/Context;

    move-result-object v1

    const-string v2, "\uf7be"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Sm;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/I7;-><init>(Lio/appmetrica/analytics/impl/Sm;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Sm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/I7;->a:Lio/appmetrica/analytics/impl/Sm;

    return-void
.end method
