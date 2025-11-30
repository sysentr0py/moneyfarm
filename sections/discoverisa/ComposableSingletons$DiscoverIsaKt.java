package com.moneyfarm.sections.discoverisa;

import androidx.compose.material.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DiscoverIsa.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DiscoverIsaKt {
    public static final ComposableSingletons$DiscoverIsaKt INSTANCE = new ComposableSingletons$DiscoverIsaKt();
    private static Function2<Composer, Integer, Unit> lambda$455472737 = ComposableLambdaKt.composableLambdaInstance(455472737, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_455472737$lambda$0;
            lambda_455472737$lambda$0 = ComposableSingletons$DiscoverIsaKt.lambda_455472737$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_455472737$lambda$0;
        }
    });

    /* renamed from: lambda$-1671990886, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f511lambda$1671990886 = ComposableLambdaKt.composableLambdaInstance(-1671990886, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1671990886$lambda$1;
            lambda__1671990886$lambda$1 = ComposableSingletons$DiscoverIsaKt.lambda__1671990886$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1671990886$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1178600690 = ComposableLambdaKt.composableLambdaInstance(1178600690, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1178600690$lambda$2;
            lambda_1178600690$lambda$2 = ComposableSingletons$DiscoverIsaKt.lambda_1178600690$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1178600690$lambda$2;
        }
    });

    /* renamed from: getLambda$-1671990886$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18711getLambda$1671990886$app_playStoreRelease() {
        return f511lambda$1671990886;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1178600690$app_playStoreRelease() {
        return lambda$1178600690;
    }

    public final Function2<Composer, Integer, Unit> getLambda$455472737$app_playStoreRelease() {
        return lambda$455472737;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_455472737$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2260L74,52@2216L199:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455472737, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt.lambda$455472737.<anonymous> (DiscoverIsa.kt:52)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1671990886$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C170@6232L29:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1671990886, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt.lambda$-1671990886.<anonymous> (DiscoverIsa.kt:170)");
            }
            DiscoverIsaKt.DiscoverIsaWithAlertContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1178600690$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C187@6569L32:DiscoverIsa.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178600690, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaKt.lambda$1178600690.<anonymous> (DiscoverIsa.kt:187)");
            }
            DiscoverIsaKt.DiscoverIsaWithoutAlertContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
