package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt {
    public static final ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt INSTANCE = new ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt();

    /* renamed from: lambda$-2046032108, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f177lambda$2046032108 = ComposableLambdaKt.composableLambdaInstance(-2046032108, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2046032108$lambda$0;
            lambda__2046032108$lambda$0 = ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt.lambda__2046032108$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2046032108$lambda$0;
        }
    });

    /* renamed from: getLambda$-2046032108$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11552getLambda$2046032108$designSystem_playStoreRelease() {
        return f177lambda$2046032108;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2046032108$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L40:DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2046032108, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1Kt.lambda$-2046032108.<anonymous> (DropdownFillMaxWidthWithoutIconPreviewDropdownDropdownFillMaxWidthWithoutIconPreview1.kt:14)");
            }
            DropdownKt.DropdownFillMaxWidthWithoutIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
