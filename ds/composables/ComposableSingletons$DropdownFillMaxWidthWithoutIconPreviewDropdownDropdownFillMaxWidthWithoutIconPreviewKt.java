package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt {
    public static final ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt INSTANCE = new ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$5955460 = ComposableLambdaKt.composableLambdaInstance(5955460, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_5955460$lambda$0;
            lambda_5955460$lambda$0 = ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt.lambda_5955460$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_5955460$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$5955460$designSystem_playStoreRelease() {
        return lambda$5955460;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_5955460$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@733L40:DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(5955460, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreviewKt.lambda$5955460.<anonymous> (DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview.kt:14)");
            }
            DropdownKt.DropdownFillMaxWidthWithoutIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
