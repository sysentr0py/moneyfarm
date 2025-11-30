package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.ShowkaseBrowserComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getQuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreviewKt {
    private static final List<ShowkaseBrowserComponent> QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new QuickActionButtonPreviewParameterProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1;
            QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1 = QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreviewKt.QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1(((Integer) obj).intValue(), (Pair) obj2);
            return QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getQuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview() {
        return QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1(int i, final Pair previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_QuickActionButtonPreview_null_QuickActionButton_QuickActionButtonPreview_0_null_" + i, "QuickActionButton", "QuickActionButtonPreview", "", ComposableLambdaKt.composableLambdaInstance(1870854353, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreviewKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1$lambda$0;
                QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1$lambda$0 = QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreviewKt.QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1$lambda$0(Pair.this, (Composer) obj, ((Integer) obj2).intValue());
                return QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview$lambda$1$lambda$0(Pair pair, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@986L47:QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1870854353, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview.<anonymous>.<anonymous> (QuickActionButtonPreviewQuickActionButtonQuickActionButtonPreview.kt:21)");
            }
            QuickActionButtonKt.QuickActionButtonPreview(pair, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
