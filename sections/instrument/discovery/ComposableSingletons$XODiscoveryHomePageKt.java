package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryHomePage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XODiscoveryHomePageKt {
    public static final ComposableSingletons$XODiscoveryHomePageKt INSTANCE = new ComposableSingletons$XODiscoveryHomePageKt();
    private static Function2<Composer, Integer, Unit> lambda$558737047 = ComposableLambdaKt.composableLambdaInstance(558737047, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XODiscoveryHomePageKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_558737047$lambda$0;
            lambda_558737047$lambda$0 = ComposableSingletons$XODiscoveryHomePageKt.lambda_558737047$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_558737047$lambda$0;
        }
    });

    /* renamed from: lambda$-1080366882, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f623lambda$1080366882 = ComposableLambdaKt.composableLambdaInstance(-1080366882, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XODiscoveryHomePageKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1080366882$lambda$1;
            lambda__1080366882$lambda$1 = ComposableSingletons$XODiscoveryHomePageKt.lambda__1080366882$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1080366882$lambda$1;
        }
    });

    /* renamed from: getLambda$-1080366882$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m19178getLambda$1080366882$app_playStoreRelease() {
        return f623lambda$1080366882;
    }

    public final Function2<Composer, Integer, Unit> getLambda$558737047$app_playStoreRelease() {
        return lambda$558737047;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_558737047$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@3104L15:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558737047, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XODiscoveryHomePageKt.lambda$558737047.<anonymous> (XODiscoveryHomePage.kt:68)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1080366882$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C316@12522L28:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080366882, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XODiscoveryHomePageKt.lambda$-1080366882.<anonymous> (XODiscoveryHomePage.kt:316)");
            }
            XOPageCommonUI.INSTANCE.CollectionGroupCardShimmer(null, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
