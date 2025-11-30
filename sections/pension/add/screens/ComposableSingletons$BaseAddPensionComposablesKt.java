package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.SpacersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAddPensionComposables.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$BaseAddPensionComposablesKt {
    public static final ComposableSingletons$BaseAddPensionComposablesKt INSTANCE = new ComposableSingletons$BaseAddPensionComposablesKt();

    /* renamed from: lambda$-1696940866, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f695lambda$1696940866 = ComposableLambdaKt.composableLambdaInstance(-1696940866, false, new Function3() { // from class: com.moneyfarm.sections.pension.add.screens.ComposableSingletons$BaseAddPensionComposablesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1696940866$lambda$0;
            lambda__1696940866$lambda$0 = ComposableSingletons$BaseAddPensionComposablesKt.lambda__1696940866$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1696940866$lambda$0;
        }
    });

    /* renamed from: getLambda$-1696940866$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m20002getLambda$1696940866$app_playStoreRelease() {
        return f695lambda$1696940866;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1696940866$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C82@3135L10:BaseAddPensionComposables.kt#ig31en");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1696940866, i, -1, "com.moneyfarm.sections.pension.add.screens.ComposableSingletons$BaseAddPensionComposablesKt.lambda$-1696940866.<anonymous> (BaseAddPensionComposables.kt:82)");
            }
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
