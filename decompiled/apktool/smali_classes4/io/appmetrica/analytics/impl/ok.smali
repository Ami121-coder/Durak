.class public final Lio/appmetrica/analytics/impl/ok;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Jc;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 3

    const-class v0, Lio/appmetrica/analytics/impl/im;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Om;->a(Ljava/lang/Class;)Lio/appmetrica/analytics/impl/Pm;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Qm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qm;->b(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/impl/Qm;->a(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/data/IBinaryDataHelper;)Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    move-result-object p1

    invoke-interface {p1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->read()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/im;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/im;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;

    move-result-object v0

    const-wide/16 v1, 0x0

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->o:J

    new-instance v1, Lio/appmetrica/analytics/impl/im;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    invoke-interface {p1, v1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->save(Ljava/lang/Object;)V

    return-void
.end method
