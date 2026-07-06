.class public final Lio/appmetrica/analytics/impl/Re;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Dn;

.field public final b:Lio/appmetrica/analytics/impl/Dn;

.field public final c:Lio/appmetrica/analytics/impl/Yd;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/Dn;

    new-instance v1, Lio/appmetrica/analytics/impl/be;

    const-string v2, "\uf94c"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Re;->a:Lio/appmetrica/analytics/impl/Dn;

    new-instance v0, Lio/appmetrica/analytics/impl/Dn;

    new-instance v1, Lio/appmetrica/analytics/impl/Zd;

    const-string v2, "\uf94d"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/Zd;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Re;->b:Lio/appmetrica/analytics/impl/Dn;

    new-instance v0, Lio/appmetrica/analytics/impl/Yd;

    const-string v1, "\uf94e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Yd;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Re;->c:Lio/appmetrica/analytics/impl/Yd;

    return-void
.end method
