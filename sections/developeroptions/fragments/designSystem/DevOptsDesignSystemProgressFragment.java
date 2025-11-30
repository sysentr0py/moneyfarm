package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.progress.CustomProgressView;
import com.moneyfarm.ui.progress.uimodel.UIProgressRangeItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemProgressFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemProgressFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemProgressFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemProgress;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Progress");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CustomProgressView customProgressView = new CustomProgressView(context, null, 0, 6, null);
        customProgressView.setProgressRangeItem(new UIProgressRangeItem("left test", "right text", 1, 7, 1, true, R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular));
        customProgressView.setProgressValue(4);
        Unit unit = Unit.INSTANCE;
        addContent(parent, customProgressView);
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CustomProgressView customProgressView2 = new CustomProgressView(context2, null, 0, 6, null);
        customProgressView2.setProgressRangeItem(new UIProgressRangeItem("left test", "right text", 1, 7, 1, true, R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular));
        customProgressView2.setProgressValue(1);
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, customProgressView2);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CustomProgressView customProgressView3 = new CustomProgressView(context3, null, 0, 6, null);
        customProgressView3.setProgressRangeItem(new UIProgressRangeItem("left test", "right text", 1, 7, 1, true, R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular));
        customProgressView3.setProgressValue(7);
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, customProgressView3);
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CustomProgressView customProgressView4 = new CustomProgressView(context4, null, 0, 6, null);
        customProgressView4.setProgressRangeItem(new UIProgressRangeItem("left test", "right text", 1, 10, 2, true, R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular));
        customProgressView4.setProgressValue(3);
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, customProgressView4);
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        CustomProgressView customProgressView5 = new CustomProgressView(context5, null, 0, 6, null);
        customProgressView5.setProgressRangeItem(new UIProgressRangeItem("left test", "right text", 1, 10, 2, true, R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular));
        customProgressView5.setProgressValue(0);
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, customProgressView5);
    }
}
