package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt {
    public static final ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$982951074 = ComposableLambdaKt.composableLambdaInstance(982951074, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_982951074$lambda$0;
            lambda_982951074$lambda$0 = ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt.lambda_982951074$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_982951074$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$982951074$designSystem_playStoreRelease() {
        return lambda$982951074;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_982951074$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@690L30:EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982951074, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1Kt.lambda$982951074.<anonymous> (EmptyStateNoIconNoCtaPreviewEmptyStateEmptyStateNoIconNoCtaPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateNoIconNoCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
