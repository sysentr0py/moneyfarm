package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.ShowkaseBrowserComponent;
import com.moneyfarm.ds.composables.MfTag;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: MfTagPreviewMfTagMfTagPreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"MfTagPreviewMfTagMfTagPreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getMfTagPreviewMfTagMfTagPreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfTagPreviewMfTagMfTagPreviewKt {
    private static final List<ShowkaseBrowserComponent> MfTagPreviewMfTagMfTagPreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new TagStyleProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.MfTagPreviewMfTagMfTagPreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent MfTagPreviewMfTagMfTagPreview$lambda$1;
            MfTagPreviewMfTagMfTagPreview$lambda$1 = MfTagPreviewMfTagMfTagPreviewKt.MfTagPreviewMfTagMfTagPreview$lambda$1(((Integer) obj).intValue(), (MfTag.Style) obj2);
            return MfTagPreviewMfTagMfTagPreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getMfTagPreviewMfTagMfTagPreview() {
        return MfTagPreviewMfTagMfTagPreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent MfTagPreviewMfTagMfTagPreview$lambda$1(int i, final MfTag.Style previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_MfTagPreview_null_MfTag_MfTagPreview_0_null_" + i, "MfTag", "MfTagPreview", "", ComposableLambdaKt.composableLambdaInstance(-1275439856, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTagPreviewMfTagMfTagPreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit MfTagPreviewMfTagMfTagPreview$lambda$1$lambda$0;
                MfTagPreviewMfTagMfTagPreview$lambda$1$lambda$0 = MfTagPreviewMfTagMfTagPreviewKt.MfTagPreviewMfTagMfTagPreview$lambda$1$lambda$0(MfTag.Style.this, (Composer) obj, ((Integer) obj2).intValue());
                return MfTagPreviewMfTagMfTagPreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTagPreviewMfTagMfTagPreview$lambda$1$lambda$0(MfTag.Style style, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C20@861L34:MfTagPreviewMfTagMfTagPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275439856, i, -1, "com.moneyfarm.ds.composables.MfTagPreviewMfTagMfTagPreview.<anonymous>.<anonymous> (MfTagPreviewMfTagMfTagPreview.kt:20)");
            }
            MfTagKt.MfTagPreview(style, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
