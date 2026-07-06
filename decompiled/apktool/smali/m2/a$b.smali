.class final Lm2/a$b;
.super Lm2/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation


# instance fields
.field public final b:Ly0/b0;


# direct methods
.method public constructor <init>(ILy0/b0;)V
    .locals 0

    invoke-direct {p0, p1}, Lm2/a;-><init>(I)V

    iput-object p2, p0, Lm2/a$b;->b:Ly0/b0;

    return-void
.end method
