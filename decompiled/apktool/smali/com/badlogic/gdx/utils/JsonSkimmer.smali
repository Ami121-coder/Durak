.class public Lcom/badlogic/gdx/utils/JsonSkimmer;
.super Ljava/lang/Object;
.source "SourceFile"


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
.field private stop:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_actions:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_key_offsets_0()[S

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_key_offsets:[S

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_trans_keys_0()[C

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_keys:[C

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_single_lengths_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_single_lengths:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_range_lengths_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_range_lengths:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_index_offsets_0()[S

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_index_offsets:[S

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_indicies_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_indicies:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_trans_targs_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_targs:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_trans_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_actions:[B

    invoke-static {}, Lcom/badlogic/gdx/utils/JsonSkimmer;->init__json_eof_actions_0()[B

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_eof_actions:[B

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public isStopped()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    return v0
.end method

.method public parse(Lcom/badlogic/gdx/files/FileHandle;)V
    .locals 4

    .prologue
    :try_start_0
    const-string v0, "\u0d6b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/badlogic/gdx/files/FileHandle;->reader(Ljava/lang/String;)Ljava/io/Reader;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-virtual {p0, v0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->parse(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u0d6c"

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

    const-string v3, "\u0d6d"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public parse(Ljava/io/InputStream;)V
    .locals 2

    .prologue
    :try_start_0
    new-instance v0, Ljava/io/InputStreamReader;

    const-string v1, "\u0d6b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0, v0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->parse(Ljava/io/Reader;)V

    return-void

    :catch_0
    move-exception p1

    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    const-string v1, "\u0d6e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public parse(Ljava/io/Reader;)V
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

    invoke-virtual {p0, v0, v1, v2}, Lcom/badlogic/gdx/utils/JsonSkimmer;->parse([CII)V

    return-void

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

    const-string v2, "\u0d6f"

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

.method public parse(Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->parse([CII)V

    return-void
.end method

.method public parse([CII)V
    .locals 25

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p3

    const/4 v4, 0x0

    iput-boolean v4, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    const/4 v0, 0x4

    new-array v5, v0, [I

    const/4 v6, 0x1

    move v7, v4

    move v9, v7

    move v11, v9

    move v12, v11

    move v13, v12

    move v15, v13

    move-object v8, v5

    move v10, v6

    const/4 v14, 0x0

    move/from16 v5, p2

    :goto_0
    const/16 v16, 0x5

    const/4 v4, 0x2

    if-eqz v9, :cond_0

    if-eq v9, v6, :cond_2

    if-eq v9, v4, :cond_2b

    if-eq v9, v0, :cond_2d

    goto/16 :goto_21

    :cond_0
    if-ne v5, v3, :cond_1

    move v9, v0

    :goto_1
    const/4 v4, 0x0

    goto :goto_0

    :cond_1
    if-nez v10, :cond_2

    move/from16 v9, v16

    goto :goto_1

    :cond_2
    :try_start_0
    sget-object v9, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_key_offsets:[S

    aget-short v9, v9, v10

    sget-object v17, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_index_offsets:[S

    aget-short v17, v17, v10

    sget-object v18, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_single_lengths:[B

    aget-byte v18, v18, v10
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_5

    if-lez v18, :cond_6

    add-int v19, v9, v18

    add-int/lit8 v20, v19, -0x1

    move v4, v9

    move/from16 v0, v20

    :goto_2
    if-ge v0, v4, :cond_3

    add-int v17, v17, v18

    move/from16 v9, v19

    goto :goto_6

    :cond_3
    sub-int v21, v0, v4

    shr-int/lit8 v21, v21, 0x1

    add-int v21, v4, v21

    :try_start_1
    aget-char v6, v2, v5

    sget-object v22, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_keys:[C

    move/from16 v23, v0

    aget-char v0, v22, v21
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    if-ge v6, v0, :cond_4

    add-int/lit8 v0, v21, -0x1

    :goto_3
    const/4 v6, 0x1

    goto :goto_2

    :cond_4
    if-le v6, v0, :cond_5

    add-int/lit8 v4, v21, 0x1

    move/from16 v0, v23

    goto :goto_3

    :cond_5
    sub-int v21, v21, v9

    add-int v17, v17, v21

    goto :goto_9

    :catch_0
    move-exception v0

    :goto_4
    move-object v7, v0

    :goto_5
    const/4 v6, 0x1

    goto/16 :goto_22

    :cond_6
    :goto_6
    :try_start_2
    sget-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_range_lengths:[B

    aget-byte v0, v0, v10
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_6

    if-lez v0, :cond_a

    shl-int/lit8 v4, v0, 0x1

    add-int/2addr v4, v9

    const/4 v6, 0x2

    sub-int/2addr v4, v6

    move v6, v9

    :goto_7
    if-ge v4, v6, :cond_7

    :goto_8
    add-int v17, v17, v0

    goto :goto_9

    :cond_7
    sub-int v10, v4, v6

    const/16 v18, 0x1

    shr-int/lit8 v10, v10, 0x1

    and-int/lit8 v10, v10, -0x2

    add-int/2addr v10, v6

    move/from16 v18, v0

    :try_start_3
    aget-char v0, v2, v5

    sget-object v19, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_keys:[C

    move/from16 v21, v4

    aget-char v4, v19, v10

    if-ge v0, v4, :cond_8

    add-int/lit8 v4, v10, -0x2

    move/from16 v0, v18

    goto :goto_7

    :cond_8
    add-int/lit8 v4, v10, 0x1

    aget-char v4, v19, v4
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0

    if-le v0, v4, :cond_9

    add-int/lit8 v6, v10, 0x2

    move/from16 v0, v18

    move/from16 v4, v21

    goto :goto_7

    :cond_9
    sub-int/2addr v10, v9

    const/4 v4, 0x1

    shr-int/lit8 v0, v10, 0x1

    goto :goto_8

    :cond_a
    :goto_9
    :try_start_4
    sget-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_indicies:[B

    aget-byte v0, v0, v17

    sget-object v4, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_targs:[B

    aget-byte v4, v4, v0

    sget-object v6, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_trans_actions:[B

    aget-byte v0, v6, v0
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_6

    if-eqz v0, :cond_2a

    :try_start_5
    sget-object v6, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_actions:[B

    add-int/lit8 v9, v0, 0x1

    aget-byte v0, v6, v0

    :goto_a
    add-int/lit8 v6, v0, -0x1

    if-lez v0, :cond_2a

    sget-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_actions:[B

    add-int/lit8 v10, v9, 0x1

    aget-byte v0, v0, v9
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0

    packed-switch v0, :pswitch_data_0

    goto/16 :goto_1b

    :pswitch_0
    add-int/lit8 v5, v5, 0x1

    move v9, v5

    const/4 v0, 0x0

    :cond_b
    :try_start_6
    aget-char v11, v2, v9
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_1

    const/16 v12, 0x22

    if-eq v11, v12, :cond_d

    const/16 v12, 0x5c

    if-eq v11, v12, :cond_c

    :goto_b
    const/4 v11, 0x1

    goto :goto_c

    :cond_c
    add-int/lit8 v9, v9, 0x1

    const/4 v0, 0x1

    goto :goto_b

    :goto_c
    add-int/2addr v9, v11

    if-ne v9, v3, :cond_b

    :cond_d
    move v12, v0

    add-int/lit8 v0, v9, -0x1

    move v11, v5

    :cond_e
    move v5, v0

    goto/16 :goto_1b

    :catch_1
    move-exception v0

    move-object v7, v0

    move v5, v9

    goto/16 :goto_5

    :pswitch_1
    const/16 v0, 0xd

    if-eqz v13, :cond_14

    move v11, v5

    const/4 v12, 0x0

    :cond_f
    :try_start_7
    aget-char v15, v2, v11

    const/16 v9, 0xa

    if-eq v15, v9, :cond_1b

    if-eq v15, v0, :cond_1b

    const/16 v9, 0x2f

    if-eq v15, v9, :cond_11

    const/16 v9, 0x3a

    if-eq v15, v9, :cond_1b

    const/16 v9, 0x5c

    if-eq v15, v9, :cond_10

    goto :goto_d

    :cond_10
    const/4 v12, 0x1

    goto :goto_d

    :cond_11
    add-int/lit8 v9, v11, 0x1

    if-ne v9, v3, :cond_12

    goto :goto_d

    :cond_12
    aget-char v9, v2, v9
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_2

    const/16 v15, 0x2f

    if-eq v9, v15, :cond_1b

    const/16 v15, 0x2a

    if-ne v9, v15, :cond_13

    goto :goto_12

    :cond_13
    :goto_d
    add-int/lit8 v11, v11, 0x1

    if-ne v11, v3, :cond_f

    goto :goto_12

    :catch_2
    move-exception v0

    move-object v7, v0

    move v5, v11

    goto/16 :goto_5

    :cond_14
    move v9, v5

    const/4 v11, 0x0

    :goto_e
    :try_start_8
    aget-char v12, v2, v9

    const/16 v15, 0xa

    if-eq v12, v15, :cond_19

    if-eq v12, v0, :cond_19

    const/16 v15, 0x2c

    if-eq v12, v15, :cond_19

    const/16 v15, 0x2f

    if-eq v12, v15, :cond_16

    const/16 v15, 0x7d

    if-eq v12, v15, :cond_19

    const/16 v15, 0x5c

    if-eq v12, v15, :cond_15

    const/16 v0, 0x5d

    if-eq v12, v0, :cond_19

    goto :goto_f

    :cond_15
    const/4 v11, 0x1

    goto :goto_f

    :cond_16
    const/16 v15, 0x5c

    add-int/lit8 v0, v9, 0x1

    if-ne v0, v3, :cond_17

    goto :goto_f

    :cond_17
    aget-char v0, v2, v0
    :try_end_8
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_1

    const/16 v12, 0x2f

    if-eq v0, v12, :cond_19

    const/16 v12, 0x2a

    if-ne v0, v12, :cond_18

    goto :goto_10

    :cond_18
    :goto_f
    add-int/lit8 v9, v9, 0x1

    if-ne v9, v3, :cond_1a

    :cond_19
    :goto_10
    move v12, v11

    move v11, v9

    goto :goto_12

    :cond_1a
    const/16 v0, 0xd

    goto :goto_e

    :goto_11
    :try_start_9
    aget-char v0, v2, v11

    invoke-static {v0}, Ljava/lang/Character;->isSpace(C)Z

    move-result v0
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_2

    if-eqz v0, :cond_1c

    :cond_1b
    :goto_12
    add-int/lit8 v11, v11, -0x1

    goto :goto_11

    :cond_1c
    const/4 v15, 0x1

    move/from16 v24, v11

    move v11, v5

    move/from16 v5, v24

    goto/16 :goto_1b

    :pswitch_2
    add-int/lit8 v9, v5, 0x1

    :try_start_a
    aget-char v0, v2, v5
    :try_end_a
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_1

    const/16 v5, 0x2f

    if-ne v0, v5, :cond_1e

    move v5, v9

    :goto_13
    if-eq v5, v3, :cond_1d

    :try_start_b
    aget-char v0, v2, v5
    :try_end_b
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_0

    const/16 v9, 0xa

    if-eq v0, v9, :cond_1d

    add-int/lit8 v5, v5, 0x1

    goto :goto_13

    :cond_1d
    add-int/lit8 v5, v5, -0x1

    goto/16 :goto_1b

    :cond_1e
    move v5, v9

    :goto_14
    add-int/lit8 v0, v5, 0x1

    if-ge v0, v3, :cond_20

    :try_start_c
    aget-char v9, v2, v5
    :try_end_c
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_3

    move/from16 v18, v5

    const/16 v5, 0x2a

    if-ne v9, v5, :cond_1f

    goto :goto_15

    :cond_1f
    const/16 v5, 0x2f

    goto :goto_16

    :catch_3
    move-exception v0

    move/from16 v18, v5

    goto/16 :goto_4

    :cond_20
    move/from16 v18, v5

    const/16 v5, 0x2a

    :goto_15
    :try_start_d
    aget-char v9, v2, v0
    :try_end_d
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_4

    const/16 v5, 0x2f

    if-eq v9, v5, :cond_e

    :goto_16
    move v5, v0

    goto :goto_14

    :catch_4
    move-exception v0

    move-object v7, v0

    move/from16 v5, v18

    goto/16 :goto_5

    :pswitch_3
    :try_start_e
    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->pop()V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    if-eqz v0, :cond_21

    return-void

    :cond_21
    add-int/lit8 v7, v7, -0x1

    aget v10, v8, v7

    :goto_17
    const/4 v0, 0x4

    const/4 v4, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x2

    goto/16 :goto_0

    :pswitch_4
    const/4 v6, 0x0

    invoke-virtual {v1, v14, v6}, Lcom/badlogic/gdx/utils/JsonSkimmer;->push(Ljava/lang/String;Z)V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    if-eqz v0, :cond_22

    return-void

    :cond_22
    array-length v0, v8

    if-ne v7, v0, :cond_23

    array-length v0, v8

    const/4 v6, 0x2

    mul-int/2addr v0, v6

    invoke-static {v8, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    move-object v8, v0

    :cond_23
    add-int/lit8 v0, v7, 0x1

    aput v4, v8, v7

    const/16 v10, 0x17

    move v7, v0

    const/4 v0, 0x4

    const/4 v4, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x2

    :goto_18
    const/4 v14, 0x0

    goto/16 :goto_0

    :pswitch_5
    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->pop()V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    if-eqz v0, :cond_24

    return-void

    :cond_24
    add-int/lit8 v7, v7, -0x1

    aget v10, v8, v7

    goto :goto_17

    :pswitch_6
    const/4 v6, 0x1

    invoke-virtual {v1, v14, v6}, Lcom/badlogic/gdx/utils/JsonSkimmer;->push(Ljava/lang/String;Z)V

    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

    if-eqz v0, :cond_25

    return-void

    :cond_25
    array-length v0, v8

    if-ne v7, v0, :cond_26

    array-length v0, v8

    const/4 v9, 0x2

    mul-int/2addr v0, v9

    invoke-static {v8, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    move-object v8, v0

    goto :goto_19

    :cond_26
    const/4 v9, 0x2

    :goto_19
    add-int/lit8 v0, v7, 0x1

    aput v4, v8, v7

    move v7, v0

    move/from16 v10, v16

    const/4 v0, 0x4

    const/4 v4, 0x0

    const/4 v6, 0x1

    goto :goto_18

    :pswitch_7
    const/4 v9, 0x2

    new-instance v0, Ljava/lang/String;

    sub-int v9, v5, v11

    invoke-direct {v0, v2, v11, v9}, Ljava/lang/String;-><init>([CII)V

    if-eqz v12, :cond_27

    invoke-virtual {v1, v0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->unescape(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_27
    if-eqz v13, :cond_28

    move-object v14, v0

    const/16 v18, 0x0

    goto :goto_1a

    :cond_28
    invoke-virtual {v1, v14, v0, v15}, Lcom/badlogic/gdx/utils/JsonSkimmer;->value(Ljava/lang/String;Ljava/lang/String;Z)V

    move/from16 v18, v13

    const/4 v14, 0x0

    :goto_1a
    iget-boolean v0, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z
    :try_end_e
    .catch Ljava/lang/RuntimeException; {:try_start_e .. :try_end_e} :catch_0

    if-eqz v0, :cond_29

    return-void

    :cond_29
    move v11, v5

    move/from16 v13, v18

    const/4 v15, 0x0

    goto :goto_1b

    :pswitch_8
    const/4 v13, 0x1

    :goto_1b
    move v0, v6

    move v9, v10

    goto/16 :goto_a

    :cond_2a
    move v10, v4

    :cond_2b
    if-nez v10, :cond_2c

    move/from16 v9, v16

    const/4 v0, 0x4

    const/4 v4, 0x0

    const/4 v6, 0x1

    goto/16 :goto_0

    :cond_2c
    add-int/lit8 v5, v5, 0x1

    if-eq v5, v3, :cond_2d

    const/4 v0, 0x4

    const/4 v4, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x1

    goto/16 :goto_0

    :cond_2d
    if-ne v5, v3, :cond_32

    :try_start_f
    sget-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_eof_actions:[B

    aget-byte v0, v0, v10

    sget-object v4, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_actions:[B

    add-int/lit8 v6, v0, 0x1

    aget-byte v0, v4, v0

    :goto_1c
    add-int/lit8 v4, v0, -0x1

    if-lez v0, :cond_32

    sget-object v0, Lcom/badlogic/gdx/utils/JsonSkimmer;->_json_actions:[B

    add-int/lit8 v7, v6, 0x1

    aget-byte v0, v0, v6
    :try_end_f
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_6

    const/4 v6, 0x1

    if-eq v0, v6, :cond_2e

    goto :goto_20

    :cond_2e
    :try_start_10
    new-instance v0, Ljava/lang/String;

    sub-int v8, v5, v11

    invoke-direct {v0, v2, v11, v8}, Ljava/lang/String;-><init>([CII)V

    if-eqz v12, :cond_2f

    invoke-virtual {v1, v0}, Lcom/badlogic/gdx/utils/JsonSkimmer;->unescape(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1e

    :catch_5
    move-exception v0

    :goto_1d
    move-object v7, v0

    goto :goto_22

    :cond_2f
    :goto_1e
    if-eqz v13, :cond_30

    const/4 v13, 0x0

    goto :goto_1f

    :cond_30
    invoke-virtual {v1, v14, v0, v15}, Lcom/badlogic/gdx/utils/JsonSkimmer;->value(Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 v0, 0x0

    :goto_1f
    iget-boolean v8, v1, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z
    :try_end_10
    .catch Ljava/lang/RuntimeException; {:try_start_10 .. :try_end_10} :catch_5

    if-eqz v8, :cond_31

    return-void

    :cond_31
    move-object v14, v0

    move v11, v5

    const/4 v15, 0x0

    :goto_20
    move v0, v4

    move v6, v7

    goto :goto_1c

    :catch_6
    move-exception v0

    const/4 v6, 0x1

    goto :goto_1d

    :cond_32
    const/4 v6, 0x1

    :goto_21
    const/4 v7, 0x0

    :goto_22
    if-ge v5, v3, :cond_35

    move v0, v6

    const/4 v6, 0x0

    :goto_23
    if-ge v6, v5, :cond_34

    aget-char v4, v2, v6

    const/16 v8, 0xa

    if-ne v4, v8, :cond_33

    add-int/lit8 v0, v0, 0x1

    :cond_33
    add-int/lit8 v6, v6, 0x1

    goto :goto_23

    :cond_34
    add-int/lit8 v4, v5, -0x20

    const/4 v6, 0x0

    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    new-instance v6, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "\u0d70"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "\u0d71"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/String;

    sub-int v9, v5, v4

    invoke-direct {v0, v2, v4, v9}, Ljava/lang/String;-><init>([CII)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\u0d72"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/String;

    const/16 v4, 0x40

    sub-int/2addr v3, v5

    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-direct {v0, v2, v5, v3}, Ljava/lang/String;-><init>([CII)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0, v7}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v6

    :cond_35
    if-nez v7, :cond_36

    return-void

    :cond_36
    new-instance v0, Lcom/badlogic/gdx/utils/SerializationException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "\u0d73"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v2}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v7}, Lcom/badlogic/gdx/utils/SerializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected pop()V
    .locals 0

    return-void
.end method

.method protected push(Ljava/lang/String;Z)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    return-void
.end method

.method public stop()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonSkimmer;->stop:Z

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

    const-string v1, "\u0d74"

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

.method protected value(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    return-void
.end method
