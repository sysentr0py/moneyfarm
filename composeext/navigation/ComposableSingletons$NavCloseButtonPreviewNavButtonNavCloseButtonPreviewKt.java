package com.moneyfarm.composeext.navigation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NavCloseButtonPreviewNavButtonNavCloseButtonPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt {
    public static final ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt INSTANCE = new ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt();

    /* renamed from: lambda$-279478484, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f91lambda$279478484 = ComposableLambdaKt.composableLambdaInstance(-279478484, false, new Function2() { // from class: com.moneyfarm.composeext.navigation.ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__279478484$lambda$0;
            lambda__279478484$lambda$0 = ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt.lambda__279478484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__279478484$lambda$0;
        }
    });

    /* renamed from: getLambda$-279478484$compose_ext_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10878getLambda$279478484$compose_ext_playStoreRelease() {
        return f91lambda$279478484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__279478484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@665L23:NavCloseButtonPreviewNavButtonNavCloseButtonPreview.kt#sk27ji");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-279478484, i, -1, "com.moneyfarm.composeext.navigation.ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreviewKt.lambda$-279478484.<anonymous> (NavCloseButtonPreviewNavButtonNavCloseButtonPreview.kt:14)");
            }
            NavBackButtonKt.NavCloseButtonPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
