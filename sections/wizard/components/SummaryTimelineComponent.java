package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.Summary;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import com.moneyfarm.ui.TimelineContent;
import com.moneyfarm.ui.common.ContentCard;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SummaryTimelineComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SummaryTimelineComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mCell", "Lcom/moneyfarm/ui/common/ContentCard;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupSummary", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSummaryTimeline;", "setupTimeline", "setupDividerLine", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SummaryTimelineComponent extends AbsComponent {
    public static final int $stable = 8;
    private final ContentCard mCell;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SummaryTimelineComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SummaryTimelineComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContentCard contentCard = new ContentCard(context);
        this.mCell = contentCard;
        this.itemView.setId(R.id.wizard_summary_timeline_component);
        binding.contentWrapper.addView(contentCard);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMSummaryTimeline) {
            this.mCell.setContent(null);
            VMSummaryTimeline vMSummaryTimeline = (VMSummaryTimeline) component;
            setupSummary(vMSummaryTimeline);
            setupDividerLine();
            setupTimeline(vMSummaryTimeline);
        }
    }

    private final void setupSummary(VMSummaryTimeline component) {
        List<Summary.Entry> entries;
        ContentCard contentCard = this.mCell;
        Context context = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSection headerSection = new HeaderSection(context);
        headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin8));
        Summary summary = component.getSummary();
        headerSection.setTitle(summary != null ? summary.getTitle() : null);
        contentCard.addContent(headerSection);
        Summary summary2 = component.getSummary();
        if (summary2 == null || (entries = summary2.getEntries()) == null) {
            return;
        }
        for (Summary.Entry entry : entries) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String title = entry.getTitle();
            TypedItem item = entry.getItem();
            SelectionDetailedViewContent createDetailContentRow = createDetailContentRow(context2, title, item != null ? item.getValue() : null);
            createDetailContentRow.setId(R.id.wizard_summary_timeline_component_summary_item);
            createDetailContentRow.getTextView().setTextIsSelectable(true);
            this.mCell.addContent(createDetailContentRow);
        }
    }

    private final void setupTimeline(VMSummaryTimeline component) {
        List<VMSummaryTimeline.Timeline.Entry> entries;
        ContentCard contentCard = this.mCell;
        Context context = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSection headerSection = new HeaderSection(context);
        headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin8));
        VMSummaryTimeline.Timeline timeline = component.getTimeline();
        headerSection.setTitle(timeline != null ? timeline.getTitle() : null);
        contentCard.addContent(headerSection);
        VMSummaryTimeline.Timeline timeline2 = component.getTimeline();
        if (timeline2 == null || (entries = timeline2.getEntries()) == null) {
            return;
        }
        List<VMSummaryTimeline.Timeline.Entry> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VMSummaryTimeline.Timeline.Entry entry : list) {
            arrayList.add(new TimelineContent.ContentWrapper(entry.getHeader(), entry.getTitle(), entry.getSubtitle(), null, null, 24, null));
        }
        ContentCard contentCard2 = this.mCell;
        Context context2 = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TimelineContent timelineContent = new TimelineContent(context2);
        TimelineContent.setContent$default(timelineContent, arrayList, 0, 2, null);
        contentCard2.addContent(timelineContent);
    }

    private final void setupDividerLine() {
        ContentCard contentCard = this.mCell;
        View view = new View(this.mCell.getContext());
        view.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, this.mCell.getResources().getDimensionPixelSize(R.dimen.dp1)));
        isNotAttached.setupMargins$default(view, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
        view.setBackgroundResource(com.moneyfarm.designSystem.R.color.InterfaceNeutralLight);
        contentCard.addContent(view);
    }
}
