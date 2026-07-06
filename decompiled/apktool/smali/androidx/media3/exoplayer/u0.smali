.class public final synthetic Landroidx/media3/exoplayer/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly0/m$a;


# instance fields
.field public final synthetic a:Lv0/r;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lv0/r;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/u0;->a:Lv0/r;

    iput p2, p0, Landroidx/media3/exoplayer/u0;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/u0;->a:Lv0/r;

    iget v1, p0, Landroidx/media3/exoplayer/u0;->b:I

    check-cast p1, Lv0/w$d;

    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/y0;->O(Lv0/r;ILv0/w$d;)V

    return-void
.end method
