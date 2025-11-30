package com.moneyfarm.sections.newproductintro.detail.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FeesTable.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FeesTableKt {
    public static final ComposableSingletons$FeesTableKt INSTANCE = new ComposableSingletons$FeesTableKt();
    private static Function2<Composer, Integer, Unit> lambda$723231129 = ComposableLambdaKt.composableLambdaInstance(723231129, false, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$FeesTableKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_723231129$lambda$0;
            lambda_723231129$lambda$0 = ComposableSingletons$FeesTableKt.lambda_723231129$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_723231129$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$723231129$app_playStoreRelease() {
        return lambda$723231129;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_723231129$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C124@3996L18:FeesTable.kt#19nk0l");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(723231129, i, -1, "com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$FeesTableKt.lambda$723231129.<anonymous> (FeesTable.kt:124)");
            }
            FeesTableKt.FeesTableContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
