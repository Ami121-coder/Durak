.class public final synthetic Landroidx/media3/exoplayer/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly0/m$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lv0/w$e;

.field public final synthetic c:Lv0/w$e;


# direct methods
.method public synthetic constructor <init>(ILv0/w$e;Lv0/w$e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/exoplayer/t0;->a:I

    iput-object p2, p0, Landroidx/media3/exoplayer/t0;->b:Lv0/w$e;

    iput-object p3, p0, Landroidx/media3/exoplayer/t0;->c:Lv0/w$e;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, Landroidx/media3/exoplayer/t0;->a:I

    iget-object v1, p0, Landroidx/media3/exoplayer/t0;->b:Lv0/w$e;

    iget-object v2, p0, Landroidx/media3/exoplayer/t0;->c:Lv0/w$e;

    check-cast p1, Lv0/w$d;

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/y0;->G(ILv0/w$e;Lv0/w$e;Lv0/w$d;)V

    return-void
.end method
