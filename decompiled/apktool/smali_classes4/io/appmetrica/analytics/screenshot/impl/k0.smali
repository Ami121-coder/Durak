.class public final Lio/appmetrica/analytics/screenshot/impl/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/screenshot/impl/h0;

.field public final b:Lio/appmetrica/analytics/screenshot/impl/l0;

.field public final c:Lio/appmetrica/analytics/screenshot/impl/i0;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/screenshot/impl/W;)V
    .locals 4

    .prologue
    invoke-virtual {p1}, Lio/appmetrica/analytics/screenshot/impl/W;->a()Lio/appmetrica/analytics/screenshot/impl/e;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v2, Lio/appmetrica/analytics/screenshot/impl/h0;

    invoke-direct {v2, v0}, Lio/appmetrica/analytics/screenshot/impl/h0;-><init>(Lio/appmetrica/analytics/screenshot/impl/e;)V

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    invoke-virtual {p1}, Lio/appmetrica/analytics/screenshot/impl/W;->c()Lio/appmetrica/analytics/screenshot/impl/a0;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v3, Lio/appmetrica/analytics/screenshot/impl/l0;

    invoke-direct {v3, v0}, Lio/appmetrica/analytics/screenshot/impl/l0;-><init>(Lio/appmetrica/analytics/screenshot/impl/a0;)V

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    invoke-virtual {p1}, Lio/appmetrica/analytics/screenshot/impl/W;->b()Lio/appmetrica/analytics/screenshot/impl/p;

    move-result-object p1

    if-eqz p1, :cond_2

    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/i0;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/screenshot/impl/i0;-><init>(Lio/appmetrica/analytics/screenshot/impl/p;)V

    :cond_2
    invoke-direct {p0, v2, v3, v1}, Lio/appmetrica/analytics/screenshot/impl/k0;-><init>(Lio/appmetrica/analytics/screenshot/impl/h0;Lio/appmetrica/analytics/screenshot/impl/l0;Lio/appmetrica/analytics/screenshot/impl/i0;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/screenshot/impl/h0;Lio/appmetrica/analytics/screenshot/impl/l0;Lio/appmetrica/analytics/screenshot/impl/i0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->a:Lio/appmetrica/analytics/screenshot/impl/h0;

    iput-object p2, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->b:Lio/appmetrica/analytics/screenshot/impl/l0;

    iput-object p3, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->c:Lio/appmetrica/analytics/screenshot/impl/i0;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/screenshot/impl/h0;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->a:Lio/appmetrica/analytics/screenshot/impl/h0;

    return-object v0
.end method

.method public final b()Lio/appmetrica/analytics/screenshot/impl/i0;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->c:Lio/appmetrica/analytics/screenshot/impl/i0;

    return-object v0
.end method

.method public final c()Lio/appmetrica/analytics/screenshot/impl/l0;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->b:Lio/appmetrica/analytics/screenshot/impl/l0;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\uffa1"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->a:Lio/appmetrica/analytics/screenshot/impl/h0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\uffa2"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->b:Lio/appmetrica/analytics/screenshot/impl/l0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\uffa3"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/screenshot/impl/k0;->c:Lio/appmetrica/analytics/screenshot/impl/i0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
