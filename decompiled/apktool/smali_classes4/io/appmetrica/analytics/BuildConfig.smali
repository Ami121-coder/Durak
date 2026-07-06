.class public final Lio/appmetrica/analytics/BuildConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final API_LEVEL:I = 0x74

.field public static final BUILD_DATE:Ljava/lang/String;

.field public static final BUILD_NUMBER:Ljava/lang/String;

.field public static final BUILD_TYPE:Ljava/lang/String;

.field public static final CLIENT_COMPONENTS_INITIALIZER_CLASS_NAME:Ljava/lang/String;

.field public static final DEBUG:Z

.field public static final DEFAULT_HOSTS:[Ljava/lang/String;

.field public static final DEFAULT_LOCATION_COLLECTING:Z

.field public static final FLAVOR:Ljava/lang/String;

.field public static final LIBRARY_PACKAGE_NAME:Ljava/lang/String;

.field public static final METRICA_DEBUG:Z

.field public static final SDK_BUILD_FLAVOR:Ljava/lang/String;

.field public static final SDK_BUILD_TYPE:Ljava/lang/String;

.field public static final SDK_DEPENDENCY:Ljava/lang/String;

.field public static final SERVICE_COMPONENTS_INITIALIZER_CLASS_NAME:Ljava/lang/String;

.field public static final VERSION_NAME:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, ""

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->CLIENT_COMPONENTS_INITIALIZER_CLASS_NAME:Ljava/lang/String;

    const-string v0, "\uf46e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->VERSION_NAME:Ljava/lang/String;

    const-string v0, "\uf46f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->BUILD_NUMBER:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->SDK_BUILD_TYPE:Ljava/lang/String;

    const-string v0, "\uf470"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->BUILD_DATE:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->SERVICE_COMPONENTS_INITIALIZER_CLASS_NAME:Ljava/lang/String;

    const-string v0, "\uf471"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->BUILD_TYPE:Ljava/lang/String;

    const-string v0, "\uf472"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->SDK_DEPENDENCY:Ljava/lang/String;

    const-string v0, "\uf473"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->LIBRARY_PACKAGE_NAME:Ljava/lang/String;

    const-string v0, "\uf474"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->FLAVOR:Ljava/lang/String;

    const-string v0, "\uf475"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->SDK_BUILD_FLAVOR:Ljava/lang/String;

    const-string v0, "\uf476"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/BuildConfig;->DEFAULT_HOSTS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
