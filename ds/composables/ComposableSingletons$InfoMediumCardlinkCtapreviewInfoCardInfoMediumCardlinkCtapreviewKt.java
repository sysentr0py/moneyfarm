package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt {
    public static final ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt INSTANCE = new ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1277075876 = ComposableLambdaKt.composableLambdaInstance(1277075876, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1277075876$lambda$0;
            lambda_1277075876$lambda$0 = ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt.lambda_1277075876$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1277075876$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1277075876$designSystem_playStoreRelease() {
        return lambda$1277075876;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1277075876$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@689L32:InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1277075876, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreviewKt.lambda$1277075876.<anonymous> (InfoMediumCardlinkCtapreviewInfoCardInfoMediumCardlinkCtapreview.kt:14)");
            }
            InfoMediumCardKt.InfoMediumCard_linkCta_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
