.class public final enum Lcom/badlogic/gdx/utils/Architecture;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/badlogic/gdx/utils/Architecture$Bitness;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/badlogic/gdx/utils/Architecture;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/badlogic/gdx/utils/Architecture;

.field public static final enum ARM:Lcom/badlogic/gdx/utils/Architecture;

.field public static final enum LOONGARCH:Lcom/badlogic/gdx/utils/Architecture;

.field public static final enum RISCV:Lcom/badlogic/gdx/utils/Architecture;

.field public static final enum x86:Lcom/badlogic/gdx/utils/Architecture;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lcom/badlogic/gdx/utils/Architecture;

    const-string v1, "\u0ca2"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/utils/Architecture;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/utils/Architecture;->x86:Lcom/badlogic/gdx/utils/Architecture;

    new-instance v1, Lcom/badlogic/gdx/utils/Architecture;

    const-string v3, "\u0ca3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lcom/badlogic/gdx/utils/Architecture;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/badlogic/gdx/utils/Architecture;->ARM:Lcom/badlogic/gdx/utils/Architecture;

    new-instance v3, Lcom/badlogic/gdx/utils/Architecture;

    const-string v5, "\u0ca4"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lcom/badlogic/gdx/utils/Architecture;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/badlogic/gdx/utils/Architecture;->RISCV:Lcom/badlogic/gdx/utils/Architecture;

    new-instance v5, Lcom/badlogic/gdx/utils/Architecture;

    const-string v7, "\u0ca5"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lcom/badlogic/gdx/utils/Architecture;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lcom/badlogic/gdx/utils/Architecture;->LOONGARCH:Lcom/badlogic/gdx/utils/Architecture;

    const/4 v7, 0x4

    new-array v7, v7, [Lcom/badlogic/gdx/utils/Architecture;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lcom/badlogic/gdx/utils/Architecture;->$VALUES:[Lcom/badlogic/gdx/utils/Architecture;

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

.method public static valueOf(Ljava/lang/String;)Lcom/badlogic/gdx/utils/Architecture;
    .locals 1

    const-class v0, Lcom/badlogic/gdx/utils/Architecture;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/badlogic/gdx/utils/Architecture;

    return-object p0
.end method

.method public static values()[Lcom/badlogic/gdx/utils/Architecture;
    .locals 1

    sget-object v0, Lcom/badlogic/gdx/utils/Architecture;->$VALUES:[Lcom/badlogic/gdx/utils/Architecture;

    invoke-virtual {v0}, [Lcom/badlogic/gdx/utils/Architecture;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/badlogic/gdx/utils/Architecture;

    return-object v0
.end method


# virtual methods
.method public toSuffix()Ljava/lang/String;
    .locals 1

    .prologue
    sget-object v0, Lcom/badlogic/gdx/utils/Architecture;->x86:Lcom/badlogic/gdx/utils/Architecture;

    if-ne p0, v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
