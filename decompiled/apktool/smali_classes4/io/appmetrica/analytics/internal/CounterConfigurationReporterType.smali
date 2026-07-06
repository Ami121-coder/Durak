.class public final enum Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum COMMUTATION:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final enum CRASH:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final Companion:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;

.field public static final enum MAIN:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final enum MANUAL:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final enum SELF_DIAGNOSTIC_MAIN:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final enum SELF_DIAGNOSTIC_MANUAL:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field public static final enum SELF_SDK:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

.field private static final synthetic b:[Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v1, "\ufe27"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufe28"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->MAIN:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v1, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v2, "\ufe29"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "\ufe2a"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-direct {v1, v5, v2, v4}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v1, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->MANUAL:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v2, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v4, "\ufe2b"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "\ufe2c"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x2

    invoke-direct {v2, v7, v4, v6}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->SELF_SDK:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v4, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v6, "\ufe2d"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "\ufe2e"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x3

    invoke-direct {v4, v9, v6, v8}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v4, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->COMMUTATION:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v6, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v8, "\ufe2f"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v10, "\ufe30"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x4

    invoke-direct {v6, v11, v8, v10}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v6, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->SELF_DIAGNOSTIC_MAIN:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v8, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v10, "\ufe31"

    invoke-static {v10}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v12, "\ufe32"

    invoke-static {v12}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x5

    invoke-direct {v8, v13, v10, v12}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v8, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->SELF_DIAGNOSTIC_MANUAL:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v10, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const-string v12, "\ufe33"

    invoke-static {v12}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const-string v14, "\ufe34"

    invoke-static {v14}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x6

    invoke-direct {v10, v15, v12, v14}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v10, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->CRASH:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    const/4 v12, 0x7

    new-array v12, v12, [Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    aput-object v0, v12, v3

    aput-object v1, v12, v5

    aput-object v2, v12, v7

    aput-object v4, v12, v9

    aput-object v6, v12, v11

    aput-object v8, v12, v13

    aput-object v10, v12, v15

    sput-object v12, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->b:[Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    new-instance v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;-><init>(Lkotlin/jvm/internal/i;)V

    sput-object v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->Companion:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;

    return-void
.end method

.method private constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->a:Ljava/lang/String;

    return-void
.end method

.method public static final fromStringValue(Ljava/lang/String;)Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->Companion:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType$Companion;->fromStringValue(Ljava/lang/String;)Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->b:[Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    return-object v0
.end method


# virtual methods
.method public final getStringValue()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->a:Ljava/lang/String;

    return-object v0
.end method
