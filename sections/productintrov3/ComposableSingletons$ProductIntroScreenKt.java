package com.moneyfarm.sections.productintrov3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ProductIntroScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ProductIntroScreenKt {
    public static final ComposableSingletons$ProductIntroScreenKt INSTANCE = new ComposableSingletons$ProductIntroScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1006312566 = ComposableLambdaKt.composableLambdaInstance(1006312566, false, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ComposableSingletons$ProductIntroScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1006312566$lambda$0;
            lambda_1006312566$lambda$0 = ComposableSingletons$ProductIntroScreenKt.lambda_1006312566$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1006312566$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1006312566$app_playStoreRelease() {
        return lambda$1006312566;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1006312566$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C138@5920L15:ProductIntroScreen.kt#guwn91");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1006312566, i, -1, "com.moneyfarm.sections.productintrov3.ComposableSingletons$ProductIntroScreenKt.lambda$1006312566.<anonymous> (ProductIntroScreen.kt:138)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
