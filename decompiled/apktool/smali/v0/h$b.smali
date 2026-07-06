.class public final Lv0/h$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:[B

.field private e:I

.field private f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lv0/h$b;->a:I

    iput v0, p0, Lv0/h$b;->b:I

    iput v0, p0, Lv0/h$b;->c:I

    iput v0, p0, Lv0/h$b;->e:I

    iput v0, p0, Lv0/h$b;->f:I

    return-void
.end method

.method private constructor <init>(Lv0/h;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Lv0/h;->a:I

    iput v0, p0, Lv0/h$b;->a:I

    iget v0, p1, Lv0/h;->b:I

    iput v0, p0, Lv0/h$b;->b:I

    iget v0, p1, Lv0/h;->c:I

    iput v0, p0, Lv0/h$b;->c:I

    iget-object v0, p1, Lv0/h;->d:[B

    iput-object v0, p0, Lv0/h$b;->d:[B

    iget v0, p1, Lv0/h;->e:I

    iput v0, p0, Lv0/h$b;->e:I

    iget p1, p1, Lv0/h;->f:I

    iput p1, p0, Lv0/h$b;->f:I

    return-void
.end method

.method synthetic constructor <init>(Lv0/h;Lv0/h$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/h$b;-><init>(Lv0/h;)V

    return-void
.end method


# virtual methods
.method public a()Lv0/h;
    .locals 9

    new-instance v8, Lv0/h;

    iget v1, p0, Lv0/h$b;->a:I

    iget v2, p0, Lv0/h$b;->b:I

    iget v3, p0, Lv0/h$b;->c:I

    iget-object v4, p0, Lv0/h$b;->d:[B

    iget v5, p0, Lv0/h$b;->e:I

    iget v6, p0, Lv0/h$b;->f:I

    const/4 v7, 0x0

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lv0/h;-><init>(III[BIILv0/h$a;)V

    return-object v8
.end method

.method public b(I)Lv0/h$b;
    .locals 0

    iput p1, p0, Lv0/h$b;->f:I

    return-object p0
.end method

.method public c(I)Lv0/h$b;
    .locals 0

    iput p1, p0, Lv0/h$b;->b:I

    return-object p0
.end method

.method public d(I)Lv0/h$b;
    .locals 0

    iput p1, p0, Lv0/h$b;->a:I

    return-object p0
.end method

.method public e(I)Lv0/h$b;
    .locals 0

    iput p1, p0, Lv0/h$b;->c:I

    return-object p0
.end method

.method public f([B)Lv0/h$b;
    .locals 0

    iput-object p1, p0, Lv0/h$b;->d:[B

    return-object p0
.end method

.method public g(I)Lv0/h$b;
    .locals 0

    iput p1, p0, Lv0/h$b;->e:I

    return-object p0
.end method
