package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.PageView;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemPageFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemPageFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemPageFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemPage;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$11$lambda$3$lambda$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$11$lambda$5$lambda$4(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$11$lambda$7$lambda$6(View view) {
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Page: only title");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PageView pageView = new PageView(context, null, 0, 6, null);
        pageView.setTitle("Page title");
        pageView.setIllustration(R.drawable.product_illustration_gia_large);
        Unit unit = Unit.INSTANCE;
        addContent(parent, pageView);
        addTitle(parent, "Page: only title and markdown");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        PageView pageView2 = new PageView(context2, null, 0, 6, null);
        pageView2.setTitle("Page title");
        pageView2.setMarkdown("This is a **markdown text**");
        pageView2.setIllustration(R.drawable.product_illustration_gia_large);
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, pageView2);
        addTitle(parent, "Page: only title and markdown and CTA");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        PageView pageView3 = new PageView(context3, null, 0, 6, null);
        pageView3.setTitle("Page title");
        pageView3.setMarkdown("This is a **markdown text**");
        pageView3.setCta("Link me", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemPageFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemPageFragment.setup$lambda$11$lambda$3$lambda$2(view);
            }
        });
        pageView3.setIllustration(R.drawable.product_illustration_gia_large);
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, pageView3);
        addTitle(parent, "Page: only title markdown caption caption side icon and CTA");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        PageView pageView4 = new PageView(context4, null, 0, 6, null);
        pageView4.setTitle("Page title");
        pageView4.setMarkdown("This is a **markdown text**");
        pageView4.setCaption("This is a caption");
        pageView4.setCaptionSideImage(R.drawable.ic_cnp_logo);
        pageView4.setCta("Link me", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemPageFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemPageFragment.setup$lambda$11$lambda$5$lambda$4(view);
            }
        });
        pageView4.setIllustration(R.drawable.product_illustration_gia_large);
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, pageView4);
        addTitle(parent, "Page: only title and CTA");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        PageView pageView5 = new PageView(context5, null, 0, 6, null);
        pageView5.setTitle("Page title");
        pageView5.setCta("Link me", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemPageFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemPageFragment.setup$lambda$11$lambda$7$lambda$6(view);
            }
        });
        pageView5.setIllustration(R.drawable.product_illustration_gia_large);
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, pageView5);
        addTitle(parent, "Page: only title and tags - TERTIARY");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        PageView pageView6 = new PageView(context6, null, 0, 6, null);
        pageView6.setStyle(PageView.Style.TERTIARY);
        pageView6.setTitle("Page title");
        pageView6.setTags(new UiModelTag("Tag 1", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Tag 2", TagView.Style.Info.INSTANCE, null, null, 12, null));
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, pageView6);
        addTitle(parent, "Page: supports OverlayItem - TERTIARY");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        PageView pageView7 = new PageView(context7, null, 0, 6, null);
        pageView7.setTitle("Page title");
        pageView7.setStyle(PageView.Style.TERTIARY);
        pageView7.setTags(new UiModelTag("Tag 1", TagView.Style.Info.INSTANCE, null, null, 12, null), new UiModelTag("Tag 2", TagView.Style.Info.INSTANCE, null, null, 12, null));
        Context context8 = pageView7.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context8);
        CellSelectionDetailed.setHeader$default(cellSelectionDetailed, "Child Item", false, 2, null);
        CellSelectionDetailed.setFooter$default(cellSelectionDetailed, "this is the footer", false, 2, null);
        cellSelectionDetailed.setText("Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.");
        pageView7.setOverlayView(cellSelectionDetailed);
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, pageView7);
    }
}
