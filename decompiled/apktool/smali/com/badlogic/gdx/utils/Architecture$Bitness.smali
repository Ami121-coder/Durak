.class public final enum Lcom/badlogic/gdx/utils/Architecture$Bitness;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/badlogic/gdx/utils/Architecture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Bitness"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/badlogic/gdx/utils/Architecture$Bitness;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/badlogic/gdx/utils/Architecture$Bitness;

.field public static final enum _128:Lcom/badlogic/gdx/utils/Architecture$Bitness;

.field public static final enum _32:Lcom/badlogic/gdx/utils/Architecture$Bitness;

.field public static final enum _64:Lcom/badlogic/gdx/utils/Architecture$Bitness;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lcom/badlogic/gdx/utils/Architecture$Bitness;

    const-string v1, "\u0c9f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/utils/Architecture$Bitness;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/utils/Architecture$Bitness;->_32:Lcom/badlogic/gdx/utils/Architecture$Bitness;

    new-instance v1, Lcom/badlogic/gdx/utils/Architecture$Bitness;

    const-string v3, "\u0ca0"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lcom/badlogic/gdx/utils/Architecture$Bitness;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/badlogic/gdx/utils/Architecture$Bitness;->_64:Lcom/badlogic/gdx/utils/Architecture$Bitness;

    new-instance v3, Lcom/badlogic/gdx/utils/Architecture$Bitness;

    const-string v5, "\u0ca1"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lcom/badlogic/gdx/utils/Architecture$Bitness;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/badlogic/gdx/utils/Architecture$Bitness;->_128:Lcom/badlogic/gdx/utils/Architecture$Bitness;

    const/4 v5, 0x3

    new-array v5, v5, [Lcom/badlogic/gdx/utils/Architecture$Bitness;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lcom/badlogic/gdx/utils/Architecture$Bitness;->$VALUES:[Lcom/badlogic/gdx/utils/Architecture$Bitness;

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

.method public static valueOf(Ljava/lang/String;)Lcom/badlogic/gdx/utils/Architecture$Bitness;
    .locals 1

    const-class v0, Lcom/badlogic/gdx/utils/Architecture$Bitness;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/badlogic/gdx/utils/Architecture$Bitness;

    return-object p0
.end method

.method public static values()[Lcom/badlogic/gdx/utils/Architecture$Bitness;
    .locals 1

    sget-object v0, Lcom/badlogic/gdx/utils/Architecture$Bitness;->$VALUES:[Lcom/badlogic/gdx/utils/Architecture$Bitness;

    invoke-virtual {v0}, [Lcom/badlogic/gdx/utils/Architecture$Bitness;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/badlogic/gdx/utils/Architecture$Bitness;

    return-object v0
.end method


# virtual methods
.method public toSuffix()Ljava/lang/String;
    .locals 2

    .prologue
    sget-object v0, Lcom/badlogic/gdx/utils/Architecture$Bitness;->_32:Lcom/badlogic/gdx/utils/Architecture$Bitness;

    if-ne p0, v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
