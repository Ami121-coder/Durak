.class public final synthetic Ln1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/v$a;


# instance fields
.field public final synthetic a:Lv1/x;


# direct methods
.method public synthetic constructor <init>(Lv1/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln1/s;->a:Lv1/x;

    return-void
.end method


# virtual methods
.method public final a(Le1/s3;)Landroidx/media3/exoplayer/source/v;
    .locals 1

    iget-object v0, p0, Ln1/s;->a:Lv1/x;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/b0$b;->f(Lv1/x;Le1/s3;)Landroidx/media3/exoplayer/source/v;

    move-result-object p1

    return-object p1
.end method
