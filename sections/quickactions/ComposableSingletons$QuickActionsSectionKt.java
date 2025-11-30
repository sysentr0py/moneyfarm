package com.moneyfarm.sections.quickactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: QuickActionsSection.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$QuickActionsSectionKt {
    public static final ComposableSingletons$QuickActionsSectionKt INSTANCE = new ComposableSingletons$QuickActionsSectionKt();
    private static Function2<Composer, Integer, Unit> lambda$1169443684 = ComposableLambdaKt.composableLambdaInstance(1169443684, false, new Function2() { // from class: com.moneyfarm.sections.quickactions.ComposableSingletons$QuickActionsSectionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1169443684$lambda$0;
            lambda_1169443684$lambda$0 = ComposableSingletons$QuickActionsSectionKt.lambda_1169443684$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1169443684$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1169443684$app_playStoreRelease() {
        return lambda$1169443684;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1169443684$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4054L66:QuickActionsSection.kt#fgoeut");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1169443684, i, -1, "com.moneyfarm.sections.quickactions.ComposableSingletons$QuickActionsSectionKt.lambda$1169443684.<anonymous> (QuickActionsSection.kt:96)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("more-horizontal"), null, null, 0L, false, 0, composer, HugeIcons.$stable | 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
