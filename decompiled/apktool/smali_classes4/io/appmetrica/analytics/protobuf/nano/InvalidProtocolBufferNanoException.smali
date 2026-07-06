.class public Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
.super Ljava/io/IOException;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x166db9773d0dffacL


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method static invalidEndTag()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff47"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static invalidTag()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff48"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static invalidWireType()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff49"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static malformedVarint()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff4a"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static negativeSize()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff4b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static recursionLimitExceeded()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff4c"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static sizeLimitExceeded()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff4d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static truncatedMessage()Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;

    const-string v1, "\uff4e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/protobuf/nano/InvalidProtocolBufferNanoException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
