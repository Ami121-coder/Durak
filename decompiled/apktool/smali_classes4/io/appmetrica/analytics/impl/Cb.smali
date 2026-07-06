.class public final Lio/appmetrica/analytics/impl/Cb;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/be;

.field public final b:Lio/appmetrica/analytics/impl/be;

.field public final c:Lio/appmetrica/analytics/impl/gl;

.field public final d:Lio/appmetrica/analytics/impl/be;

.field public final e:Lio/appmetrica/analytics/impl/be;

.field public final f:Lio/appmetrica/analytics/impl/be;

.field public final g:Lio/appmetrica/analytics/impl/h0;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/z0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/be;

    const-string v1, "\uf718"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Cb;->a:Lio/appmetrica/analytics/impl/be;

    new-instance v0, Lio/appmetrica/analytics/impl/be;

    const-string v1, "\uf719"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Cb;->b:Lio/appmetrica/analytics/impl/be;

    new-instance v0, Lio/appmetrica/analytics/impl/gl;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/gl;-><init>(Lio/appmetrica/analytics/impl/z0;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Cb;->c:Lio/appmetrica/analytics/impl/gl;

    new-instance p1, Lio/appmetrica/analytics/impl/be;

    const-string v0, "\uf71a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Cb;->d:Lio/appmetrica/analytics/impl/be;

    new-instance p1, Lio/appmetrica/analytics/impl/be;

    const-string v0, "\uf71b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Cb;->e:Lio/appmetrica/analytics/impl/be;

    new-instance p1, Lio/appmetrica/analytics/impl/be;

    const-string v0, "\uf71c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/be;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Cb;->f:Lio/appmetrica/analytics/impl/be;

    new-instance p1, Lio/appmetrica/analytics/impl/h0;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/h0;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Cb;->g:Lio/appmetrica/analytics/impl/h0;

    return-void
.end method
