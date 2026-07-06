.class final Landroidx/media3/exoplayer/y0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/x1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "f"
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Landroidx/media3/exoplayer/source/r;

.field private c:Lv0/b0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Landroidx/media3/exoplayer/source/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$f;->a:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/exoplayer/y0$f;->b:Landroidx/media3/exoplayer/source/r;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/p;->V()Lv0/b0;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$f;->c:Lv0/b0;

    return-void
.end method


# virtual methods
.method public a()Lv0/b0;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$f;->c:Lv0/b0;

    return-object v0
.end method

.method public b(Lv0/b0;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$f;->c:Lv0/b0;

    return-void
.end method

.method public getUid()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$f;->a:Ljava/lang/Object;

    return-object v0
.end method
