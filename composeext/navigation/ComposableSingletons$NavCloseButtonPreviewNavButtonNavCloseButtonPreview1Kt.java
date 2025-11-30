package com.moneyfarm.composeext.navigation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NavCloseButtonPreviewNavButtonNavCloseButtonPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt {
    public static final ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt INSTANCE = new ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt();

    /* renamed from: lambda$-1930520956, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f90lambda$1930520956 = ComposableLambdaKt.composableLambdaInstance(-1930520956, false, new Function2() { // from class: com.moneyfarm.composeext.navigation.ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1930520956$lambda$0;
            lambda__1930520956$lambda$0 = ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt.lambda__1930520956$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1930520956$lambda$0;
        }
    });

    /* renamed from: getLambda$-1930520956$compose_ext_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10877getLambda$1930520956$compose_ext_playStoreRelease() {
        return f90lambda$1930520956;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1930520956$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@666L23:NavCloseButtonPreviewNavButtonNavCloseButtonPreview1.kt#sk27ji");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1930520956, i, -1, "com.moneyfarm.composeext.navigation.ComposableSingletons$NavCloseButtonPreviewNavButtonNavCloseButtonPreview1Kt.lambda$-1930520956.<anonymous> (NavCloseButtonPreviewNavButtonNavCloseButtonPreview1.kt:14)");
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
