.class public interface abstract Ly0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ly0/d0;

    invoke-direct {v0}, Ly0/d0;-><init>()V

    sput-object v0, Ly0/d;->a:Ly0/d;

    return-void
.end method


# virtual methods
.method public abstract a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;
.end method

.method public abstract b()V
.end method

.method public abstract currentTimeMillis()J
.end method

.method public abstract elapsedRealtime()J
.end method

.method public abstract nanoTime()J
.end method

.method public abstract uptimeMillis()J
.end method
