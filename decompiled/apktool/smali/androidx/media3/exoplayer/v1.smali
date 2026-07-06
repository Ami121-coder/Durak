.class public final synthetic Landroidx/media3/exoplayer/v1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/w1;

.field public final synthetic c:Lcom/google/common/collect/ImmutableList$Builder;

.field public final synthetic d:Landroidx/media3/exoplayer/source/r$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/w1;Lcom/google/common/collect/ImmutableList$Builder;Landroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/v1;->b:Landroidx/media3/exoplayer/w1;

    iput-object p2, p0, Landroidx/media3/exoplayer/v1;->c:Lcom/google/common/collect/ImmutableList$Builder;

    iput-object p3, p0, Landroidx/media3/exoplayer/v1;->d:Landroidx/media3/exoplayer/source/r$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/v1;->b:Landroidx/media3/exoplayer/w1;

    iget-object v1, p0, Landroidx/media3/exoplayer/v1;->c:Lcom/google/common/collect/ImmutableList$Builder;

    iget-object v2, p0, Landroidx/media3/exoplayer/v1;->d:Landroidx/media3/exoplayer/source/r$b;

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/w1;->a(Landroidx/media3/exoplayer/w1;Lcom/google/common/collect/ImmutableList$Builder;Landroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method
