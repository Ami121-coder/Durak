.class Lp2/j$a;
.super Lp2/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp2/j;->z()Lp2/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic h:Lp2/j;


# direct methods
.method constructor <init>(Lp2/j;)V
    .locals 0

    iput-object p1, p0, Lp2/j$a;->h:Lp2/j;

    invoke-direct {p0}, Lp2/p;-><init>()V

    return-void
.end method


# virtual methods
.method public o()V
    .locals 1

    iget-object v0, p0, Lp2/j$a;->h:Lp2/j;

    invoke-static {v0, p0}, Lp2/j;->x(Lp2/j;Ld1/h;)V

    return-void
.end method
