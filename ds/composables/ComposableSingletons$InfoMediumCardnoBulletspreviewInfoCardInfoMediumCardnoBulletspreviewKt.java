package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt {
    public static final ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt INSTANCE = new ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$768801060 = ComposableLambdaKt.composableLambdaInstance(768801060, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_768801060$lambda$0;
            lambda_768801060$lambda$0 = ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt.lambda_768801060$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_768801060$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$768801060$designSystem_playStoreRelease() {
        return lambda$768801060;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_768801060$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@699L34:InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(768801060, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreviewKt.lambda$768801060.<anonymous> (InfoMediumCardnoBulletspreviewInfoCardInfoMediumCardnoBulletspreview.kt:14)");
            }
            InfoMediumCardKt.InfoMediumCard_noBullets_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
