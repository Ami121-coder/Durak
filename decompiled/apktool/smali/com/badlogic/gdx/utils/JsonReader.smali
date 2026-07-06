.class public Lcom/badlogic/gdx/utils/JsonReader;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/badlogic/gdx/utils/BaseJsonReader;


# static fields
.field private static final _json_actions:[B

.field private static final _json_eof_actions:[B

.field private static final _json_index_offsets:[S

.field private static final _json_indicies:[B

.field private static final _json_key_offsets:[S

.field private static final _json_range_lengths:[B

.field private static final _json_single_lengths:[B

.field private static final _json_trans_actions:[B

.field private static final _json_trans_keys:[C

.field private static final _json_trans_targs:[B

.field static final json_en_array:I = 0x17

.field static final json_en_main:I = 0x1

.field static final json_en_object:I = 0x5

.field static final json_error:I = 0x0

.field static final json_first_final:I = 0x23

.field static final json_start:I = 0x1


# instance fields
.field private current:Lcom/badlogic/gdx/utils/JsonValue;

.field private final elements:Lcom/badlogic/gdx/utils/Array;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/badlogic/gdx/utils/Array<",
            "Lcom/badlogic/gdx/utils/JsonValue;",
            ">;"
        }
    .end annotation
.end field

.field private final lastChild:Lcom/badlogic/gdx/utils/Array;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/badlogic/gdx/utils/Array<",
            "Lcom/badlogic/gdx/utils/JsonValue;",
            ">;"
        }
    .end annotation
.end field

.field private root:Lcom/badlogic/gdx/utils/JsonValue;

.field private stop:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_actions:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_key_offsets_0()[S

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_key_offsets:[S

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_trans_keys_0()[C

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_keys:[C

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_single_lengths_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_single_lengths:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_range_lengths_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_range_lengths:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_index_offsets_0()[S

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_index_offsets:[S

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_indicies_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_indicies:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_trans_targs_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_targs:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_trans_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_actions:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonReader;->init__json_eof_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonReader;->_json_eof_actions:[B

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/badlogic/gdx/utils/Array;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lcom/badlogic/gdx/utils/Array;-><init>(I)V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    new-instance v0, Lcom/badlogic/gdx/utils/Array;

    invoke-direct {v0, v1}, Lcom/badlogic/gdx/utils/Array;-><init>(I)V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->lastChild:Lcom/badlogic/gdx/utils/Array;

    return-void
.end method

.method private addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    .prologue
    invoke-virtual {p2, p1}, Lcom/badlogic/gdx/utils/JsonValue;->setName(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    if-nez p1, :cond_0

    iput-object p2, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iput-object p2, p0, Lcom/badlogic/gdx/utils/JsonReader;->root:Lcom/badlogic/gdx/utils/JsonValue;

    goto :goto_2

    :cond_0
    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/JsonValue;->isArray()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/JsonValue;->isObject()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iput-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->root:Lcom/badlogic/gdx/utils/JsonValue;

    goto :goto_2

    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iput-object p1, p2, Lcom/badlogic/gdx/utils/JsonValue;->parent:Lcom/badlogic/gdx/utils/JsonValue;

    iget v0, p1, Lcom/badlogic/gdx/utils/JsonValue;->size:I

    if-nez v0, :cond_3

    iput-object p2, p1, Lcom/badlogic/gdx/utils/JsonValue;->child:Lcom/badlogic/gdx/utils/JsonValue;

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->lastChild:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/Array;->pop()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/badlogic/gdx/utils/JsonValue;

    iput-object p2, p1, Lcom/badlogic/gdx/utils/JsonValue;->next:Lcom/badlogic/gdx/utils/JsonValue;

    iput-object p1, p2, Lcom/badlogic/gdx/utils/JsonValue;->prev:Lcom/badlogic/gdx/utils/JsonValue;

    :goto_1
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->lastChild:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {p1, p2}, Lcom/badlogic/gdx/utils/Array;->add(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iget p2, p1, Lcom/badlogic/gdx/utils/JsonValue;->size:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p1, Lcom/badlogic/gdx/utils/JsonValue;->size:I

    :goto_2
    return-void
.end method

.method private static init__json_actions_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x1d

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x0t
        0x1t
        0x1t
        0x1t
        0x2t
        0x1t
        0x3t
        0x1t
        0x4t
        0x1t
        0x5t
        0x1t
        0x6t
        0x1t
        0x7t
        0x1t
        0x8t
        0x2t
        0x0t
        0x7t
        0x2t
        0x0t
        0x8t
        0x2t
        0x1t
        0x3t
        0x2t
        0x1t
        0x5t
    .end array-data
.end method

.method private static init__json_eof_actions_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x27

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method private static init__json_index_offsets_0()[S
    .locals 1

    .prologue
    const/16 v0, 0x27

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 2
        0x0s
        0x0s
        0xbs
        0xes
        0x10s
        0x13s
        0x1cs
        0x22s
        0x28s
        0x2bs
        0x36s
        0x3es
        0x46s
        0x4fs
        0x51s
        0x5as
        0x5ds
        0x60s
        0x69s
        0x6cs
        0x6fs
        0x71s
        0x74s
        0x77s
        0x82s
        0x8as
        0x92s
        0x9ds
        0x9fs
        0xaas
        0xads
        0xb0s
        0xbbs
        0xbes
        0xc1s
        0xc4s
        0xc9s
        0xces
        0xcfs
    .end array-data
.end method

.method private static init__json_indicies_0()[B
    .locals 1

    .prologue
    const/16 v0, 0xd1

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x1t
        0x1t
        0x2t
        0x3t
        0x4t
        0x3t
        0x5t
        0x3t
        0x6t
        0x1t
        0x0t
        0x7t
        0x7t
        0x3t
        0x8t
        0x3t
        0x9t
        0x9t
        0x3t
        0xbt
        0xbt
        0xct
        0xdt
        0xet
        0x3t
        0xft
        0xbt
        0xat
        0x10t
        0x10t
        0x11t
        0x12t
        0x10t
        0x3t
        0x13t
        0x13t
        0x14t
        0x15t
        0x13t
        0x3t
        0x16t
        0x16t
        0x3t
        0x15t
        0x15t
        0x18t
        0x3t
        0x19t
        0x3t
        0x1at
        0x3t
        0x1bt
        0x15t
        0x17t
        0x1ct
        0x1dt
        0x1dt
        0x1ct
        0x1et
        0x1ft
        0x20t
        0x3t
        0x21t
        0x22t
        0x22t
        0x21t
        0xdt
        0x23t
        0xft
        0x3t
        0x22t
        0x22t
        0xct
        0x24t
        0x25t
        0x3t
        0xft
        0x22t
        0xat
        0x10t
        0x3t
        0x24t
        0x24t
        0xct
        0x3t
        0x26t
        0x3t
        0x3t
        0x24t
        0xat
        0x27t
        0x27t
        0x3t
        0x28t
        0x28t
        0x3t
        0xdt
        0xdt
        0xct
        0x3t
        0x29t
        0x3t
        0xft
        0xdt
        0xat
        0x2at
        0x2at
        0x3t
        0x2bt
        0x2bt
        0x3t
        0x1ct
        0x3t
        0x2ct
        0x2ct
        0x3t
        0x2dt
        0x2dt
        0x3t
        0x2ft
        0x2ft
        0x30t
        0x31t
        0x32t
        0x3t
        0x33t
        0x34t
        0x35t
        0x2ft
        0x2et
        0x36t
        0x37t
        0x37t
        0x36t
        0x38t
        0x39t
        0x3at
        0x3t
        0x3bt
        0x3ct
        0x3ct
        0x3bt
        0x31t
        0x3dt
        0x34t
        0x3t
        0x3ct
        0x3ct
        0x30t
        0x3et
        0x3ft
        0x3t
        0x33t
        0x34t
        0x35t
        0x3ct
        0x2et
        0x36t
        0x3t
        0x3et
        0x3et
        0x30t
        0x3t
        0x40t
        0x3t
        0x33t
        0x3t
        0x35t
        0x3et
        0x2et
        0x41t
        0x41t
        0x3t
        0x42t
        0x42t
        0x3t
        0x31t
        0x31t
        0x30t
        0x3t
        0x43t
        0x3t
        0x33t
        0x34t
        0x35t
        0x31t
        0x2et
        0x44t
        0x44t
        0x3t
        0x45t
        0x45t
        0x3t
        0x46t
        0x46t
        0x3t
        0x8t
        0x8t
        0x47t
        0x8t
        0x3t
        0x48t
        0x48t
        0x49t
        0x48t
        0x3t
        0x3t
        0x3t
        0x0t
    .end array-data
.end method

.method private static init__json_key_offsets_0()[S
    .locals 1

    .prologue
    const/16 v0, 0x27

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 2
        0x0s
        0x0s
        0xbs
        0xds
        0xes
        0x10s
        0x19s
        0x1fs
        0x25s
        0x27s
        0x32s
        0x39s
        0x40s
        0x49s
        0x4as
        0x53s
        0x55s
        0x57s
        0x60s
        0x62s
        0x64s
        0x65s
        0x67s
        0x69s
        0x74s
        0x7bs
        0x82s
        0x8ds
        0x8es
        0x99s
        0x9bs
        0x9ds
        0xa8s
        0xaas
        0xacs
        0xaes
        0xb3s
        0xb8s
        0xb8s
    .end array-data
.end method

.method private static init__json_range_lengths_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x27

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
        0x1t
        0x1t
        0x1t
        0x0t
        0x1t
        0x0t
        0x0t
        0x1t
        0x0t
        0x1t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x1t
        0x0t
        0x1t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
        0x1t
        0x1t
        0x0t
        0x0t
    .end array-data
.end method

.method private static init__json_single_lengths_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x27

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x0t
        0x9t
        0x2t
        0x1t
        0x2t
        0x7t
        0x4t
        0x4t
        0x2t
        0x9t
        0x7t
        0x7t
        0x7t
        0x1t
        0x7t
        0x2t
        0x2t
        0x7t
        0x2t
        0x2t
        0x1t
        0x2t
        0x2t
        0x9t
        0x7t
        0x7t
        0x9t
        0x1t
        0x9t
        0x2t
        0x2t
        0x9t
        0x2t
        0x2t
        0x2t
        0x3t
        0x3t
        0x0t
        0x0t
    .end array-data
.end method

.method private static init__json_trans_actions_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x4a

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0xdt
        0x0t
        0xft
        0x0t
        0x0t
        0x7t
        0x3t
        0xbt
        0x1t
        0xbt
        0x11t
        0x0t
        0x14t
        0x0t
        0x0t
        0x5t
        0x1t
        0x1t
        0x1t
        0x0t
        0x0t
        0x0t
        0xbt
        0xdt
        0xft
        0x0t
        0x7t
        0x3t
        0x1t
        0x1t
        0x1t
        0x1t
        0x17t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0xbt
        0xbt
        0x0t
        0xbt
        0xbt
        0xbt
        0xbt
        0xdt
        0x0t
        0xft
        0x0t
        0x0t
        0x7t
        0x9t
        0x3t
        0x1t
        0x1t
        0x1t
        0x1t
        0x1at
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0xbt
        0xbt
        0x0t
        0xbt
        0xbt
        0xbt
        0x1t
        0x0t
        0x0t
    .end array-data
.end method

.method private static init__json_trans_keys_0()[C
    .locals 1

    .prologue
    const/16 v0, 0xb9

    new-array v0, v0, [C

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 2
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x2as
        0x2fs
        0x22s
        0x2as
        0x2fs
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x7ds
        0x9s
        0xas
        0xds
        0x20s
        0x2fs
        0x3as
        0x9s
        0xas
        0xds
        0x20s
        0x2fs
        0x3as
        0x9s
        0xas
        0x2as
        0x2fs
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x9s
        0xas
        0xds
        0x20s
        0x2cs
        0x2fs
        0x7ds
        0x9s
        0xas
        0xds
        0x20s
        0x2cs
        0x2fs
        0x7ds
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x7ds
        0x9s
        0xas
        0x22s
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x7ds
        0x9s
        0xas
        0x2as
        0x2fs
        0x2as
        0x2fs
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x7ds
        0x9s
        0xas
        0x2as
        0x2fs
        0x2as
        0x2fs
        0x22s
        0x2as
        0x2fs
        0x2as
        0x2fs
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x9s
        0xas
        0xds
        0x20s
        0x2cs
        0x2fs
        0x5ds
        0x9s
        0xas
        0xds
        0x20s
        0x2cs
        0x2fs
        0x5ds
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x22s
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x2as
        0x2fs
        0x2as
        0x2fs
        0xds
        0x20s
        0x22s
        0x2cs
        0x2fs
        0x3as
        0x5bs
        0x5ds
        0x7bs
        0x9s
        0xas
        0x2as
        0x2fs
        0x2as
        0x2fs
        0x2as
        0x2fs
        0xds
        0x20s
        0x2fs
        0x9s
        0xas
        0xds
        0x20s
        0x2fs
        0x9s
        0xas
        0x0s
    .end array-data
.end method

.method private static init__json_trans_targs_0()[B
    .locals 1

    .prologue
    const/16 v0, 0x4a

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        0x23t
        0x1t
        0x3t
        0x0t
        0x4t
        0x24t
        0x24t
        0x24t
        0x24t
        0x1t
        0x6t
        0x5t
        0xdt
        0x11t
        0x16t
        0x25t
        0x7t
        0x8t
        0x9t
        0x7t
        0x8t
        0x9t
        0x7t
        0xat
        0x14t
        0x15t
        0xbt
        0xbt
        0xbt
        0xct
        0x11t
        0x13t
        0x25t
        0xbt
        0xct
        0x13t
        0xet
        0x10t
        0xft
        0xet
        0xct
        0x12t
        0x11t
        0xbt
        0x9t
        0x5t
        0x18t
        0x17t
        0x1bt
        0x1ft
        0x22t
        0x19t
        0x26t
        0x19t
        0x19t
        0x1at
        0x1ft
        0x21t
        0x26t
        0x19t
        0x1at
        0x21t
        0x1ct
        0x1et
        0x1dt
        0x1ct
        0x1at
        0x20t
        0x1ft
        0x19t
        0x17t
        0x2t
        0x24t
        0x2t
    .end array-data
.end method


# virtual methods
.method protected bool(Ljava/lang/String;Z)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    invoke-direct {v0, p2}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(Z)V

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    return-void
.end method

.method public isStopped()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    return v0
.end method

.method protected number(Ljava/lang/String;DLjava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    invoke-direct {v0, p2, p3, p4}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(DLjava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    return-void
.end method

.method protected number(Ljava/lang/String;JLjava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    invoke-direct {v0, p2, p3, p4}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(JLjava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    return-void
.end method

.method public parse(Lcom/badlogic/gdx/files/FileHandle;)Lcom/badlogic/gdx/utils/JsonValue;
    .locals 4

    .prologue
    :try_start_0
    const-string v0, "\u0d5c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/badlogic/gdx/files/FileHandle;->reader(Ljava/lang/String;)Ljava/io/Reader;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-virtual {p0, v0}, Lcom/badlogic/gdx/utils/JsonReader;->parse(Ljava/io/Reader;)Lcom/badlogic/gdx/utils/JsonValue;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :catch_0
    move-exception v0

    new-instance v1, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u0d5d"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :catch_1
    move-exception v0

    new-instance v1, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u0d5e"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public parse(Ljava/io/InputStream;)Lcom/badlogic/gdx/utils/JsonValue;
    .locals 2

    .prologue
    :try_start_0
    new-instance v0, Ljava/io/InputStreamReader;

    const-string v1, "\u0d5c"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0, v0}, Lcom/badlogic/gdx/utils/JsonReader;->parse(Ljava/io/Reader;)Lcom/badlogic/gdx/utils/JsonValue;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    const-string v1, "\u0d5f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public parse(Ljava/io/Reader;)Lcom/badlogic/gdx/utils/JsonValue;
    .locals 5

    .prologue
    const/16 v0, 0x400

    new-array v0, v0, [C

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    :try_start_0
    array-length v3, v0

    sub-int/2addr v3, v2

    invoke-virtual {p1, v0, v2, v3}, Ljava/io/Reader;->read([CII)I

    move-result v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v4, -0x1

    if-ne v3, v4, :cond_0

    invoke-static {p1}, Lcom/badlogic/gdx/utils/StreamUtils;->closeQuietly(Ljava/io/Closeable;)V

    invoke-virtual {p0, v0, v1, v2}, Lcom/badlogic/gdx/utils/JsonReader;->parse([CII)Lcom/badlogic/gdx/utils/JsonValue;

    move-result-object p1

    return-object p1

    :cond_0
    if-nez v3, :cond_1

    :try_start_1
    array-length v3, v0

    mul-int/lit8 v3, v3, 0x2

    new-array v3, v3, [C

    array-length v4, v0

    invoke-static {v0, v1, v3, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v0, v3

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    add-int/2addr v2, v3

    goto :goto_0

    :goto_1
    :try_start_2
    new-instance v1, Lcom/badlogic/gdx/utils/SerializationException;

    const-string v2, "\u0d60"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    invoke-static {p1}, Lcom/badlogic/gdx/utils/StreamUtils;->closeQuietly(Ljava/io/Closeable;)V

    throw v0
.end method

.method public parse(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonValue;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->parse([CII)Lcom/badlogic/gdx/utils/JsonValue;

    move-result-object p1

    return-object p1
.end method

.method public parse([CII)Lcom/badlogic/gdx/utils/JsonValue;
    .locals 29

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p3

    const/4 v4, 0x0

    iput-boolean v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    const/4 v0, 0x4

    new-array v5, v0, [I

    move v7, v4

    move v9, v7

    move v11, v9

    move v12, v11

    move v14, v12

    move v15, v14

    move-object v8, v5

    const/4 v10, 0x1

    const/4 v13, 0x0

    move/from16 v5, p2

    :goto_0
    const-string v4, "\u0d61"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v0, "\u0d62"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v6, "\u0d63"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/16 v18, 0x5

    move/from16 v19, v11

    const/4 v11, 0x2

    if-eqz v9, :cond_3

    move/from16 v20, v12

    const/4 v12, 0x1

    if-eq v9, v12, :cond_2

    if-eq v9, v11, :cond_1

    const/4 v12, 0x4

    if-eq v9, v12, :cond_0

    goto/16 :goto_31

    :cond_0
    move/from16 v11, v19

    move/from16 v12, v20

    goto/16 :goto_27

    :cond_1
    move/from16 v25, v5

    move/from16 v22, v7

    move-object v5, v8

    :goto_1
    move/from16 v11, v19

    move/from16 v12, v20

    goto/16 :goto_26

    :cond_2
    const/4 v12, 0x4

    goto :goto_3

    :cond_3
    move/from16 v20, v12

    const/4 v12, 0x4

    if-ne v5, v3, :cond_4

    move v0, v12

    move v9, v0

    :goto_2
    move/from16 v11, v19

    move/from16 v12, v20

    goto :goto_0

    :cond_4
    if-nez v10, :cond_5

    move v0, v12

    move/from16 v9, v18

    goto :goto_2

    :cond_5
    :goto_3
    :try_start_0
    sget-object v9, Lcom/badlogic/gdx/utils/JsonReader;->_json_key_offsets:[S

    aget-short v9, v9, v10

    sget-object v16, Lcom/badlogic/gdx/utils/JsonReader;->_json_index_offsets:[S

    aget-short v16, v16, v10

    sget-object v21, Lcom/badlogic/gdx/utils/JsonReader;->_json_single_lengths:[B

    aget-byte v21, v21, v10
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_2

    if-lez v21, :cond_a

    add-int v22, v9, v21

    add-int/lit8 v23, v22, -0x1

    move v11, v9

    move/from16 v12, v23

    :goto_4
    if-ge v12, v11, :cond_6

    add-int v16, v16, v21

    move/from16 v9, v22

    goto :goto_7

    :cond_6
    sub-int v24, v12, v11

    const/16 v17, 0x1

    shr-int/lit8 v24, v24, 0x1

    add-int v24, v11, v24

    move/from16 v25, v11

    :try_start_1
    aget-char v11, v2, v5

    sget-object v26, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_keys:[C

    move/from16 v27, v12

    aget-char v12, v26, v24
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    if-ge v11, v12, :cond_7

    add-int/lit8 v12, v24, -0x1

    move/from16 v11, v25

    goto :goto_4

    :cond_7
    if-le v11, v12, :cond_8

    add-int/lit8 v11, v24, 0x1

    move/from16 v12, v27

    goto :goto_4

    :cond_8
    sub-int v24, v24, v9

    add-int v16, v16, v24

    :cond_9
    :goto_5
    move/from16 v25, v5

    goto :goto_b

    :catch_0
    move-exception v0

    move v10, v5

    :goto_6
    move-object v5, v0

    goto/16 :goto_33

    :cond_a
    :goto_7
    :try_start_2
    sget-object v11, Lcom/badlogic/gdx/utils/JsonReader;->_json_range_lengths:[B

    aget-byte v10, v11, v10

    if-lez v10, :cond_9

    shl-int/lit8 v11, v10, 0x1

    add-int/2addr v11, v9

    const/4 v12, 0x2

    sub-int/2addr v11, v12

    move v12, v9

    :goto_8
    if-ge v11, v12, :cond_b

    add-int v16, v16, v10

    goto :goto_5

    :cond_b
    sub-int v21, v11, v12

    const/16 v17, 0x1

    shr-int/lit8 v21, v21, 0x1

    and-int/lit8 v21, v21, -0x2

    add-int v21, v12, v21

    move/from16 v22, v10

    aget-char v10, v2, v5

    sget-object v24, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_keys:[C
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    move/from16 v25, v5

    :try_start_3
    aget-char v5, v24, v21

    if-ge v10, v5, :cond_c

    add-int/lit8 v11, v21, -0x2

    :goto_9
    move/from16 v10, v22

    move/from16 v5, v25

    goto :goto_8

    :cond_c
    add-int/lit8 v5, v21, 0x1

    aget-char v5, v24, v5

    if-le v10, v5, :cond_d

    add-int/lit8 v12, v21, 0x2

    goto :goto_9

    :cond_d
    sub-int v21, v21, v9

    const/4 v5, 0x1

    shr-int/lit8 v9, v21, 0x1

    add-int v16, v16, v9

    goto :goto_b

    :catch_1
    move-exception v0

    :goto_a
    move-object v5, v0

    move/from16 v10, v25

    goto/16 :goto_33

    :catch_2
    move-exception v0

    move/from16 v25, v5

    goto :goto_a

    :goto_b
    sget-object v5, Lcom/badlogic/gdx/utils/JsonReader;->_json_indicies:[B

    aget-byte v5, v5, v16

    sget-object v9, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_targs:[B

    aget-byte v9, v9, v5

    sget-object v10, Lcom/badlogic/gdx/utils/JsonReader;->_json_trans_actions:[B

    aget-byte v5, v10, v5

    if-eqz v5, :cond_35

    sget-object v10, Lcom/badlogic/gdx/utils/JsonReader;->_json_actions:[B

    add-int/lit8 v11, v5, 0x1

    aget-byte v5, v10, v5
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1

    move v12, v11

    move/from16 v11, v19

    move/from16 v10, v25

    :goto_c
    add-int/lit8 v16, v5, -0x1

    if-lez v5, :cond_34

    :try_start_4
    sget-object v5, Lcom/badlogic/gdx/utils/JsonReader;->_json_actions:[B

    add-int/lit8 v19, v12, 0x1

    aget-byte v5, v5, v12
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_6

    packed-switch v5, :pswitch_data_0

    :cond_e
    :goto_d
    move/from16 v22, v7

    :goto_e
    move-object v5, v8

    goto/16 :goto_25

    :pswitch_0
    add-int/lit8 v10, v10, 0x1

    move v5, v10

    const/4 v11, 0x0

    :goto_f
    :try_start_5
    aget-char v12, v2, v5
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0

    move/from16 v20, v10

    const/16 v10, 0x22

    if-eq v12, v10, :cond_11

    const/16 v10, 0x5c

    if-eq v12, v10, :cond_f

    const/4 v10, 0x1

    goto :goto_10

    :cond_f
    add-int/lit8 v5, v5, 0x1

    const/4 v10, 0x1

    const/4 v11, 0x1

    :goto_10
    add-int/2addr v5, v10

    if-ne v5, v3, :cond_10

    goto :goto_11

    :cond_10
    move/from16 v10, v20

    goto :goto_f

    :cond_11
    :goto_11
    add-int/lit8 v10, v5, -0x1

    move/from16 v22, v7

    move-object v5, v8

    move/from16 v28, v20

    move/from16 v20, v11

    move/from16 v11, v28

    goto/16 :goto_25

    :pswitch_1
    const/16 v5, 0xd

    move v11, v10

    if-eqz v14, :cond_17

    const/4 v15, 0x0

    :cond_12
    :try_start_6
    aget-char v12, v2, v11

    move/from16 v20, v15

    const/16 v15, 0xa

    if-eq v12, v15, :cond_1d

    if-eq v12, v5, :cond_1d

    const/16 v15, 0x2f

    if-eq v12, v15, :cond_14

    const/16 v15, 0x3a

    if-eq v12, v15, :cond_1d

    const/16 v15, 0x5c

    if-eq v12, v15, :cond_13

    goto :goto_12

    :cond_13
    const/4 v15, 0x1

    goto :goto_13

    :cond_14
    add-int/lit8 v12, v11, 0x1

    if-ne v12, v3, :cond_15

    goto :goto_12

    :cond_15
    aget-char v12, v2, v12

    const/16 v15, 0x2f

    if-eq v12, v15, :cond_1d

    const/16 v15, 0x2a

    if-ne v12, v15, :cond_16

    goto :goto_16

    :cond_16
    :goto_12
    move/from16 v15, v20

    :goto_13
    add-int/lit8 v11, v11, 0x1

    if-ne v11, v3, :cond_12

    move/from16 v20, v15

    goto :goto_16

    :catch_3
    move-exception v0

    move-object v5, v0

    move v10, v11

    goto/16 :goto_33

    :cond_17
    const/4 v12, 0x0

    :goto_14
    aget-char v15, v2, v11

    move/from16 v20, v12

    const/16 v12, 0xa

    if-eq v15, v12, :cond_1d

    if-eq v15, v5, :cond_1d

    const/16 v12, 0x2c

    if-eq v15, v12, :cond_1d

    const/16 v12, 0x2f

    if-eq v15, v12, :cond_19

    const/16 v12, 0x7d

    if-eq v15, v12, :cond_1d

    const/16 v12, 0x5c

    if-eq v15, v12, :cond_18

    const/16 v5, 0x5d

    if-eq v15, v5, :cond_1d

    goto :goto_15

    :cond_18
    const/16 v20, 0x1

    goto :goto_15

    :cond_19
    const/16 v12, 0x5c

    add-int/lit8 v5, v11, 0x1

    if-ne v5, v3, :cond_1a

    goto :goto_15

    :cond_1a
    aget-char v5, v2, v5
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_3

    const/16 v15, 0x2f

    if-eq v5, v15, :cond_1d

    const/16 v15, 0x2a

    if-ne v5, v15, :cond_1b

    goto :goto_16

    :cond_1b
    :goto_15
    add-int/lit8 v11, v11, 0x1

    if-ne v11, v3, :cond_1c

    goto :goto_16

    :cond_1c
    move/from16 v12, v20

    const/16 v5, 0xd

    goto :goto_14

    :cond_1d
    :goto_16
    add-int/lit8 v11, v11, -0x1

    move v5, v11

    :goto_17
    :try_start_7
    aget-char v11, v2, v5

    invoke-static {v11}, Ljava/lang/Character;->isSpace(C)Z

    move-result v11

    if-eqz v11, :cond_1e

    add-int/lit8 v5, v5, -0x1

    goto :goto_17

    :cond_1e
    move/from16 v22, v7

    move v11, v10

    const/4 v15, 0x1

    move v10, v5

    goto/16 :goto_e

    :pswitch_2
    add-int/lit8 v5, v10, 0x1

    aget-char v10, v2, v10

    const/16 v12, 0x2f

    if-ne v10, v12, :cond_20

    :goto_18
    if-eq v5, v3, :cond_1f

    aget-char v10, v2, v5
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_0

    const/16 v12, 0xa

    if-eq v10, v12, :cond_1f

    add-int/lit8 v5, v5, 0x1

    goto :goto_18

    :cond_1f
    add-int/lit8 v5, v5, -0x1

    move v10, v5

    goto/16 :goto_d

    :cond_20
    :goto_19
    add-int/lit8 v10, v5, 0x1

    if-ge v10, v3, :cond_e

    :try_start_8
    aget-char v12, v2, v5
    :try_end_8
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_5

    move/from16 v22, v5

    const/16 v5, 0x2a

    if-ne v12, v5, :cond_21

    :try_start_9
    aget-char v12, v2, v10
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_4

    const/16 v5, 0x2f

    if-eq v12, v5, :cond_e

    goto :goto_1b

    :catch_4
    move-exception v0

    :goto_1a
    move-object v5, v0

    move/from16 v10, v22

    goto/16 :goto_33

    :cond_21
    const/16 v5, 0x2f

    :goto_1b
    move v5, v10

    goto :goto_19

    :catch_5
    move-exception v0

    move/from16 v22, v5

    goto :goto_1a

    :pswitch_3
    :try_start_a
    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/utils/JsonReader;->pop()V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    if-eqz v0, :cond_22

    goto/16 :goto_32

    :cond_22
    add-int/lit8 v7, v7, -0x1

    aget v0, v8, v7

    :goto_1c
    move v5, v10

    move/from16 v12, v20

    const/4 v9, 0x2

    move v10, v0

    :goto_1d
    const/4 v0, 0x4

    goto/16 :goto_0

    :catch_6
    move-exception v0

    goto/16 :goto_6

    :pswitch_4
    invoke-virtual {v1, v13}, Lcom/badlogic/gdx/utils/JsonReader;->startArray(Ljava/lang/String;)V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    if-eqz v0, :cond_23

    goto/16 :goto_32

    :cond_23
    array-length v0, v8

    if-ne v7, v0, :cond_24

    array-length v0, v8

    const/4 v4, 0x2

    mul-int/2addr v0, v4

    invoke-static {v8, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    move-object v8, v0

    :cond_24
    add-int/lit8 v0, v7, 0x1

    aput v9, v8, v7

    const/16 v4, 0x17

    move v7, v0

    move v5, v10

    move/from16 v12, v20

    const/4 v0, 0x4

    const/4 v9, 0x2

    const/4 v13, 0x0

    move v10, v4

    goto/16 :goto_0

    :pswitch_5
    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/utils/JsonReader;->pop()V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    if-eqz v0, :cond_25

    goto/16 :goto_32

    :cond_25
    add-int/lit8 v7, v7, -0x1

    aget v0, v8, v7

    goto :goto_1c

    :pswitch_6
    invoke-virtual {v1, v13}, Lcom/badlogic/gdx/utils/JsonReader;->startObject(Ljava/lang/String;)V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    if-eqz v0, :cond_26

    goto/16 :goto_32

    :cond_26
    array-length v0, v8

    if-ne v7, v0, :cond_27

    array-length v0, v8

    const/4 v5, 0x2

    mul-int/2addr v0, v5

    invoke-static {v8, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    move-object v8, v0

    goto :goto_1e

    :cond_27
    const/4 v5, 0x2

    :goto_1e
    add-int/lit8 v0, v7, 0x1

    aput v9, v8, v7

    move v7, v0

    move v9, v5

    move v5, v10

    move/from16 v10, v18

    move/from16 v12, v20

    const/4 v0, 0x4

    const/4 v13, 0x0

    goto/16 :goto_0

    :pswitch_7
    const/4 v5, 0x2

    new-instance v12, Ljava/lang/String;

    sub-int v5, v10, v11

    invoke-direct {v12, v2, v11, v5}, Ljava/lang/String;-><init>([CII)V

    if-eqz v20, :cond_28

    invoke-virtual {v1, v12}, Lcom/badlogic/gdx/utils/JsonReader;->unescape(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object v12, v5

    :cond_28
    if-eqz v14, :cond_29

    move/from16 v22, v7

    move-object v5, v8

    const/4 v14, 0x0

    goto/16 :goto_24

    :cond_29
    if-eqz v15, :cond_31

    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2a

    const/4 v5, 0x1

    invoke-virtual {v1, v13, v5}, Lcom/badlogic/gdx/utils/JsonReader;->bool(Ljava/lang/String;Z)V

    :goto_1f
    move/from16 v22, v7

    move-object v5, v8

    goto/16 :goto_23

    :cond_2a
    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2b

    const/4 v5, 0x0

    invoke-virtual {v1, v13, v5}, Lcom/badlogic/gdx/utils/JsonReader;->bool(Ljava/lang/String;Z)V

    goto :goto_1f

    :cond_2b
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2c

    const/4 v5, 0x0

    invoke-virtual {v1, v13, v5}, Lcom/badlogic/gdx/utils/JsonReader;->string(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1f

    :cond_2c
    const/4 v5, 0x0

    const/4 v15, 0x1

    :goto_20
    if-ge v11, v10, :cond_2f

    move/from16 v21, v5

    aget-char v5, v2, v11
    :try_end_a
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_6

    move/from16 v22, v7

    const/16 v7, 0x2b

    if-eq v5, v7, :cond_2e

    const/16 v7, 0x45

    if-eq v5, v7, :cond_2d

    const/16 v7, 0x65

    if-eq v5, v7, :cond_2d

    const/16 v7, 0x2d

    if-eq v5, v7, :cond_2e

    const/16 v7, 0x2e

    if-eq v5, v7, :cond_2d

    packed-switch v5, :pswitch_data_1

    const/4 v15, 0x0

    const/16 v21, 0x0

    goto :goto_22

    :cond_2d
    const/4 v5, 0x1

    const/4 v15, 0x0

    goto :goto_21

    :cond_2e
    :pswitch_8
    move/from16 v5, v21

    :goto_21
    add-int/lit8 v11, v11, 0x1

    move/from16 v7, v22

    goto :goto_20

    :cond_2f
    move/from16 v21, v5

    move/from16 v22, v7

    :goto_22
    if-eqz v21, :cond_30

    move-object v5, v8

    :try_start_b
    invoke-static {v12}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v7

    invoke-virtual {v1, v13, v7, v8, v12}, Lcom/badlogic/gdx/utils/JsonReader;->number(Ljava/lang/String;DLjava/lang/String;)V

    goto :goto_23

    :cond_30
    move-object v5, v8

    if-eqz v15, :cond_32

    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7

    invoke-virtual {v1, v13, v7, v8, v12}, Lcom/badlogic/gdx/utils/JsonReader;->number(Ljava/lang/String;JLjava/lang/String;)V
    :try_end_b
    .catch Ljava/lang/NumberFormatException; {:try_start_b .. :try_end_b} :catch_7
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_23

    :cond_31
    move/from16 v22, v7

    move-object v5, v8

    :catch_7
    :cond_32
    :try_start_c
    invoke-virtual {v1, v13, v12}, Lcom/badlogic/gdx/utils/JsonReader;->string(Ljava/lang/String;Ljava/lang/String;)V

    :goto_23
    const/4 v12, 0x0

    :goto_24
    iget-boolean v7, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z
    :try_end_c
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_6

    if-eqz v7, :cond_33

    goto/16 :goto_32

    :cond_33
    move v11, v10

    move-object v13, v12

    const/4 v15, 0x0

    goto :goto_25

    :pswitch_9
    move/from16 v22, v7

    move-object v5, v8

    const/4 v14, 0x1

    :goto_25
    move-object v8, v5

    move/from16 v5, v16

    move/from16 v12, v19

    move/from16 v7, v22

    goto/16 :goto_c

    :cond_34
    move/from16 v22, v7

    move-object v5, v8

    move/from16 v25, v10

    move/from16 v12, v20

    move v10, v9

    goto :goto_26

    :cond_35
    move/from16 v22, v7

    move-object v5, v8

    move v10, v9

    goto/16 :goto_1

    :goto_26
    if-nez v10, :cond_36

    move-object v8, v5

    move/from16 v9, v18

    move/from16 v7, v22

    move/from16 v5, v25

    goto/16 :goto_1d

    :cond_36
    add-int/lit8 v7, v25, 0x1

    if-eq v7, v3, :cond_37

    move-object v8, v5

    move v5, v7

    move/from16 v7, v22

    const/4 v0, 0x4

    const/4 v9, 0x1

    goto/16 :goto_0

    :cond_37
    move v5, v7

    :goto_27
    if-ne v5, v3, :cond_46

    :try_start_d
    sget-object v7, Lcom/badlogic/gdx/utils/JsonReader;->_json_eof_actions:[B

    aget-byte v7, v7, v10

    sget-object v8, Lcom/badlogic/gdx/utils/JsonReader;->_json_actions:[B

    add-int/lit8 v9, v7, 0x1

    aget-byte v7, v8, v7

    :goto_28
    add-int/lit8 v8, v7, -0x1

    if-lez v7, :cond_46

    sget-object v7, Lcom/badlogic/gdx/utils/JsonReader;->_json_actions:[B

    add-int/lit8 v10, v9, 0x1

    aget-byte v7, v7, v9

    const/4 v9, 0x1

    if-eq v7, v9, :cond_38

    move-object/from16 v18, v0

    move-object/from16 p2, v4

    move v9, v5

    const/16 v0, 0x2e

    goto/16 :goto_30

    :cond_38
    new-instance v7, Ljava/lang/String;

    sub-int v9, v5, v11

    invoke-direct {v7, v2, v11, v9}, Ljava/lang/String;-><init>([CII)V
    :try_end_d
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_9

    if-eqz v12, :cond_39

    :try_start_e
    invoke-virtual {v1, v7}, Lcom/badlogic/gdx/utils/JsonReader;->unescape(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7
    :try_end_e
    .catch Ljava/lang/RuntimeException; {:try_start_e .. :try_end_e} :catch_0

    :cond_39
    if-eqz v14, :cond_3a

    move-object/from16 v18, v0

    move-object/from16 p2, v4

    move v9, v5

    move-object v5, v7

    const/16 v0, 0x2e

    const/4 v14, 0x0

    goto/16 :goto_2f

    :cond_3a
    if-eqz v15, :cond_43

    :try_start_f
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9
    :try_end_f
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_9

    if-eqz v9, :cond_3b

    const/4 v9, 0x1

    :try_start_10
    invoke-virtual {v1, v13, v9}, Lcom/badlogic/gdx/utils/JsonReader;->bool(Ljava/lang/String;Z)V
    :try_end_10
    .catch Ljava/lang/RuntimeException; {:try_start_10 .. :try_end_10} :catch_0

    :goto_29
    move-object/from16 v18, v0

    move-object/from16 p2, v4

    move v9, v5

    const/16 v0, 0x2e

    goto/16 :goto_2e

    :cond_3b
    const/4 v9, 0x1

    :try_start_11
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15
    :try_end_11
    .catch Ljava/lang/RuntimeException; {:try_start_11 .. :try_end_11} :catch_9

    if-eqz v15, :cond_3c

    const/4 v15, 0x0

    :try_start_12
    invoke-virtual {v1, v13, v15}, Lcom/badlogic/gdx/utils/JsonReader;->bool(Ljava/lang/String;Z)V
    :try_end_12
    .catch Ljava/lang/RuntimeException; {:try_start_12 .. :try_end_12} :catch_0

    goto :goto_29

    :cond_3c
    :try_start_13
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15
    :try_end_13
    .catch Ljava/lang/RuntimeException; {:try_start_13 .. :try_end_13} :catch_9

    if-eqz v15, :cond_3d

    const/4 v15, 0x0

    :try_start_14
    invoke-virtual {v1, v13, v15}, Lcom/badlogic/gdx/utils/JsonReader;->string(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_29

    :cond_3d
    move/from16 v16, v9

    const/4 v15, 0x0

    :goto_2a
    if-ge v11, v5, :cond_41

    aget-char v9, v2, v11
    :try_end_14
    .catch Ljava/lang/RuntimeException; {:try_start_14 .. :try_end_14} :catch_0

    move-object/from16 v18, v0

    const/16 v0, 0x2b

    if-eq v9, v0, :cond_3e

    const/16 v0, 0x45

    if-eq v9, v0, :cond_3f

    const/16 v0, 0x65

    if-eq v9, v0, :cond_3f

    const/16 v0, 0x2d

    if-eq v9, v0, :cond_3e

    const/16 v0, 0x2e

    if-eq v9, v0, :cond_40

    packed-switch v9, :pswitch_data_2

    const/4 v15, 0x0

    const/16 v16, 0x0

    goto :goto_2c

    :cond_3e
    const/16 v0, 0x2e

    goto :goto_2b

    :cond_3f
    const/16 v0, 0x2e

    :cond_40
    const/4 v15, 0x1

    const/16 v16, 0x0

    :goto_2b
    :pswitch_a
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, v18

    const/4 v9, 0x1

    goto :goto_2a

    :cond_41
    move-object/from16 v18, v0

    const/16 v0, 0x2e

    :goto_2c
    if-eqz v15, :cond_42

    move-object/from16 p2, v4

    move v9, v5

    :try_start_15
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v4

    invoke-virtual {v1, v13, v4, v5, v7}, Lcom/badlogic/gdx/utils/JsonReader;->number(Ljava/lang/String;DLjava/lang/String;)V

    goto :goto_2e

    :catch_8
    move-exception v0

    :goto_2d
    move-object v5, v0

    move v10, v9

    goto :goto_33

    :cond_42
    move-object/from16 p2, v4

    move v9, v5

    if-eqz v16, :cond_44

    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-virtual {v1, v13, v4, v5, v7}, Lcom/badlogic/gdx/utils/JsonReader;->number(Ljava/lang/String;JLjava/lang/String;)V
    :try_end_15
    .catch Ljava/lang/NumberFormatException; {:try_start_15 .. :try_end_15} :catch_a
    .catch Ljava/lang/RuntimeException; {:try_start_15 .. :try_end_15} :catch_8

    goto :goto_2e

    :catch_9
    move-exception v0

    move v9, v5

    goto :goto_2d

    :cond_43
    move-object/from16 v18, v0

    move-object/from16 p2, v4

    move v9, v5

    const/16 v0, 0x2e

    :catch_a
    :cond_44
    :try_start_16
    invoke-virtual {v1, v13, v7}, Lcom/badlogic/gdx/utils/JsonReader;->string(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2e
    const/4 v5, 0x0

    :goto_2f
    iget-boolean v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z
    :try_end_16
    .catch Ljava/lang/RuntimeException; {:try_start_16 .. :try_end_16} :catch_8

    if-eqz v4, :cond_45

    move v10, v9

    goto :goto_32

    :cond_45
    move-object v13, v5

    move v11, v9

    const/4 v15, 0x0

    :goto_30
    move-object/from16 v4, p2

    move v7, v8

    move v5, v9

    move v9, v10

    move-object/from16 v0, v18

    goto/16 :goto_28

    :cond_46
    move v9, v5

    move v5, v9

    :goto_31
    move v10, v5

    :goto_32
    const/4 v5, 0x0

    :goto_33
    iget-object v0, v1, Lcom/badlogic/gdx/utils/JsonReader;->root:Lcom/badlogic/gdx/utils/JsonValue;

    const/4 v4, 0x0

    iput-object v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->root:Lcom/badlogic/gdx/utils/JsonValue;

    iput-object v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iget-object v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->lastChild:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v4}, Lcom/badlogic/gdx/utils/Array;->clear()V

    iget-boolean v4, v1, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    if-nez v4, :cond_4d

    if-ge v10, v3, :cond_49

    const/4 v0, 0x0

    const/4 v6, 0x1

    :goto_34
    if-ge v0, v10, :cond_48

    aget-char v4, v2, v0

    const/16 v7, 0xa

    if-ne v4, v7, :cond_47

    add-int/lit8 v6, v6, 0x1

    :cond_47
    add-int/lit8 v0, v0, 0x1

    goto :goto_34

    :cond_48
    add-int/lit8 v0, v10, -0x20

    const/4 v4, 0x0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-instance v4, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u0d64"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "\u0d65"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v6, Ljava/lang/String;

    sub-int v8, v10, v0

    invoke-direct {v6, v2, v0, v8}, Ljava/lang/String;-><init>([CII)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\u0d66"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/String;

    const/16 v6, 0x40

    sub-int/2addr v3, v10

    invoke-static {v6, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-direct {v0, v2, v10, v3}, Ljava/lang/String;-><init>([CII)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v5}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4

    :cond_49
    iget-object v3, v1, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    iget v4, v3, Lcom/badlogic/gdx/utils/Array;->size:I

    if-eqz v4, :cond_4b

    invoke-virtual {v3}, Lcom/badlogic/gdx/utils/Array;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/utils/JsonValue;

    iget-object v2, v1, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v2}, Lcom/badlogic/gdx/utils/Array;->clear()V

    if-eqz v0, :cond_4a

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/JsonValue;->isObject()Z

    move-result v0

    if-eqz v0, :cond_4a

    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    const-string v2, "\u0d67"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4a
    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    const-string v2, "\u0d68"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4b
    if-nez v5, :cond_4c

    goto :goto_35

    :cond_4c
    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "\u0d69"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v2}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v5}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_4d
    :goto_35
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x30
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x30
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
    .end packed-switch
.end method

.method protected pop()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->pop()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/utils/JsonValue;

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->root:Lcom/badlogic/gdx/utils/JsonValue;

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    iget v0, v0, Lcom/badlogic/gdx/utils/JsonValue;->size:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->lastChild:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->pop()Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    iget v1, v0, Lcom/badlogic/gdx/utils/Array;->size:I

    if-lez v1, :cond_1

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/utils/JsonValue;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    return-void
.end method

.method protected startArray(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    .prologue
    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    sget-object v1, Lcom/badlogic/gdx/utils/JsonValue$ValueType;->array:Lcom/badlogic/gdx/utils/JsonValue$ValueType;

    invoke-direct {v0, v1}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(Lcom/badlogic/gdx/utils/JsonValue$ValueType;)V

    iget-object v1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    if-eqz v1, :cond_0

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    :cond_0
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {p1, v0}, Lcom/badlogic/gdx/utils/Array;->add(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    return-void
.end method

.method protected startObject(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    .prologue
    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    sget-object v1, Lcom/badlogic/gdx/utils/JsonValue$ValueType;->object:Lcom/badlogic/gdx/utils/JsonValue$ValueType;

    invoke-direct {v0, v1}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(Lcom/badlogic/gdx/utils/JsonValue$ValueType;)V

    iget-object v1, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    if-eqz v1, :cond_0

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    :cond_0
    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonReader;->elements:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {p1, v0}, Lcom/badlogic/gdx/utils/Array;->add(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->current:Lcom/badlogic/gdx/utils/JsonValue;

    return-void
.end method

.method public stop()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonReader;->stop:Z

    return-void
.end method

.method protected string(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    new-instance v0, Lcom/badlogic/gdx/utils/JsonValue;

    invoke-direct {v0, p2}, Lcom/badlogic/gdx/utils/JsonValue;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/badlogic/gdx/utils/JsonReader;->addChild(Ljava/lang/String;Lcom/badlogic/gdx/utils/JsonValue;)V

    return-void
.end method

.method protected unescape(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .prologue
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    new-instance v1, Lcom/badlogic/gdx/utils/StringBuilder;

    add-int/lit8 v2, v0, 0x10

    invoke-direct {v1, v2}, Lcom/badlogic/gdx/utils/StringBuilder;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_9

    add-int/lit8 v3, v2, 0x1

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x5c

    if-eq v4, v5, :cond_0

    invoke-virtual {v1, v4}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    move v2, v3

    goto :goto_0

    :cond_0
    if-ne v3, v0, :cond_1

    goto/16 :goto_2

    :cond_1
    add-int/lit8 v4, v2, 0x2

    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v6, 0x75

    if-ne v3, v6, :cond_2

    add-int/lit8 v2, v2, 0x6

    invoke-virtual {p1, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x10

    invoke-static {v3, v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Character;->toChars(I)[C

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/badlogic/gdx/utils/StringBuilder;->append([C)Lcom/badlogic/gdx/utils/StringBuilder;

    goto :goto_0

    :cond_2
    const/16 v2, 0x22

    if-eq v3, v2, :cond_8

    const/16 v2, 0x2f

    if-eq v3, v2, :cond_8

    if-eq v3, v5, :cond_8

    const/16 v2, 0x62

    if-eq v3, v2, :cond_7

    const/16 v2, 0x66

    if-eq v3, v2, :cond_6

    const/16 v2, 0x6e

    if-eq v3, v2, :cond_5

    const/16 v2, 0x72

    if-eq v3, v2, :cond_4

    const/16 v2, 0x74

    if-ne v3, v2, :cond_3

    const/16 v3, 0x9

    goto :goto_1

    :cond_3
    new-instance p1, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\u0d6a"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const/16 v3, 0xd

    goto :goto_1

    :cond_5
    const/16 v3, 0xa

    goto :goto_1

    :cond_6
    const/16 v3, 0xc

    goto :goto_1

    :cond_7
    const/16 v3, 0x8

    :cond_8
    :goto_1
    invoke-virtual {v1, v3}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    move v2, v4

    goto :goto_0

    :cond_9
    :goto_2
    invoke-virtual {v1}, Lcom/badlogic/gdx/utils/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
