package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.ShowkaseBrowserComponent;
import com.moneyfarm.ds.composables.InfoSmallCardStyleProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getInfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreviewKt {
    private static final List<ShowkaseBrowserComponent> InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new InfoSmallCardStyleProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1;
            InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1 = InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreviewKt.InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1(((Integer) obj).intValue(), (InfoSmallCardStyleProvider.Args) obj2);
            return InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getInfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview() {
        return InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1(int i, final InfoSmallCardStyleProvider.Args previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_InfoSmallCardPreview_null_InfoSmallCard_InfoSmallCardPreview_0_null_" + i, "InfoSmallCard", "InfoSmallCardPreview", "", ComposableLambdaKt.composableLambdaInstance(-1756217530, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1$lambda$0;
                InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1$lambda$0 = InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreviewKt.InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1$lambda$0(InfoSmallCardStyleProvider.Args.this, (Composer) obj, ((Integer) obj2).intValue());
                return InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview$lambda$1$lambda$0(InfoSmallCardStyleProvider.Args args, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C20@935L41:InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1756217530, i, -1, "com.moneyfarm.ds.composables.InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview.<anonymous>.<anonymous> (InfoSmallCardPreviewInfoSmallCardInfoSmallCardPreview.kt:20)");
            }
            InfoSmallCardKt.InfoSmallCardPreview(args, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
