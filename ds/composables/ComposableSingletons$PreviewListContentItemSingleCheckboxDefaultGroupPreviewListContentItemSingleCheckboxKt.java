package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt {
    public static final ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt INSTANCE = new ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt();

    /* renamed from: lambda$-2108560220, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f281lambda$2108560220 = ComposableLambdaKt.composableLambdaInstance(-2108560220, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2108560220$lambda$0;
            lambda__2108560220$lambda$0 = ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt.lambda__2108560220$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2108560220$lambda$0;
        }
    });

    /* renamed from: getLambda$-2108560220$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11740getLambda$2108560220$designSystem_playStoreRelease() {
        return f281lambda$2108560220;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2108560220$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@736L38:PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2108560220, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckboxKt.lambda$-2108560220.<anonymous> (PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox.kt:14)");
            }
            ListContentItemKt.PreviewListContentItemSingleCheckbox(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
