.class public final Lio/appmetrica/analytics/impl/wm;
.super Lio/appmetrica/analytics/coreutils/internal/data/BaseProtobufStateSerializer;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lio/appmetrica/analytics/coreutils/internal/data/BaseProtobufStateSerializer;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/vm;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/vm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vm;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/qm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/qm;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->i:Lio/appmetrica/analytics/impl/qm;

    return-object v0
.end method

.method public final a([B)Lio/appmetrica/analytics/impl/vm;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/vm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vm;-><init>()V

    invoke-static {v0, p1}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->mergeFrom(Lio/appmetrica/analytics/protobuf/nano/MessageNano;[B)Lio/appmetrica/analytics/protobuf/nano/MessageNano;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/vm;

    return-object p1
.end method

.method public final bridge synthetic defaultValue()Lio/appmetrica/analytics/protobuf/nano/MessageNano;
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/wm;->a()Lio/appmetrica/analytics/impl/vm;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic defaultValue()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/wm;->a()Lio/appmetrica/analytics/impl/vm;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic toState([B)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/wm;->a([B)Lio/appmetrica/analytics/impl/vm;

    move-result-object p1

    return-object p1
.end method
