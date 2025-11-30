package com.moneyfarm.sections.recommendationReview.composables.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RiskLevelSelector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RiskLevelSelectorKt {
    public static final ComposableSingletons$RiskLevelSelectorKt INSTANCE = new ComposableSingletons$RiskLevelSelectorKt();

    /* renamed from: lambda$-1734851112, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f797lambda$1734851112 = ComposableLambdaKt.composableLambdaInstance(-1734851112, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$RiskLevelSelectorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1734851112$lambda$0;
            lambda__1734851112$lambda$0 = ComposableSingletons$RiskLevelSelectorKt.lambda__1734851112$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1734851112$lambda$0;
        }
    });

    /* renamed from: getLambda$-1734851112$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20768getLambda$1734851112$app_playStoreRelease() {
        return f797lambda$1734851112;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1734851112$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@4645L16:RiskLevelSelector.kt#c2yee8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1734851112, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$RiskLevelSelectorKt.lambda$-1734851112.<anonymous> (RiskLevelSelector.kt:131)");
            }
            RiskLevelSelectorKt.DefaultContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
