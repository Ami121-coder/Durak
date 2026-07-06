.class public final Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues$Companion;
    }
.end annotation


# static fields
.field public static final CAR:Ljava/lang/String;

.field public static final Companion:Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues$Companion;

.field public static final PHONE:Ljava/lang/String;

.field public static final TABLET:Ljava/lang/String;

.field public static final TV:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "\uf55b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;->TV:Ljava/lang/String;

    const-string v0, "\uf55c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;->CAR:Ljava/lang/String;

    const-string v0, "\uf55d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;->PHONE:Ljava/lang/String;

    const-string v0, "\uf55e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;->TABLET:Ljava/lang/String;

    new-instance v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues$Companion;-><init>(Lkotlin/jvm/internal/i;)V

    sput-object v0, Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues;->Companion:Lio/appmetrica/analytics/coreapi/internal/constants/DeviceTypeValues$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
