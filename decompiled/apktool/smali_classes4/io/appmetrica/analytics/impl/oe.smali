.class public final Lio/appmetrica/analytics/impl/oe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/c8;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/se;

.field public final b:Lio/appmetrica/analytics/impl/k3;

.field public final c:Lio/appmetrica/analytics/impl/ta;

.field public final d:Lio/appmetrica/analytics/impl/If;


# direct methods
.method public constructor <init>()V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/se;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/se;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/k3;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/k3;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/ta;

    const/16 v3, 0x64

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    new-instance v3, Lio/appmetrica/analytics/impl/If;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/If;-><init>()V

    invoke-direct {p0, v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/oe;-><init>(Lio/appmetrica/analytics/impl/se;Lio/appmetrica/analytics/impl/k3;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/If;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/se;Lio/appmetrica/analytics/impl/k3;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/If;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/oe;->a:Lio/appmetrica/analytics/impl/se;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/oe;->b:Lio/appmetrica/analytics/impl/k3;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/oe;->c:Lio/appmetrica/analytics/impl/ta;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/oe;->d:Lio/appmetrica/analytics/impl/If;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Lio/appmetrica/analytics/impl/ne;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;)",
            "Lio/appmetrica/analytics/impl/ne;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/ne;)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/ne;",
            ")",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    new-instance v5, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    iget v6, v1, Lio/appmetrica/analytics/impl/ne;->a:I

    iput v6, v5, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v6, Lio/appmetrica/analytics/impl/k8;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/k8;-><init>()V

    iput-object v6, v5, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/ne;->b:Lio/appmetrica/analytics/impl/pe;

    new-instance v6, Lio/appmetrica/analytics/impl/i8;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/i8;-><init>()V

    iget-object v7, v1, Lio/appmetrica/analytics/impl/pe;->a:Ljava/lang/String;

    invoke-static {v7}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v7

    iput-object v7, v6, Lio/appmetrica/analytics/impl/i8;->a:[B

    iget-object v7, v0, Lio/appmetrica/analytics/impl/oe;->c:Lio/appmetrica/analytics/impl/ta;

    iget-object v8, v1, Lio/appmetrica/analytics/impl/pe;->b:Ljava/lang/String;

    invoke-virtual {v7, v8}, Lio/appmetrica/analytics/impl/ta;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object v7

    iget-object v8, v7, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    invoke-static {v8}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v8

    iput-object v8, v6, Lio/appmetrica/analytics/impl/i8;->b:[B

    iget-object v8, v1, Lio/appmetrica/analytics/impl/pe;->c:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    iput v8, v6, Lio/appmetrica/analytics/impl/i8;->e:I

    iget-object v8, v1, Lio/appmetrica/analytics/impl/pe;->d:Ljava/util/Map;

    if-eqz v8, :cond_0

    iget-object v9, v0, Lio/appmetrica/analytics/impl/oe;->a:Lio/appmetrica/analytics/impl/se;

    invoke-virtual {v9, v8}, Lio/appmetrica/analytics/impl/se;->a(Ljava/util/Map;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v8

    iget-object v9, v8, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v9, Lio/appmetrica/analytics/impl/m8;

    iput-object v9, v6, Lio/appmetrica/analytics/impl/i8;->c:Lio/appmetrica/analytics/impl/m8;

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iput-object v6, v9, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    new-array v6, v3, [Lio/appmetrica/analytics/impl/c3;

    aput-object v7, v6, v2

    aput-object v8, v6, v4

    new-instance v7, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v6}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result v6

    invoke-direct {v7, v6}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    iget-object v1, v1, Lio/appmetrica/analytics/impl/pe;->c:Ljava/util/List;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iget-object v8, v0, Lio/appmetrica/analytics/impl/oe;->d:Lio/appmetrica/analytics/impl/If;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v8, v5, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v9, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v9}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    iget v9, v9, Lio/appmetrica/analytics/impl/v8;->a:I

    if-eq v8, v9, :cond_1

    iget v8, v5, Lio/appmetrica/analytics/impl/v8;->a:I

    invoke-static {v4, v8}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeInt32Size(II)I

    move-result v8

    goto :goto_1

    :cond_1
    move v8, v2

    :goto_1
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->b:Lio/appmetrica/analytics/impl/u8;

    if-eqz v9, :cond_2

    invoke-static {v3, v9}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v9

    add-int/2addr v8, v9

    :cond_2
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->c:Lio/appmetrica/analytics/impl/s8;

    if-eqz v9, :cond_3

    const/4 v10, 0x3

    invoke-static {v10, v9}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v9

    add-int/2addr v8, v9

    :cond_3
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->d:Lio/appmetrica/analytics/impl/t8;

    const/4 v10, 0x4

    if-eqz v9, :cond_4

    invoke-static {v10, v9}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v9

    add-int/2addr v8, v9

    :cond_4
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->e:Lio/appmetrica/analytics/impl/e8;

    if-eqz v9, :cond_5

    const/4 v11, 0x5

    invoke-static {v11, v9}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v9

    add-int/2addr v8, v9

    :cond_5
    iget-object v9, v5, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    if-eqz v9, :cond_6

    const/4 v11, 0x6

    invoke-static {v11, v9}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSize(ILio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v9

    add-int/2addr v8, v9

    :cond_6
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v11, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v11}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    iget v12, v5, Lio/appmetrica/analytics/impl/v8;->a:I

    iput v12, v11, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v12, Lio/appmetrica/analytics/impl/k8;

    invoke-direct {v12}, Lio/appmetrica/analytics/impl/k8;-><init>()V

    iput-object v12, v11, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    new-instance v13, Lio/appmetrica/analytics/impl/i8;

    invoke-direct {v13}, Lio/appmetrica/analytics/impl/i8;-><init>()V

    iput-object v13, v12, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v12, v11, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v12, v12, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v13, v5, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v13, v13, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v14, v13, Lio/appmetrica/analytics/impl/i8;->b:[B

    iput-object v14, v12, Lio/appmetrica/analytics/impl/i8;->b:[B

    iget-object v14, v13, Lio/appmetrica/analytics/impl/i8;->a:[B

    iput-object v14, v12, Lio/appmetrica/analytics/impl/i8;->a:[B

    iget v14, v13, Lio/appmetrica/analytics/impl/i8;->e:I

    iput v14, v12, Lio/appmetrica/analytics/impl/i8;->e:I

    iget-object v13, v13, Lio/appmetrica/analytics/impl/i8;->c:Lio/appmetrica/analytics/impl/m8;

    iput-object v13, v12, Lio/appmetrica/analytics/impl/i8;->c:Lio/appmetrica/analytics/impl/m8;

    move v12, v2

    move-object v13, v7

    move v14, v8

    :goto_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v15

    if-ge v12, v15, :cond_9

    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lio/appmetrica/analytics/impl/l3;

    new-instance v4, Lio/appmetrica/analytics/impl/j8;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/j8;-><init>()V

    iput v12, v4, Lio/appmetrica/analytics/impl/j8;->a:I

    iget-object v2, v0, Lio/appmetrica/analytics/impl/oe;->b:Lio/appmetrica/analytics/impl/k3;

    invoke-virtual {v2, v15}, Lio/appmetrica/analytics/impl/k3;->a(Lio/appmetrica/analytics/impl/l3;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v2

    iget-object v15, v2, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v15, Lio/appmetrica/analytics/impl/f8;

    iput-object v15, v4, Lio/appmetrica/analytics/impl/j8;->b:Lio/appmetrica/analytics/impl/f8;

    iget-object v15, v2, Lio/appmetrica/analytics/impl/Ci;->b:Lio/appmetrica/analytics/impl/c3;

    invoke-interface {v15}, Lio/appmetrica/analytics/impl/c3;->getBytesTruncated()I

    new-instance v15, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v15, v4, v2}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    iget-object v2, v0, Lio/appmetrica/analytics/impl/oe;->d:Lio/appmetrica/analytics/impl/If;

    iget-object v4, v15, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v4, Lio/appmetrica/analytics/impl/j8;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeTagSize(I)I

    move-result v2

    invoke-static {v4}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeMessageSizeNoTag(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)I

    move-result v4

    and-int/lit8 v17, v4, -0x80

    if-nez v17, :cond_7

    const/16 v17, 0x0

    goto :goto_3

    :cond_7
    invoke-static {v4}, Lio/appmetrica/analytics/protobuf/nano/CodedOutputByteBufferNano;->computeRawVarint32Size(I)I

    move-result v17

    :goto_3
    add-int/2addr v2, v4

    add-int v2, v2, v17

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v4

    if-eqz v4, :cond_8

    add-int v4, v14, v2

    const v10, 0x32000

    if-le v4, v10, :cond_8

    iget-object v4, v11, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v10

    new-array v10, v10, [Lio/appmetrica/analytics/impl/j8;

    invoke-interface {v9, v10}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v9

    check-cast v9, [Lio/appmetrica/analytics/impl/j8;

    iput-object v9, v4, Lio/appmetrica/analytics/impl/i8;->d:[Lio/appmetrica/analytics/impl/j8;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v9, v11, v13}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v9, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v9}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    iget v10, v5, Lio/appmetrica/analytics/impl/v8;->a:I

    iput v10, v9, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v10, Lio/appmetrica/analytics/impl/k8;

    invoke-direct {v10}, Lio/appmetrica/analytics/impl/k8;-><init>()V

    iput-object v10, v9, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    new-instance v11, Lio/appmetrica/analytics/impl/i8;

    invoke-direct {v11}, Lio/appmetrica/analytics/impl/i8;-><init>()V

    iput-object v11, v10, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v10, v9, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v10, v10, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v11, v5, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v11, v11, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    iget-object v13, v11, Lio/appmetrica/analytics/impl/i8;->b:[B

    iput-object v13, v10, Lio/appmetrica/analytics/impl/i8;->b:[B

    iget-object v13, v11, Lio/appmetrica/analytics/impl/i8;->a:[B

    iput-object v13, v10, Lio/appmetrica/analytics/impl/i8;->a:[B

    iget v13, v11, Lio/appmetrica/analytics/impl/i8;->e:I

    iput v13, v10, Lio/appmetrica/analytics/impl/i8;->e:I

    iget-object v11, v11, Lio/appmetrica/analytics/impl/i8;->c:Lio/appmetrica/analytics/impl/m8;

    iput-object v11, v10, Lio/appmetrica/analytics/impl/i8;->c:Lio/appmetrica/analytics/impl/m8;

    move-object v13, v7

    move v14, v8

    move-object v11, v9

    move-object v9, v4

    :cond_8
    iget-object v4, v15, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v4, Lio/appmetrica/analytics/impl/j8;

    invoke-interface {v9, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v4, v15, Lio/appmetrica/analytics/impl/Ci;->b:Lio/appmetrica/analytics/impl/c3;

    new-array v10, v3, [Lio/appmetrica/analytics/impl/c3;

    const/4 v15, 0x0

    aput-object v13, v10, v15

    const/16 v16, 0x1

    aput-object v4, v10, v16

    new-instance v13, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v10}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result v4

    invoke-direct {v13, v4}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    add-int/2addr v14, v2

    add-int/lit8 v12, v12, 0x1

    move v2, v15

    move/from16 v4, v16

    const/4 v10, 0x4

    goto/16 :goto_2

    :cond_9
    iget-object v1, v11, Lio/appmetrica/analytics/impl/v8;->f:Lio/appmetrica/analytics/impl/k8;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/k8;->a:Lio/appmetrica/analytics/impl/i8;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Lio/appmetrica/analytics/impl/j8;

    invoke-interface {v9, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lio/appmetrica/analytics/impl/j8;

    iput-object v2, v1, Lio/appmetrica/analytics/impl/i8;->d:[Lio/appmetrica/analytics/impl/j8;

    new-instance v1, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v1, v11, v13}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v6
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/ne;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/oe;->a(Lio/appmetrica/analytics/impl/ne;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
