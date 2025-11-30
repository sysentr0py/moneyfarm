package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt {
    public static final ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt INSTANCE = new ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt();

    /* renamed from: lambda$-1558917920, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f243lambda$1558917920 = ComposableLambdaKt.composableLambdaInstance(-1558917920, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1558917920$lambda$0;
            lambda__1558917920$lambda$0 = ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt.lambda__1558917920$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1558917920$lambda$0;
        }
    });

    /* renamed from: getLambda$-1558917920$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11675getLambda$1558917920$designSystem_playStoreRelease() {
        return f243lambda$1558917920;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1558917920$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@697L31:MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1558917920, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreviewKt.lambda$-1558917920.<anonymous> (MfChipGroupMultiSelectPreviewMfChipGroupMfChipGroupMultiSelectPreview.kt:14)");
            }
            MfChipGroupKt.MfChipGroupMultiSelectPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
