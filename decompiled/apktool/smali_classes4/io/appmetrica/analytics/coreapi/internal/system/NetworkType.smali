.class public final enum Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum BLUETOOTH:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum CELL:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum ETHERNET:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum LOWPAN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum MOBILE_DUN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum MOBILE_HIPRI:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum MOBILE_MMS:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum MOBILE_SUPL:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum OFFLINE:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum UNDEFINED:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum VPN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum WIFI:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum WIFI_AWARE:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field public static final enum WIMAX:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

.field private static final synthetic a:[Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    new-instance v0, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v1, "\uf5a6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->WIFI:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v1, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v3, "\uf5a7"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->CELL:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v3, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v5, "\uf5a8"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->ETHERNET:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v5, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v7, "\uf5a9"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->BLUETOOTH:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v7, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v9, "\uf5aa"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->VPN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v9, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v11, "\uf5ab"

    invoke-static {v11}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->LOWPAN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v11, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v13, "\uf5ac"

    invoke-static {v13}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->WIFI_AWARE:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v13, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v15, "\uf5ad"

    invoke-static {v15}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v13, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->MOBILE_DUN:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v15, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v14, "\uf5ae"

    invoke-static {v14}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const/16 v12, 0x8

    invoke-direct {v15, v14, v12}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v15, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->MOBILE_HIPRI:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v14, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v12, "\uf5af"

    invoke-static {v12}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/16 v10, 0x9

    invoke-direct {v14, v12, v10}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v14, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->MOBILE_MMS:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v12, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v10, "\uf5b0"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/16 v8, 0xa

    invoke-direct {v12, v10, v8}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v12, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->MOBILE_SUPL:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v10, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v8, "\uf5b1"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/16 v6, 0xb

    invoke-direct {v10, v8, v6}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v10, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->WIMAX:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v8, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v6, "\uf5b2"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/16 v4, 0xc

    invoke-direct {v8, v6, v4}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v8, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->OFFLINE:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    new-instance v6, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const-string v4, "\uf5b3"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/16 v2, 0xd

    invoke-direct {v6, v4, v2}, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;-><init>(Ljava/lang/String;I)V

    sput-object v6, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->UNDEFINED:Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const/16 v4, 0xe

    new-array v4, v4, [Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    const/16 v16, 0x0

    aput-object v0, v4, v16

    const/4 v0, 0x1

    aput-object v1, v4, v0

    const/4 v0, 0x2

    aput-object v3, v4, v0

    const/4 v0, 0x3

    aput-object v5, v4, v0

    const/4 v0, 0x4

    aput-object v7, v4, v0

    const/4 v0, 0x5

    aput-object v9, v4, v0

    const/4 v0, 0x6

    aput-object v11, v4, v0

    const/4 v0, 0x7

    aput-object v13, v4, v0

    const/16 v0, 0x8

    aput-object v15, v4, v0

    const/16 v0, 0x9

    aput-object v14, v4, v0

    const/16 v0, 0xa

    aput-object v12, v4, v0

    const/16 v0, 0xb

    aput-object v10, v4, v0

    const/16 v0, 0xc

    aput-object v8, v4, v0

    aput-object v6, v4, v2

    sput-object v4, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->a:[Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;->a:[Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/coreapi/internal/system/NetworkType;

    return-object v0
.end method
