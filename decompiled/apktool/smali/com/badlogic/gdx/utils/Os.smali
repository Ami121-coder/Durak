.class public final enum Lcom/badlogic/gdx/utils/Os;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/badlogic/gdx/utils/Os;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/badlogic/gdx/utils/Os;

.field public static final enum Android:Lcom/badlogic/gdx/utils/Os;

.field public static final enum IOS:Lcom/badlogic/gdx/utils/Os;

.field public static final enum Linux:Lcom/badlogic/gdx/utils/Os;

.field public static final enum MacOsX:Lcom/badlogic/gdx/utils/Os;

.field public static final enum Windows:Lcom/badlogic/gdx/utils/Os;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lcom/badlogic/gdx/utils/Os;

    const-string v1, "\u0e0f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/utils/Os;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/utils/Os;->Windows:Lcom/badlogic/gdx/utils/Os;

    new-instance v1, Lcom/badlogic/gdx/utils/Os;

    const-string v3, "\u0e10"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lcom/badlogic/gdx/utils/Os;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/badlogic/gdx/utils/Os;->Linux:Lcom/badlogic/gdx/utils/Os;

    new-instance v3, Lcom/badlogic/gdx/utils/Os;

    const-string v5, "\u0e11"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lcom/badlogic/gdx/utils/Os;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/badlogic/gdx/utils/Os;->MacOsX:Lcom/badlogic/gdx/utils/Os;

    new-instance v5, Lcom/badlogic/gdx/utils/Os;

    const-string v7, "\u0e12"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lcom/badlogic/gdx/utils/Os;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lcom/badlogic/gdx/utils/Os;->Android:Lcom/badlogic/gdx/utils/Os;

    new-instance v7, Lcom/badlogic/gdx/utils/Os;

    const-string v9, "\u0e13"

    invoke-static {v9}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lcom/badlogic/gdx/utils/Os;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lcom/badlogic/gdx/utils/Os;->IOS:Lcom/badlogic/gdx/utils/Os;

    const/4 v9, 0x5

    new-array v9, v9, [Lcom/badlogic/gdx/utils/Os;

    aput-object v0, v9, v2

    aput-object v1, v9, v4

    aput-object v3, v9, v6

    aput-object v5, v9, v8

    aput-object v7, v9, v10

    sput-object v9, Lcom/badlogic/gdx/utils/Os;->$VALUES:[Lcom/badlogic/gdx/utils/Os;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/badlogic/gdx/utils/Os;
    .locals 1

    const-class v0, Lcom/badlogic/gdx/utils/Os;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/badlogic/gdx/utils/Os;

    return-object p0
.end method

.method public static values()[Lcom/badlogic/gdx/utils/Os;
    .locals 1

    sget-object v0, Lcom/badlogic/gdx/utils/Os;->$VALUES:[Lcom/badlogic/gdx/utils/Os;

    invoke-virtual {v0}, [Lcom/badlogic/gdx/utils/Os;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/badlogic/gdx/utils/Os;

    return-object v0
.end method


# virtual methods
.method public getJniPlatform()Ljava/lang/String;
    .locals 1

    .prologue
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Windows:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_0

    const-string v0, "\u0e14"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Linux:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_1

    const-string v0, "\u0e15"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->MacOsX:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_2

    const-string v0, "\u0e16"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    const-string v0, ""

    return-object v0
.end method

.method public getLibExtension()Ljava/lang/String;
    .locals 2

    .prologue
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Windows:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_0

    const-string v0, "\u0e17"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Linux:Lcom/badlogic/gdx/utils/Os;

    const-string v1, "\u0e18"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-ne p0, v0, :cond_1

    return-object v1

    :cond_1
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->MacOsX:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_2

    const-string v0, "\u0e19"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Android:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_3

    return-object v1

    :cond_3
    const-string v0, ""

    return-object v0
.end method

.method public getLibPrefix()Ljava/lang/String;
    .locals 1

    .prologue
    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Linux:Lcom/badlogic/gdx/utils/Os;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/badlogic/gdx/utils/Os;->Android:Lcom/badlogic/gdx/utils/Os;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/badlogic/gdx/utils/Os;->MacOsX:Lcom/badlogic/gdx/utils/Os;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, ""

    return-object v0

    :cond_1
    :goto_0
    const-string v0, "\u0e1a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
