package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.ShowkaseBrowserComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt;

/* compiled from: QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getQuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreviewKt {
    private static final List<ShowkaseBrowserComponent> QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new BooleanPreviewParamProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1;
            QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1 = QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreviewKt.QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1(((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            return QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getQuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview() {
        return QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1(int i, final boolean z) {
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_QuickActionListItemCompletePreview_null_QuickActionList_QuickActionListItemCompletePreview_0_null_" + i, "QuickActionList", "QuickActionListItemCompletePreview", "", ComposableLambdaKt.composableLambdaInstance(785070905, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1$lambda$0;
                QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1$lambda$0 = QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreviewKt.QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1$lambda$0(z, (Composer) obj, ((Integer) obj2).intValue());
                return QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview$lambda$1$lambda$0(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@1016L82:QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(785070905, i, -1, "com.moneyfarm.ds.composables.QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview.<anonymous>.<anonymous> (QuickActionListItemCompletePreviewQuickActionListQuickActionListItemCompletePreview.kt:21)");
            }
            QuickActionListItemKt.QuickActionListItemCompletePreview(z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
