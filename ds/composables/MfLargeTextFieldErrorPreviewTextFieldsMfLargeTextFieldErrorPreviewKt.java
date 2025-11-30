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

/* compiled from: MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getMfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreviewKt {
    private static final List<ShowkaseBrowserComponent> MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new ErrorFooterPreviewProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1;
            MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1 = MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreviewKt.MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1(((Integer) obj).intValue(), (Function2) obj2);
            return MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getMfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview() {
        return MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1(int i, final Function2 function2) {
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_MfLargeTextFieldErrorPreview_null_TextFields_MfLargeTextFieldErrorPreview_0_null_" + i, "TextFields", "MfLargeTextFieldErrorPreview", "", ComposableLambdaKt.composableLambdaInstance(-406052100, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1$lambda$0;
                MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1$lambda$0 = MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreviewKt.MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1$lambda$0(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                return MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview$lambda$1$lambda$0(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@970L80:MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-406052100, i, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview.<anonymous>.<anonymous> (MfLargeTextFieldErrorPreviewTextFieldsMfLargeTextFieldErrorPreview.kt:21)");
            }
            TextFieldKt.MfLargeTextFieldErrorPreview(function2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
