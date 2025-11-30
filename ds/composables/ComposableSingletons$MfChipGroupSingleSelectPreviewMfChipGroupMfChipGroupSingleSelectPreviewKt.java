package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt {
    public static final ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt INSTANCE = new ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt();

    /* renamed from: lambda$-537159636, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f244lambda$537159636 = ComposableLambdaKt.composableLambdaInstance(-537159636, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__537159636$lambda$0;
            lambda__537159636$lambda$0 = ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt.lambda__537159636$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__537159636$lambda$0;
        }
    });

    /* renamed from: getLambda$-537159636$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11677getLambda$537159636$designSystem_playStoreRelease() {
        return f244lambda$537159636;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__537159636$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@702L32:MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-537159636, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreviewKt.lambda$-537159636.<anonymous> (MfChipGroupSingleSelectPreviewMfChipGroupMfChipGroupSingleSelectPreview.kt:14)");
            }
            MfChipGroupKt.MfChipGroupSingleSelectPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
