.class public final synthetic Landroidx/media3/exoplayer/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/base/Supplier;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/u2;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/u2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/y;->b:Landroidx/media3/exoplayer/u2;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y;->b:Landroidx/media3/exoplayer/u2;

    invoke-static {v0}, Landroidx/media3/exoplayer/v$b;->a(Landroidx/media3/exoplayer/u2;)Landroidx/media3/exoplayer/u2;

    move-result-object v0

    return-object v0
.end method
