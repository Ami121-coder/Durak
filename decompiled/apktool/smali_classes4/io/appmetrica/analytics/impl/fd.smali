.class public final Lio/appmetrica/analytics/impl/fd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/i;

.field public final b:Lio/appmetrica/analytics/impl/Dn;

.field public final c:Lio/appmetrica/analytics/impl/Dn;

.field public final d:Lio/appmetrica/analytics/impl/Dn;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/z0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/i;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/i;-><init>(Lio/appmetrica/analytics/impl/z0;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fd;->a:Lio/appmetrica/analytics/impl/i;

    new-instance p1, Lio/appmetrica/analytics/impl/Dn;

    new-instance v0, Lio/appmetrica/analytics/impl/be;

    const-string v1, "\ufb80"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/fd;->b:Lio/appmetrica/analytics/impl/Dn;

    new-instance p1, Lio/appmetrica/analytics/impl/Dn;

    new-instance v0, Lio/appmetrica/analytics/impl/be;

    const-string v1, "\ufb81"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/fd;->c:Lio/appmetrica/analytics/impl/Dn;

    new-instance p1, Lio/appmetrica/analytics/impl/Dn;

    new-instance v0, Lio/appmetrica/analytics/impl/h0;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/h0;-><init>()V

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/fd;->d:Lio/appmetrica/analytics/impl/Dn;

    return-void
.end method
