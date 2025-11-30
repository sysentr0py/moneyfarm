package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt {
    public static final ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt INSTANCE = new ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1584874920 = ComposableLambdaKt.composableLambdaInstance(1584874920, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1584874920$lambda$0;
            lambda_1584874920$lambda$0 = ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt.lambda_1584874920$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1584874920$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1584874920$designSystem_playStoreRelease() {
        return lambda$1584874920;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1584874920$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@702L30:TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1584874920, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1Kt.lambda$1584874920.<anonymous> (TickerCheckboxPartialPreviewTickerCheckboxTickerCheckboxPartialPreview1.kt:14)");
            }
            TickerCheckboxKt.TickerCheckboxPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
