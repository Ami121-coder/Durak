.class Ld1/i$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/i;-><init>([Landroidx/media3/decoder/DecoderInputBuffer;[Ld1/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Ld1/i;


# direct methods
.method constructor <init>(Ld1/i;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ld1/i$a;->b:Ld1/i;

    invoke-direct {p0, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    iget-object v0, p0, Ld1/i$a;->b:Ld1/i;

    invoke-static {v0}, Ld1/i;->g(Ld1/i;)V

    return-void
.end method
