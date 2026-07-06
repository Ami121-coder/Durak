.class public final synthetic Landroidx/media3/exoplayer/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/base/Supplier;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/m1;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/m1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/j1;->b:Landroidx/media3/exoplayer/m1;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/j1;->b:Landroidx/media3/exoplayer/m1;

    invoke-static {v0}, Landroidx/media3/exoplayer/m1;->i(Landroidx/media3/exoplayer/m1;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
