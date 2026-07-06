.class public final Lio/appmetrica/analytics/impl/i2;
.super Lio/appmetrica/analytics/impl/Qg;
.source "SourceFile"


# instance fields
.field public final b:Lio/appmetrica/analytics/impl/wo;

.field public final c:Lio/appmetrica/analytics/impl/Wj;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;)V
    .locals 2

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Y4;->u()Lio/appmetrica/analytics/impl/wo;

    move-result-object v0

    invoke-static {}, Lio/appmetrica/analytics/impl/Wj;->c()Lio/appmetrica/analytics/impl/Wj;

    move-result-object v1

    invoke-direct {p0, p1, v0, v1}, Lio/appmetrica/analytics/impl/i2;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/impl/Wj;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/wo;Lio/appmetrica/analytics/impl/Wj;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/Qg;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/i2;->b:Lio/appmetrica/analytics/impl/wo;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/i2;->c:Lio/appmetrica/analytics/impl/Wj;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Q5;)Z
    .locals 4

    .prologue
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Qg;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/i2;->b:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/wo;->c()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/i2;->b:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/wo;->d()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Y4;->k:Lio/appmetrica/analytics/impl/Pg;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/p5;->a()Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/jh;

    iget-boolean p1, p1, Lio/appmetrica/analytics/impl/jh;->e:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lio/appmetrica/analytics/impl/i2;->c:Lio/appmetrica/analytics/impl/Wj;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Wj;->b()V

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Qg;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Y4;->l:Lio/appmetrica/analytics/impl/N8;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/N8;->c:Lio/appmetrica/analytics/impl/P8;

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/N8;->a()V

    :cond_1
    iget-object v0, p1, Lio/appmetrica/analytics/impl/N8;->c:Lio/appmetrica/analytics/impl/P8;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/P8;->b:Ljava/util/Set;

    iput v1, v0, Lio/appmetrica/analytics/impl/P8;->d:I

    iget-object v0, p1, Lio/appmetrica/analytics/impl/N8;->c:Lio/appmetrica/analytics/impl/P8;

    const/4 v2, 0x1

    iput-boolean v2, v0, Lio/appmetrica/analytics/impl/P8;->a:Z

    iget-object p1, p1, Lio/appmetrica/analytics/impl/N8;->b:Lio/appmetrica/analytics/impl/S8;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/S8;->c:Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/S8;->b:Lio/appmetrica/analytics/impl/R8;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/S8;->a:Lio/appmetrica/analytics/impl/Q8;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Q8;->a(Lio/appmetrica/analytics/impl/P8;)Lio/appmetrica/analytics/impl/v9;

    move-result-object p1

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/coreutils/internal/data/BaseProtobufStateSerializer;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object p1

    const-string v0, "\ufbc1"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v0, p1}, Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;->insert(Ljava/lang/String;[B)V

    :cond_2
    return v1
.end method
