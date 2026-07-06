.class public final Lio/appmetrica/analytics/impl/mo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/La;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    :try_start_0
    const-class v0, Lio/appmetrica/analytics/impl/im;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Om;->a(Ljava/lang/Class;)Lio/appmetrica/analytics/impl/Pm;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Lio/appmetrica/analytics/impl/Qm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qm;->a(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/Qm;->a(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;)Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->read()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/im;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lio/appmetrica/analytics/impl/im;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method
