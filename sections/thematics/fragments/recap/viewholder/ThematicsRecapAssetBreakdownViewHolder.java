package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryThematicsRecapAssetBreakdownBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapAssetBreakdownViewHolderModel;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapAssetBreakdownViewHolder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/ThematicsRecapAssetBreakdownViewHolder;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryThematicsRecapAssetBreakdownBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryThematicsRecapAssetBreakdownBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryThematicsRecapAssetBreakdownBinding;", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapAssetBreakdownViewHolderModel;", "thematicsRecapDelegate", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapAssetBreakdownViewHolder extends AbsThematicsRecapViewHolder {
    public static final int $stable = 8;
    private final EntryThematicsRecapAssetBreakdownBinding binding;

    public final EntryThematicsRecapAssetBreakdownBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThematicsRecapAssetBreakdownViewHolder(EntryThematicsRecapAssetBreakdownBinding binding, ViewGroup parent) {
        super(r0, parent, null, Integer.valueOf(R.layout.entry_thematics_recap_asset_breakdown_skeleton), 4, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        PortfolioAssetBreakdownView root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
    }

    public final void setItem(ThematicsRecapAssetBreakdownViewHolderModel model, ThematicsRecapDelegate thematicsRecapDelegate) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(thematicsRecapDelegate, "thematicsRecapDelegate");
        super.setItem(model);
        HeaderSimple headerSimple = (HeaderSimple) this.itemView.findViewById(R.id.skeletonThematicsRecapHolderTitle);
        headerSimple.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        HeaderSimple.setSubtitle$default(headerSimple, model.getHeader(), 0, 2, null);
        if (model.getState() == ViewHolderState.NOT_READY) {
            return;
        }
        this.binding.getRoot().setup(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17783getWizardComponentPortfolioPreviewAssetsBreakdownTitleJxLJQgU(), new MfSParam[0]), model.getAssetClasses(), thematicsRecapDelegate.getViewFragmentManager(), thematicsRecapDelegate.getOnClickBreakdownDetail());
    }
}
