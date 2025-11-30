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

/* compiled from: LinkSimplePreviewLinkSimpleLinkSimplePreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LinkSimplePreviewLinkSimpleLinkSimplePreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getLinkSimplePreviewLinkSimpleLinkSimplePreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LinkSimplePreviewLinkSimpleLinkSimplePreviewKt {
    private static final List<ShowkaseBrowserComponent> LinkSimplePreviewLinkSimpleLinkSimplePreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new LinkStyleProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimplePreviewLinkSimpleLinkSimplePreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1;
            LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1 = LinkSimplePreviewLinkSimpleLinkSimplePreviewKt.LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1(((Integer) obj).intValue(), (LinkSimpleStyle) obj2);
            return LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getLinkSimplePreviewLinkSimpleLinkSimplePreview() {
        return LinkSimplePreviewLinkSimpleLinkSimplePreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1(int i, final LinkSimpleStyle previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_LinkSimplePreview_null_LinkSimple_LinkSimplePreview_0_null_" + i, "LinkSimple", "LinkSimplePreview", "", ComposableLambdaKt.composableLambdaInstance(-1553910846, true, new Function2() { // from class: com.moneyfarm.ds.composables.LinkSimplePreviewLinkSimpleLinkSimplePreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1$lambda$0;
                LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1$lambda$0 = LinkSimplePreviewLinkSimpleLinkSimplePreviewKt.LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1$lambda$0(LinkSimpleStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                return LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkSimplePreviewLinkSimpleLinkSimplePreview$lambda$1$lambda$0(LinkSimpleStyle linkSimpleStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C20@902L39:LinkSimplePreviewLinkSimpleLinkSimplePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1553910846, i, -1, "com.moneyfarm.ds.composables.LinkSimplePreviewLinkSimpleLinkSimplePreview.<anonymous>.<anonymous> (LinkSimplePreviewLinkSimpleLinkSimplePreview.kt:20)");
            }
            LinkSimpleKt.LinkSimplePreview(linkSimpleStyle, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
