.class public final Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/appmetrica/analytics/plugins/PluginErrorDetails;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Platform"
.end annotation


# static fields
.field public static final CORDOVA:Ljava/lang/String;

.field public static final FLUTTER:Ljava/lang/String;

.field public static final NATIVE:Ljava/lang/String;

.field public static final REACT_NATIVE:Ljava/lang/String;

.field public static final UNITY:Ljava/lang/String;

.field public static final XAMARIN:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\uff0a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->XAMARIN:Ljava/lang/String;

    const-string v0, "\uff0b"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->NATIVE:Ljava/lang/String;

    const-string v0, "\uff0c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->FLUTTER:Ljava/lang/String;

    const-string v0, "\uff0d"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->REACT_NATIVE:Ljava/lang/String;

    const-string v0, "\uff0e"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->UNITY:Ljava/lang/String;

    const-string v0, "\uff0f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/plugins/PluginErrorDetails$Platform;->CORDOVA:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
