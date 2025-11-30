package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt {
    public static final ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt INSTANCE = new ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt();

    /* renamed from: lambda$-1182962076, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f163lambda$1182962076 = ComposableLambdaKt.composableLambdaInstance(-1182962076, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1182962076$lambda$0;
            lambda__1182962076$lambda$0 = ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt.lambda__1182962076$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1182962076$lambda$0;
        }
    });

    /* renamed from: getLambda$-1182962076$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11529getLambda$1182962076$designSystem_playStoreRelease() {
        return f163lambda$1182962076;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1182962076$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@686L31:CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1182962076, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1Kt.lambda$-1182962076.<anonymous> (CheckboxMarkdownFilledPreviewTickersCheckboxMarkdownFilledPreview1.kt:14)");
            }
            TickersKt.CheckboxMarkdownFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
