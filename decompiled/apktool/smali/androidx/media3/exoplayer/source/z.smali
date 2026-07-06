.class public final synthetic Landroidx/media3/exoplayer/source/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/source/a0;

.field public final synthetic c:Lv1/m0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/a0;Lv1/m0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/z;->b:Landroidx/media3/exoplayer/source/a0;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/z;->c:Lv1/m0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->b:Landroidx/media3/exoplayer/source/a0;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/z;->c:Lv1/m0;

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/a0;->m(Landroidx/media3/exoplayer/source/a0;Lv1/m0;)V

    return-void
.end method
