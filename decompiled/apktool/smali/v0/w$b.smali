.class public final Lv0/w$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/w$b$a;
    }
.end annotation


# static fields
.field public static final b:Lv0/w$b;

.field private static final c:Ljava/lang/String;


# instance fields
.field private final a:Lv0/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/w$b$a;

    invoke-direct {v0}, Lv0/w$b$a;-><init>()V

    invoke-virtual {v0}, Lv0/w$b$a;->e()Lv0/w$b;

    move-result-object v0

    sput-object v0, Lv0/w$b;->b:Lv0/w$b;

    const/4 v0, 0x0

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/w$b;->c:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lv0/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/w$b;->a:Lv0/o;

    return-void
.end method

.method synthetic constructor <init>(Lv0/o;Lv0/w$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/w$b;-><init>(Lv0/o;)V

    return-void
.end method

.method static synthetic a(Lv0/w$b;)Lv0/o;
    .locals 0

    iget-object p0, p0, Lv0/w$b;->a:Lv0/o;

    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lv0/w$b;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lv0/w$b;

    iget-object v0, p0, Lv0/w$b;->a:Lv0/o;

    iget-object p1, p1, Lv0/w$b;->a:Lv0/o;

    invoke-virtual {v0, p1}, Lv0/o;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lv0/w$b;->a:Lv0/o;

    invoke-virtual {v0}, Lv0/o;->hashCode()I

    move-result v0

    return v0
.end method
