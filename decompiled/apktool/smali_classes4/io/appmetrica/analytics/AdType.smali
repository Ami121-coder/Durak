.class public final enum Lio/appmetrica/analytics/AdType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/appmetrica/analytics/AdType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum APP_OPEN:Lio/appmetrica/analytics/AdType;

.field public static final enum BANNER:Lio/appmetrica/analytics/AdType;

.field public static final enum INTERSTITIAL:Lio/appmetrica/analytics/AdType;

.field public static final enum MREC:Lio/appmetrica/analytics/AdType;

.field public static final enum NATIVE:Lio/appmetrica/analytics/AdType;

.field public static final enum OTHER:Lio/appmetrica/analytics/AdType;

.field public static final enum REWARDED:Lio/appmetrica/analytics/AdType;

.field private static final synthetic a:[Lio/appmetrica/analytics/AdType;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, Lio/appmetrica/analytics/AdType;

    const-string v1, "\uf437"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/appmetrica/analytics/AdType;->NATIVE:Lio/appmetrica/analytics/AdType;

    new-instance v1, Lio/appmetrica/analytics/AdType;

    const-string v3, "\uf438"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lio/appmetrica/analytics/AdType;->BANNER:Lio/appmetrica/analytics/AdType;

    new-instance v3, Lio/appmetrica/analytics/AdType;

    const-string v5, "\uf439"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lio/appmetrica/analytics/AdType;->REWARDED:Lio/appmetrica/analytics/AdType;

    new-instance v5, Lio/appmetrica/analytics/AdType;

    const-string v7, "\uf43a"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lio/appmetrica/analytics/AdType;->INTERSTITIAL:Lio/appmetrica/analytics/AdType;

    new-instance v7, Lio/appmetrica/analytics/AdType;

    const-string v9, "\uf43b"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lio/appmetrica/analytics/AdType;->MREC:Lio/appmetrica/analytics/AdType;

    new-instance v9, Lio/appmetrica/analytics/AdType;

    const-string v11, "\uf43c"

    invoke-static {v11}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lio/appmetrica/analytics/AdType;->APP_OPEN:Lio/appmetrica/analytics/AdType;

    new-instance v11, Lio/appmetrica/analytics/AdType;

    const-string v13, "\uf43d"

    invoke-static {v13}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lio/appmetrica/analytics/AdType;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lio/appmetrica/analytics/AdType;->OTHER:Lio/appmetrica/analytics/AdType;

    const/4 v13, 0x7

    new-array v13, v13, [Lio/appmetrica/analytics/AdType;

    aput-object v0, v13, v2

    aput-object v1, v13, v4

    aput-object v3, v13, v6

    aput-object v5, v13, v8

    aput-object v7, v13, v10

    aput-object v9, v13, v12

    aput-object v11, v13, v14

    sput-object v13, Lio/appmetrica/analytics/AdType;->a:[Lio/appmetrica/analytics/AdType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/AdType;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/AdType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/AdType;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/AdType;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/AdType;->a:[Lio/appmetrica/analytics/AdType;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/AdType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/AdType;

    return-object v0
.end method
