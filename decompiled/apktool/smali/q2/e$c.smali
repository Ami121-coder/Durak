.class final Lq2/e$c;
.super Lp2/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private h:Ld1/h$a;


# direct methods
.method public constructor <init>(Ld1/h$a;)V
    .locals 0

    invoke-direct {p0}, Lp2/p;-><init>()V

    iput-object p1, p0, Lq2/e$c;->h:Ld1/h$a;

    return-void
.end method


# virtual methods
.method public final o()V
    .locals 1

    iget-object v0, p0, Lq2/e$c;->h:Ld1/h$a;

    invoke-interface {v0, p0}, Ld1/h$a;->a(Ld1/h;)V

    return-void
.end method
