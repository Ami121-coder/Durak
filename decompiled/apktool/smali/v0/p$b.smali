.class public final Lv0/p$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Lv0/h;

.field private b:I

.field private c:I

.field private d:F

.field private e:J


# direct methods
.method public constructor <init>(Lv0/h;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/p$b;->a:Lv0/h;

    iput p2, p0, Lv0/p$b;->b:I

    iput p3, p0, Lv0/p$b;->c:I

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Lv0/p$b;->d:F

    return-void
.end method


# virtual methods
.method public a()Lv0/p;
    .locals 9

    new-instance v8, Lv0/p;

    iget-object v1, p0, Lv0/p$b;->a:Lv0/h;

    iget v2, p0, Lv0/p$b;->b:I

    iget v3, p0, Lv0/p$b;->c:I

    iget v4, p0, Lv0/p$b;->d:F

    iget-wide v5, p0, Lv0/p$b;->e:J

    const/4 v7, 0x0

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lv0/p;-><init>(Lv0/h;IIFJLv0/p$a;)V

    return-object v8
.end method

.method public b(F)Lv0/p$b;
    .locals 0

    iput p1, p0, Lv0/p$b;->d:F

    return-object p0
.end method
