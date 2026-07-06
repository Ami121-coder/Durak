.class public final Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final INSTANCE:Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;

.field public static final LAYER_KEY:Ljava/lang/String;

.field public static final NATIVE_LAYER:Ljava/lang/String;

.field public static final NATIVE_SUPPORTED_SOURCES_KEY:Ljava/lang/String;

.field public static final ORIGINAL_AD_TYPE_KEY:Ljava/lang/String;

.field public static final ORIGINAL_SOURCE_KEY:Ljava/lang/String;

.field public static final PLUGIN_SUPPORTED_SOURCES_KEY:Ljava/lang/String;

.field public static final SOURCE_KEY:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\ufe85"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->NATIVE_LAYER:Ljava/lang/String;

    const-string v0, "\ufe86"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->SOURCE_KEY:Ljava/lang/String;

    const-string v0, "\ufe87"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->LAYER_KEY:Ljava/lang/String;

    const-string v0, "\ufe88"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->ORIGINAL_AD_TYPE_KEY:Ljava/lang/String;

    const-string v0, "\ufe89"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->NATIVE_SUPPORTED_SOURCES_KEY:Ljava/lang/String;

    const-string v0, "\ufe8a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->ORIGINAL_SOURCE_KEY:Ljava/lang/String;

    const-string v0, "\ufe8b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->PLUGIN_SUPPORTED_SOURCES_KEY:Ljava/lang/String;

    new-instance v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;

    invoke-direct {v0}, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;->INSTANCE:Lio/appmetrica/analytics/modulesapi/internal/client/adrevenue/AdRevenueConstants;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
