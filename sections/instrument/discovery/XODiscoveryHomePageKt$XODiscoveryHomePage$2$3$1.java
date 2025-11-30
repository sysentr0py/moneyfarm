package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class XODiscoveryHomePageKt$XODiscoveryHomePage$2$3$1 extends AdaptedFunctionReference implements Function1<XODiscoveryRoute, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public XODiscoveryHomePageKt$XODiscoveryHomePage$2$3$1(Object obj) {
        super(1, obj, NavController.class, "navigate", "navigate(Ljava/lang/Object;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(XODiscoveryRoute xODiscoveryRoute) {
        invoke2(xODiscoveryRoute);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(XODiscoveryRoute p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NavController.navigate$default((NavController) this.receiver, p0, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
    }
}
