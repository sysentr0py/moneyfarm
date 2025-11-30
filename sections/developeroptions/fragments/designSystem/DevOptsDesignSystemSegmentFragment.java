package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.segment.SegmentView;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemSegmentFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemSegmentFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemSegmentFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemSegment;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Segment View");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final SegmentView segmentView = new SegmentView(context, null, 0, 6, null);
        segmentView.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", "First item subtitle", 0, 0, 0, 24, null), new UISegmentItem("Second item", "Second item subtitle", 1, 0, 0, 24, null), new UISegmentItem("Third item", "Third item subtitle", 2, 0, 0, 24, null)}));
        segmentView.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = DevOptsDesignSystemSegmentFragment.setup$lambda$12$lambda$1$lambda$0(SegmentView.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return unit;
            }
        });
        Unit unit = Unit.INSTANCE;
        addContent(parent, segmentView);
        addTitle(parent, "Segment View - Without Action");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SegmentView segmentView2 = new SegmentView(context2, null, 0, 6, null);
        segmentView2.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", "First item subtitle", 0, 0, 0, 24, null), new UISegmentItem("Second item", "Second item subtitle", 1, 0, 0, 24, null), new UISegmentItem("Third item", "Third item subtitle", 2, 0, 0, 24, null)}));
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, segmentView2);
        addTitle(parent, "Segment View - Without animation");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        SegmentView segmentView3 = new SegmentView(context3, null, 0, 6, null);
        segmentView3.setEnableAnimation(false);
        segmentView3.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", "First item subtitle", 0, 0, 0, 24, null), new UISegmentItem("Second item", "Second item subtitle", 1, 0, 0, 24, null), new UISegmentItem("Third item", "Third item subtitle", 2, 0, 0, 24, null)}));
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, segmentView3);
        addTitle(parent, "Segment View - One Item");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        final SegmentView segmentView4 = new SegmentView(context4, null, 0, 6, null);
        segmentView4.setSegmentItems(CollectionsKt.listOf(new UISegmentItem("First item", "First item subtitle", 0, 0, 0, 24, null)));
        segmentView4.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit4;
                unit4 = DevOptsDesignSystemSegmentFragment.setup$lambda$12$lambda$5$lambda$4(SegmentView.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return unit4;
            }
        });
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, segmentView4);
        addTitle(parent, "Segment View ");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        final SegmentView segmentView5 = new SegmentView(context5, null, 0, 6, null);
        segmentView5.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", "First item subtitle", 0, 0, 0, 24, null), new UISegmentItem("Second item", "Second item subtitle", 1, 0, 0, 24, null), new UISegmentItem("Third item", "Third item subtitle", 2, 0, 0, 24, null), new UISegmentItem("Fourth item", "Third item subtitle", 2, 0, 0, 24, null)}));
        segmentView5.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit5;
                unit5 = DevOptsDesignSystemSegmentFragment.setup$lambda$12$lambda$7$lambda$6(SegmentView.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return unit5;
            }
        });
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, segmentView5);
        addTitle(parent, "Segment View Without subtitle");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        final SegmentView segmentView6 = new SegmentView(context6, null, 0, 6, null);
        segmentView6.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", null, 0, 0, 0, 24, null), new UISegmentItem("Second item", null, 1, 0, 0, 24, null), new UISegmentItem("Third item", null, 2, 0, 0, 24, null), new UISegmentItem("Fourth item", null, 3, 0, 0, 24, null), new UISegmentItem("Fifth item", null, 4, 0, 0, 24, null)}));
        segmentView6.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit6;
                unit6 = DevOptsDesignSystemSegmentFragment.setup$lambda$12$lambda$9$lambda$8(SegmentView.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return unit6;
            }
        });
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, segmentView6);
        addTitle(parent, "Segment View Default Second Item");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        final SegmentView segmentView7 = new SegmentView(context7, null, 0, 6, null);
        segmentView7.setSegmentItems(CollectionsKt.listOf((Object[]) new UISegmentItem[]{new UISegmentItem("First item", null, 0, 0, 0, 24, null), new UISegmentItem("Second item", null, 1, 0, 0, 24, null), new UISegmentItem("Third item", null, 2, 0, 0, 24, null)}));
        segmentView7.setSelectedIndexValue(1);
        segmentView7.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSegmentFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit7;
                unit7 = DevOptsDesignSystemSegmentFragment.setup$lambda$12$lambda$11$lambda$10(SegmentView.this, ((Integer) obj).intValue(), (UISegmentItem) obj2);
                return unit7;
            }
        });
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, segmentView7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$1$lambda$0(SegmentView segmentView, int i, UISegmentItem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        new AlertDialog.Builder(segmentView.getContext()).setTitle("Title " + i).setMessage("This is the segment " + ((Object) value.getTitle())).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$5$lambda$4(SegmentView segmentView, int i, UISegmentItem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        new AlertDialog.Builder(segmentView.getContext()).setTitle("Title " + i).setMessage("This is the segment " + ((Object) value.getTitle())).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$7$lambda$6(SegmentView segmentView, int i, UISegmentItem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        new AlertDialog.Builder(segmentView.getContext()).setTitle("Title " + i).setMessage("This is the segment " + ((Object) value.getTitle())).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$9$lambda$8(SegmentView segmentView, int i, UISegmentItem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        new AlertDialog.Builder(segmentView.getContext()).setTitle("Title " + i).setMessage("This is the segment " + ((Object) value.getTitle())).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10(SegmentView segmentView, int i, UISegmentItem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        new AlertDialog.Builder(segmentView.getContext()).setTitle("Title " + i).setMessage("This is the segment " + ((Object) value.getTitle())).show();
        return Unit.INSTANCE;
    }
}
