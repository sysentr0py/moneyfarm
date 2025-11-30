package com.moneyfarm.composeext.navigation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NavBackButtonPreviewNavButtonNavBackButtonPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt {
    public static final ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt INSTANCE = new ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1344010644 = ComposableLambdaKt.composableLambdaInstance(1344010644, false, new Function2() { // from class: com.moneyfarm.composeext.navigation.ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1344010644$lambda$0;
            lambda_1344010644$lambda$0 = ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt.lambda_1344010644$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1344010644$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1344010644$compose_ext_playStoreRelease() {
        return lambda$1344010644;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1344010644$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@661L22:NavBackButtonPreviewNavButtonNavBackButtonPreview1.kt#sk27ji");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1344010644, i, -1, "com.moneyfarm.composeext.navigation.ComposableSingletons$NavBackButtonPreviewNavButtonNavBackButtonPreview1Kt.lambda$1344010644.<anonymous> (NavBackButtonPreviewNavButtonNavBackButtonPreview1.kt:14)");
            }
            NavBackButtonKt.NavBackButtonPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
