.class public final Lv0/b$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lv0/b$e;->a:I

    iput v0, p0, Lv0/b$e;->b:I

    const/4 v1, 0x1

    iput v1, p0, Lv0/b$e;->c:I

    iput v1, p0, Lv0/b$e;->d:I

    iput v0, p0, Lv0/b$e;->e:I

    return-void
.end method


# virtual methods
.method public a()Lv0/b;
    .locals 8

    new-instance v7, Lv0/b;

    iget v1, p0, Lv0/b$e;->a:I

    iget v2, p0, Lv0/b$e;->b:I

    iget v3, p0, Lv0/b$e;->c:I

    iget v4, p0, Lv0/b$e;->d:I

    iget v5, p0, Lv0/b$e;->e:I

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lv0/b;-><init>(IIIIILv0/b$a;)V

    return-object v7
.end method
