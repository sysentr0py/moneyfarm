package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringPlanRootScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringPlanRootScreenKt {
    public static final ComposableSingletons$RecurringPlanRootScreenKt INSTANCE = new ComposableSingletons$RecurringPlanRootScreenKt();

    /* renamed from: lambda$-1344555368, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f491lambda$1344555368 = ComposableLambdaKt.composableLambdaInstance(-1344555368, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1344555368$lambda$0;
            lambda__1344555368$lambda$0 = ComposableSingletons$RecurringPlanRootScreenKt.lambda__1344555368$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1344555368$lambda$0;
        }
    });

    /* renamed from: lambda$-763866092, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f493lambda$763866092 = ComposableLambdaKt.composableLambdaInstance(-763866092, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__763866092$lambda$1;
            lambda__763866092$lambda$1 = ComposableSingletons$RecurringPlanRootScreenKt.lambda__763866092$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__763866092$lambda$1;
        }
    });

    /* renamed from: lambda$-1672702559, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f492lambda$1672702559 = ComposableLambdaKt.composableLambdaInstance(-1672702559, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1672702559$lambda$2;
            lambda__1672702559$lambda$2 = ComposableSingletons$RecurringPlanRootScreenKt.lambda__1672702559$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1672702559$lambda$2;
        }
    });

    /* renamed from: getLambda$-1344555368$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18301getLambda$1344555368$app_playStoreRelease() {
        return f491lambda$1344555368;
    }

    /* renamed from: getLambda$-1672702559$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18302getLambda$1672702559$app_playStoreRelease() {
        return f492lambda$1672702559;
    }

    /* renamed from: getLambda$-763866092$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18303getLambda$763866092$app_playStoreRelease() {
        return f493lambda$763866092;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1672702559$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@3158L278:RecurringPlanRootScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1672702559, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt.lambda$-1672702559.<anonymous> (RecurringPlanRootScreen.kt:85)");
            }
            MfToolbarKt.MfToolbar(f491lambda$1344555368, null, null, false, f493lambda$763866092, null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1344555368$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3242L7,87@3223L71:RecurringPlanRootScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1344555368, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt.lambda$-1344555368.<anonymous> (RecurringPlanRootScreen.kt:87)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16904getRecurringPlanTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__763866092$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3381L15:RecurringPlanRootScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-763866092, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanRootScreenKt.lambda$-763866092.<anonymous> (RecurringPlanRootScreen.kt:90)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
