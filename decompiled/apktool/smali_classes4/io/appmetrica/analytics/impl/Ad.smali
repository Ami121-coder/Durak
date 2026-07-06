.class public abstract Lio/appmetrica/analytics/impl/Ad;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/do;
.implements Lio/appmetrica/analytics/impl/j2;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Lio/appmetrica/analytics/impl/ro;

.field public final d:Lio/appmetrica/analytics/impl/K2;

.field public e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/K2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lio/appmetrica/analytics/impl/Ad;->b:I

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Ad;->c:Lio/appmetrica/analytics/impl/ro;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Ad;->d:Lio/appmetrica/analytics/impl/K2;

    invoke-static {}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ad;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/eo;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/eo;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/eo;-><init>()V

    iget v1, p0, Lio/appmetrica/analytics/impl/Ad;->b:I

    iput v1, v0, Lio/appmetrica/analytics/impl/eo;->b:I

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/eo;->a:[B

    new-instance v1, Lio/appmetrica/analytics/impl/go;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/go;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/eo;->d:Lio/appmetrica/analytics/impl/go;

    new-instance v1, Lio/appmetrica/analytics/impl/fo;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/fo;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/eo;->c:Lio/appmetrica/analytics/impl/fo;

    return-object v0
.end method

.method public abstract synthetic a(Lio/appmetrica/analytics/impl/co;)V
.end method

.method public final a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ad;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/K2;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ad;->d:Lio/appmetrica/analytics/impl/K2;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final d()Lio/appmetrica/analytics/impl/ro;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/ro;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ad;->c:Lio/appmetrica/analytics/impl/ro;

    return-object v0
.end method

.method public final e()I
    .locals 1

    iget v0, p0, Lio/appmetrica/analytics/impl/Ad;->b:I

    return v0
.end method

.method public final f()Z
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ad;->c:Lio/appmetrica/analytics/impl/ro;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/ro;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v0

    iget-boolean v1, v0, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ad;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\uf6c1"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Ad;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf6c2"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, p0, Lio/appmetrica/analytics/impl/Ad;->b:I

    sget-object v4, Lio/appmetrica/analytics/impl/Nn;->a:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\uf6c3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/po;->b:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    return v2
.end method
