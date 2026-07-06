.class public final Lio/appmetrica/analytics/impl/Ed;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# static fields
.field public static final a:Lio/appmetrica/analytics/impl/Dd;

.field public static final b:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/Dd;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Dd;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/Ed;->a:Lio/appmetrica/analytics/impl/Dd;

    sget-object v0, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;->UNKNOWN:Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    sget-object v2, Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;->CRASHPAD:Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;

    const/4 v3, 0x3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    const/4 v3, 0x2

    new-array v3, v3, [Lkotlin/Pair;

    aput-object v0, v3, v1

    const/4 v0, 0x1

    aput-object v2, v3, v0

    invoke-static {v3}, Lkotlin/collections/c;->m([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/Ed;->b:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/W5;)Lio/appmetrica/analytics/impl/Kd;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Kd;)Lio/appmetrica/analytics/impl/W5;
    .locals 5

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/W5;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/W5;-><init>()V

    const/4 v1, 0x1

    iput v1, v0, Lio/appmetrica/analytics/impl/W5;->f:I

    new-instance v1, Lio/appmetrica/analytics/impl/V5;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/V5;-><init>()V

    iget-object v2, p1, Lio/appmetrica/analytics/impl/Kd;->a:[B

    iput-object v2, v1, Lio/appmetrica/analytics/impl/V5;->a:[B

    new-instance v2, Lio/appmetrica/analytics/impl/Z5;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/Z5;-><init>()V

    sget-object v3, Lio/appmetrica/analytics/impl/Ed;->b:Ljava/util/Map;

    iget-object v4, p1, Lio/appmetrica/analytics/impl/Kd;->b:Lio/appmetrica/analytics/impl/Hd;

    iget-object v4, v4, Lio/appmetrica/analytics/impl/Hd;->a:Lio/appmetrica/analytics/ndkcrashesapi/internal/NativeCrashSource;

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    iput v3, v2, Lio/appmetrica/analytics/impl/Z5;->a:I

    :cond_0
    iget-object p1, p1, Lio/appmetrica/analytics/impl/Kd;->b:Lio/appmetrica/analytics/impl/Hd;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Hd;->b:Ljava/lang/String;

    if-nez p1, :cond_1

    const-string p1, ""

    :cond_1
    iput-object p1, v2, Lio/appmetrica/analytics/impl/Z5;->b:Ljava/lang/String;

    iput-object v2, v1, Lio/appmetrica/analytics/impl/V5;->b:Lio/appmetrica/analytics/impl/Z5;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/W5;->g:Lio/appmetrica/analytics/impl/V5;

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Kd;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Ed;->a(Lio/appmetrica/analytics/impl/Kd;)Lio/appmetrica/analytics/impl/W5;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/W5;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
