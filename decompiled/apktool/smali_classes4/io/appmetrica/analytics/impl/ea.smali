.class public final enum Lio/appmetrica/analytics/impl/ea;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/ea;

.field public static final enum c:Lio/appmetrica/analytics/impl/ea;

.field public static final enum d:Lio/appmetrica/analytics/impl/ea;

.field public static final synthetic e:[Lio/appmetrica/analytics/impl/ea;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lio/appmetrica/analytics/impl/ea;

    const-string v1, "\ufb68"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/appmetrica/analytics/impl/ea;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/appmetrica/analytics/impl/ea;->b:Lio/appmetrica/analytics/impl/ea;

    new-instance v1, Lio/appmetrica/analytics/impl/ea;

    const-string v3, "\ufb69"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lio/appmetrica/analytics/impl/ea;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lio/appmetrica/analytics/impl/ea;->c:Lio/appmetrica/analytics/impl/ea;

    new-instance v3, Lio/appmetrica/analytics/impl/ea;

    const-string v5, "\ufb6a"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lio/appmetrica/analytics/impl/ea;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lio/appmetrica/analytics/impl/ea;->d:Lio/appmetrica/analytics/impl/ea;

    const/4 v5, 0x3

    new-array v5, v5, [Lio/appmetrica/analytics/impl/ea;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lio/appmetrica/analytics/impl/ea;->e:[Lio/appmetrica/analytics/impl/ea;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lio/appmetrica/analytics/impl/ea;->a:I

    return-void
.end method

.method public static a(Ljava/lang/Integer;)Lio/appmetrica/analytics/impl/ea;
    .locals 6

    .prologue
    if-eqz p0, :cond_1

    invoke-static {}, Lio/appmetrica/analytics/impl/ea;->values()[Lio/appmetrica/analytics/impl/ea;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    iget v4, v3, Lio/appmetrica/analytics/impl/ea;->a:I

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v4, v5, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    sget-object p0, Lio/appmetrica/analytics/impl/ea;->b:Lio/appmetrica/analytics/impl/ea;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/ea;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/ea;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/ea;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/ea;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/ea;->e:[Lio/appmetrica/analytics/impl/ea;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/ea;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/ea;

    return-object v0
.end method
