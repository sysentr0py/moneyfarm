package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryThematicsRecapPerformanceBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapPerformanceViewHolderModel;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioExpectedReturnView;
import com.moneyfarm.ui.portfolio.PortfolioPastPerformanceView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapPerformanceViewHolder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/ThematicsRecapPerformanceViewHolder;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryThematicsRecapPerformanceBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryThematicsRecapPerformanceBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryThematicsRecapPerformanceBinding;", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapPerformanceViewHolderModel;", "thematicsRecapDelegate", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapPerformanceViewHolder extends AbsThematicsRecapViewHolder {
    public static final int $stable = 8;
    private final EntryThematicsRecapPerformanceBinding binding;

    public final EntryThematicsRecapPerformanceBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThematicsRecapPerformanceViewHolder(EntryThematicsRecapPerformanceBinding binding, ViewGroup parent) {
        super(r0, parent, null, Integer.valueOf(R.layout.entry_thematics_recap_performance_skeleton), 4, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
    }

    public final void setItem(ThematicsRecapPerformanceViewHolderModel model, ThematicsRecapDelegate thematicsRecapDelegate) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(thematicsRecapDelegate, "thematicsRecapDelegate");
        super.setItem(model);
        HeaderSimple headerSimple = (HeaderSimple) this.itemView.findViewById(R.id.skeletonThematicsRecapHolderTitle);
        headerSimple.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        HeaderSimple.setSubtitle$default(headerSimple, model.getHeader(), 0, 2, null);
        if (model.getState() == ViewHolderState.NOT_READY) {
            return;
        }
        PortfolioExpectedReturnView thematicsRecapExpectations = this.binding.thematicsRecapExpectations;
        Intrinsics.checkNotNullExpressionValue(thematicsRecapExpectations, "thematicsRecapExpectations");
        thematicsRecapExpectations.setVisibility(model.getExpectedProjections() != null ? 0 : 8);
        if (model.getExpectedProjections() != null) {
            PortfolioExpectedReturnView.setup$default(this.binding.thematicsRecapExpectations, model.getExpectedProjections(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17401getThematicsPagePortfolioRecapPerformanceExpectedTitleJxLJQgU(), new MfSParam[0]), model.getExpectationText(), model.getFooterContributionText(), true, thematicsRecapDelegate.getOnClickExpectationReturnsDetail(), null, 0, 0, 0.0f, 0.0f, 1984, null);
        }
        PortfolioPastPerformanceView thematicsRecapPastPerformance = this.binding.thematicsRecapPastPerformance;
        Intrinsics.checkNotNullExpressionValue(thematicsRecapPastPerformance, "thematicsRecapPastPerformance");
        thematicsRecapPastPerformance.setVisibility(model.getPastPerformance().isEmpty() ? 8 : 0);
        if (model.getPastPerformance().isEmpty()) {
            return;
        }
        PortfolioPastPerformanceView.setup$default(this.binding.thematicsRecapPastPerformance, model.getPastPerformance(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17413getThematicsPagePortfolioRecapPerformancePastTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17402getThematicsPagePortfolioRecapPerformancePastDescriptionJxLJQgU(), new MfSParam[0]), model.getPastPerformanceFooterText(), true, thematicsRecapDelegate.getOnClickPastPerformanceDetail(), null, null, null, CaptureActivity.RESULT_EXIT_USER_FLOW, null);
    }
}
