.class public final enum Lio/appmetrica/analytics/StartupParamsItemStatus;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/appmetrica/analytics/StartupParamsItemStatus;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum FEATURE_DISABLED:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum FORBIDDEN_BY_CLIENT_CONFIG:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum INVALID_VALUE_FROM_PROVIDER:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum NETWORK_ERROR:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum OK:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum PROVIDER_UNAVAILABLE:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field public static final enum UNKNOWN_ERROR:Lio/appmetrica/analytics/StartupParamsItemStatus;

.field private static final synthetic a:[Lio/appmetrica/analytics/StartupParamsItemStatus;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v1, "\uf4a2"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/appmetrica/analytics/StartupParamsItemStatus;->OK:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v1, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v3, "\uf4a3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lio/appmetrica/analytics/StartupParamsItemStatus;->PROVIDER_UNAVAILABLE:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v3, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v5, "\uf4a4"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lio/appmetrica/analytics/StartupParamsItemStatus;->INVALID_VALUE_FROM_PROVIDER:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v5, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v7, "\uf4a5"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lio/appmetrica/analytics/StartupParamsItemStatus;->NETWORK_ERROR:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v7, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v9, "\uf4a6"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lio/appmetrica/analytics/StartupParamsItemStatus;->FEATURE_DISABLED:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v9, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v11, "\uf4a7"

    invoke-static {v11}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lio/appmetrica/analytics/StartupParamsItemStatus;->UNKNOWN_ERROR:Lio/appmetrica/analytics/StartupParamsItemStatus;

    new-instance v11, Lio/appmetrica/analytics/StartupParamsItemStatus;

    const-string v13, "\uf4a8"

    invoke-static {v13}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lio/appmetrica/analytics/StartupParamsItemStatus;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lio/appmetrica/analytics/StartupParamsItemStatus;->FORBIDDEN_BY_CLIENT_CONFIG:Lio/appmetrica/analytics/StartupParamsItemStatus;

    const/4 v13, 0x7

    new-array v13, v13, [Lio/appmetrica/analytics/StartupParamsItemStatus;

    aput-object v0, v13, v2

    aput-object v1, v13, v4

    aput-object v3, v13, v6

    aput-object v5, v13, v8

    aput-object v7, v13, v10

    aput-object v9, v13, v12

    aput-object v11, v13, v14

    sput-object v13, Lio/appmetrica/analytics/StartupParamsItemStatus;->a:[Lio/appmetrica/analytics/StartupParamsItemStatus;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/StartupParamsItemStatus;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/StartupParamsItemStatus;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/StartupParamsItemStatus;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/StartupParamsItemStatus;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/StartupParamsItemStatus;->a:[Lio/appmetrica/analytics/StartupParamsItemStatus;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/StartupParamsItemStatus;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/StartupParamsItemStatus;

    return-object v0
.end method
