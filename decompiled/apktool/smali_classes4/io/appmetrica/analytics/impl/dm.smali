.class public final Lio/appmetrica/analytics/impl/dm;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

.field public final b:Lio/appmetrica/analytics/impl/vo;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/im;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Om;->a(Ljava/lang/Class;)Lio/appmetrica/analytics/impl/Pm;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Qm;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qm;->create(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    move-result-object p1

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->D()Lio/appmetrica/analytics/impl/zo;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zo;->a()Lio/appmetrica/analytics/impl/vo;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lio/appmetrica/analytics/impl/dm;-><init>(Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;Lio/appmetrica/analytics/impl/vo;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;Lio/appmetrica/analytics/impl/vo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dm;->a:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/dm;->b:Lio/appmetrica/analytics/impl/vo;

    return-void
.end method
