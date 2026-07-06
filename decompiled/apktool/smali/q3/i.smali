.class public abstract Lq3/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq3/i$a;
    }
.end annotation


# static fields
.field private static final a:Landroid/net/Uri;

.field private static final b:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "*"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    sput-object v0, Lq3/i;->a:Landroid/net/Uri;

    const-string v0, ""

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    sput-object v0, Lq3/i;->b:Landroid/net/Uri;

    return-void
.end method

.method public static a(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Set;)Lq3/e;
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->V:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p2, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lr3/z;->a(Ljava/lang/String;[Ljava/lang/String;)Lr3/r;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static b(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Set;Lq3/i$a;)V
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->U:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p2, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-virtual {p0, p1, p2, p3}, Lr3/z;->b(Ljava/lang/String;[Ljava/lang/String;Lq3/i$a;)V

    return-void

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method private static c(Landroid/webkit/WebView;)V
    .locals 4

    .prologue
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_1

    invoke-static {p0}, Lr3/j;->b(Landroid/webkit/WebView;)Landroid/os/Looper;

    move-result-object p0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "A WebView method was called on thread \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\'. All WebView methods must be called on the same thread. (Expected Looper "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " called on "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, ", FYI main Looper is "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :try_start_0
    const-class v0, Landroid/webkit/WebView;

    const-string v1, "checkThread"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception p0

    goto :goto_1

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    :goto_1
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static d(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;
    .locals 1

    invoke-static {}, Lq3/i;->f()Lr3/a0;

    move-result-object v0

    invoke-interface {v0, p0}, Lr3/a0;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object p0

    return-object p0
.end method

.method public static e()Landroid/content/pm/PackageInfo;
    .locals 2

    .prologue
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-static {}, Lr3/e;->a()Landroid/content/pm/PackageInfo;

    move-result-object v0

    return-object v0

    :cond_0
    :try_start_0
    invoke-static {}, Lq3/i;->g()Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static f()Lr3/a0;
    .locals 1

    invoke-static {}, Lr3/y;->d()Lr3/a0;

    move-result-object v0

    return-object v0
.end method

.method private static g()Landroid/content/pm/PackageInfo;
    .locals 4

    const-string v0, "android.webkit.WebViewFactory"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "getLoadedPackageInfo"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v2, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/PackageInfo;

    return-object v0
.end method

.method private static h(Landroid/webkit/WebView;)Lr3/z;
    .locals 1

    new-instance v0, Lr3/z;

    invoke-static {p0}, Lq3/i;->d(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object p0

    invoke-direct {v0, p0}, Lr3/z;-><init>(Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;)V

    return-object v0
.end method

.method public static i()Ljava/lang/String;
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->X:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lq3/i;->f()Lr3/a0;

    move-result-object v0

    invoke-interface {v0}, Lr3/a0;->getStatics()Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;

    move-result-object v0

    invoke-interface {v0}, Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;->getVariationsHeader()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object v0

    throw v0
.end method

.method public static j(Landroid/webkit/WebView;)Landroid/webkit/WebViewClient;
    .locals 2

    .prologue
    sget-object v0, Lr3/x;->H:Lr3/a$e;

    invoke-virtual {v0}, Lr3/a$e;->b()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p0}, Lr3/e;->b(Landroid/webkit/WebView;)Landroid/webkit/WebViewClient;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lq3/i;->c(Landroid/webkit/WebView;)V

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    invoke-virtual {p0}, Lr3/z;->c()Landroid/webkit/WebViewClient;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static k()Z
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->R:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lq3/i;->f()Lr3/a0;

    move-result-object v0

    invoke-interface {v0}, Lr3/a0;->getStatics()Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;

    move-result-object v0

    invoke-interface {v0}, Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;->isMultiProcessEnabled()Z

    move-result v0

    return v0

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object v0

    throw v0
.end method

.method public static l(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->U:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    invoke-virtual {p0, p1}, Lr3/z;->d(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static m(Landroid/webkit/WebView;Z)V
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->f0:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    invoke-virtual {p0, p1}, Lr3/z;->e(Z)V

    return-void

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static n(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->c0:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lq3/i;->h(Landroid/webkit/WebView;)Lr3/z;

    move-result-object p0

    invoke-virtual {p0, p1}, Lr3/z;->f(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method
