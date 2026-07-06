.class public Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts$Values;,
        Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts$EncryptedRequestValues;
    }
.end annotation


# static fields
.field public static final ADV_ID:Ljava/lang/String;

.field public static final ANALYTICS_SDK_BUILD_NUMBER:Ljava/lang/String;

.field public static final ANALYTICS_SDK_BUILD_TYPE:Ljava/lang/String;

.field public static final ANALYTICS_SDK_VERSION_NAME:Ljava/lang/String;

.field public static final APP_FRAMEWORK:Ljava/lang/String;

.field public static final APP_ID:Ljava/lang/String;

.field public static final APP_PLATFORM:Ljava/lang/String;

.field public static final APP_SET_ID:Ljava/lang/String;

.field public static final APP_SET_ID_SCOPE:Ljava/lang/String;

.field public static final APP_VERSION:Ljava/lang/String;

.field public static final APP_VERSION_CODE:Ljava/lang/String;

.field public static final DEVICE_ID:Ljava/lang/String;

.field public static final DEVICE_TYPE:Ljava/lang/String;

.field public static final ENCRYPTED_REQUEST:Ljava/lang/String;

.field public static final HUAWEI_OAID:Ljava/lang/String;

.field public static final HUAWEI_OAID_LIMIT_TRACKING:Ljava/lang/String;

.field public static final LIMIT_AD_TRACKING:Ljava/lang/String;

.field public static final LOCALE:Ljava/lang/String;

.field public static final MANUFACTURER:Ljava/lang/String;

.field public static final MODEL:Ljava/lang/String;

.field public static final OS_API_LEVEL:Ljava/lang/String;

.field public static final OS_VERSION:Ljava/lang/String;

.field public static final PROTOCOL_VERSION:Ljava/lang/String;

.field public static final REQUEST_ID:Ljava/lang/String;

.field public static final ROOT_STATUS:Ljava/lang/String;

.field public static final SCALE_FACTOR:Ljava/lang/String;

.field public static final SCREEN_DPI:Ljava/lang/String;

.field public static final SCREEN_HEIGHT:Ljava/lang/String;

.field public static final SCREEN_WIDTH:Ljava/lang/String;

.field public static final UUID:Ljava/lang/String;

.field public static final YANDEX_ADV_ID:Ljava/lang/String;

.field public static final YANDEX_ADV_ID_LIMIT_TRACKING:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\ufeda"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->HUAWEI_OAID_LIMIT_TRACKING:Ljava/lang/String;

    const-string v0, "\ufedb"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ANALYTICS_SDK_BUILD_NUMBER:Ljava/lang/String;

    const-string v0, "\ufedc"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_SET_ID_SCOPE:Ljava/lang/String;

    const-string v0, "\ufedd"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ANALYTICS_SDK_VERSION_NAME:Ljava/lang/String;

    const-string v0, "\ufede"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_FRAMEWORK:Ljava/lang/String;

    const-string v0, "\ufedf"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->REQUEST_ID:Ljava/lang/String;

    const-string v0, "\ufee0"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_VERSION:Ljava/lang/String;

    const-string v0, "\ufee1"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->OS_API_LEVEL:Ljava/lang/String;

    const-string v0, "\ufee2"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ROOT_STATUS:Ljava/lang/String;

    const-string v0, "\ufee3"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_VERSION_CODE:Ljava/lang/String;

    const-string v0, "\ufee4"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->PROTOCOL_VERSION:Ljava/lang/String;

    const-string v0, "\ufee5"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->SCREEN_HEIGHT:Ljava/lang/String;

    const-string v0, "\ufee6"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ADV_ID:Ljava/lang/String;

    const-string v0, "\ufee7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->SCREEN_WIDTH:Ljava/lang/String;

    const-string v0, "\ufee8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ANALYTICS_SDK_BUILD_TYPE:Ljava/lang/String;

    const-string v0, "\ufee9"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_SET_ID:Ljava/lang/String;

    const-string v0, "\ufeea"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->UUID:Ljava/lang/String;

    const-string v0, "\ufeeb"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->HUAWEI_OAID:Ljava/lang/String;

    const-string v0, "\ufeec"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_ID:Ljava/lang/String;

    const-string v0, "\ufeed"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->DEVICE_TYPE:Ljava/lang/String;

    const-string v0, "\ufeee"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->ENCRYPTED_REQUEST:Ljava/lang/String;

    const-string v0, "\ufeef"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->YANDEX_ADV_ID:Ljava/lang/String;

    const-string v0, "\ufef0"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->LIMIT_AD_TRACKING:Ljava/lang/String;

    const-string v0, "\ufef1"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->YANDEX_ADV_ID_LIMIT_TRACKING:Ljava/lang/String;

    const-string v0, "\ufef2"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->MODEL:Ljava/lang/String;

    const-string v0, "\ufef3"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->MANUFACTURER:Ljava/lang/String;

    const-string v0, "\ufef4"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->LOCALE:Ljava/lang/String;

    const-string v0, "\ufef5"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->SCALE_FACTOR:Ljava/lang/String;

    const-string v0, "\ufef6"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->SCREEN_DPI:Ljava/lang/String;

    const-string v0, "\ufef7"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->OS_VERSION:Ljava/lang/String;

    const-string v0, "\ufef8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->DEVICE_ID:Ljava/lang/String;

    const-string v0, "\ufef9"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/networktasks/internal/CommonUrlParts;->APP_PLATFORM:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
