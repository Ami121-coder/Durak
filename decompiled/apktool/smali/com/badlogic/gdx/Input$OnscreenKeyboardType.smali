.class public final enum Lcom/badlogic/gdx/Input$OnscreenKeyboardType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/badlogic/gdx/Input;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OnscreenKeyboardType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/badlogic/gdx/Input$OnscreenKeyboardType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum Email:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum NumberPad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum Password:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum PhonePad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field public static final enum URI:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;


# direct methods
.method private static synthetic $values()[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;
    .locals 3

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->NumberPad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->PhonePad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Email:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Password:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->URI:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03f8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03f9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->NumberPad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03fa"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->PhonePad:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03fb"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Email:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03fc"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Password:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    new-instance v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const-string v1, "\u03fd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->URI:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    invoke-static {}, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->$values()[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->$VALUES:[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/badlogic/gdx/Input$OnscreenKeyboardType;
    .locals 1

    const-class v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    return-object p0
.end method

.method public static values()[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;
    .locals 1

    sget-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->$VALUES:[Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    invoke-virtual {v0}, [Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    return-object v0
.end method
