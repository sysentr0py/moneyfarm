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

/* compiled from: MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getMfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1Kt {
    private static final List<ShowkaseBrowserComponent> MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1 = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new ErrorFooterPreviewProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1;
            MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1 = MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1Kt.MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1(((Integer) obj).intValue(), (Function2) obj2);
            return MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getMfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1() {
        return MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1(int i, final Function2 function2) {
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_MfTextFieldErrorPreview_null_TextFields_MfTextFieldErrorPreview_1_null_" + i, "TextFields", "MfTextFieldErrorPreview", "", ComposableLambdaKt.composableLambdaInstance(2082627658, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1Kt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1$lambda$0;
                MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1$lambda$0 = MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1Kt.MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1$lambda$0(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                return MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1$lambda$1$lambda$0(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@946L51:MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2082627658, i, -1, "com.moneyfarm.ds.composables.MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1.<anonymous>.<anonymous> (MfTextFieldErrorPreviewTextFieldsMfTextFieldErrorPreview1.kt:21)");
            }
            TextFieldKt.MfTextFieldErrorPreview(function2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
