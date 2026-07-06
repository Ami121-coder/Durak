.class public final Lio/appmetrica/analytics/PredefinedDeviceTypes;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ALL_VALUES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final CAR:Ljava/lang/String;

.field public static final PHONE:Ljava/lang/String;

.field public static final TABLET:Ljava/lang/String;

.field public static final TV:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-string v0, "\uf491"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/PredefinedDeviceTypes;->TV:Ljava/lang/String;

    const-string v0, "\uf492"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/PredefinedDeviceTypes;->CAR:Ljava/lang/String;

    const-string v0, "\uf493"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/PredefinedDeviceTypes;->PHONE:Ljava/lang/String;

    const-string v0, "\uf494"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/PredefinedDeviceTypes;->TABLET:Ljava/lang/String;

    const-string v0, "\uf494"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\uf491"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\uf492"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\uf493"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/PredefinedDeviceTypes;->ALL_VALUES:Ljava/util/List;

    return-void
.end method
