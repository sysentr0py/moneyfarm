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
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLightKt {
    private static final List<ShowkaseBrowserComponent> ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new BottomSheetProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLightKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1;
            ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1 = ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLightKt.ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1(((Integer) obj).intValue(), (BottomSheetStyle) obj2);
            return ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight() {
        return ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1(int i, final BottomSheetStyle previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_ForeignTaxFormUserInfoPreviewLight_null_BottomSheetContent_ForeignTaxFormUserInfoPreviewLight_0_null_" + i, "BottomSheetContent", "ForeignTaxFormUserInfoPreviewLight", "", ComposableLambdaKt.composableLambdaInstance(-1570513220, true, new Function2() { // from class: com.moneyfarm.ds.composables.ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLightKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1$lambda$0;
                ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1$lambda$0 = ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLightKt.ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1$lambda$0(BottomSheetStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                return ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight$lambda$1$lambda$0(BottomSheetStyle bottomSheetStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@1017L80:ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1570513220, i, -1, "com.moneyfarm.ds.composables.ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight.<anonymous>.<anonymous> (ForeignTaxFormUserInfoPreviewLightBottomSheetContentForeignTaxFormUserInfoPreviewLight.kt:21)");
            }
            BottomSheetContentKt.ForeignTaxFormUserInfoPreviewLight(bottomSheetStyle, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
