package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSupportViewHolderModel;
import com.moneyfarm.ui.InfoSmallCard;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapSupportViewHolder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/ThematicsRecapSupportViewHolder;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "binding", "Lcom/moneyfarm/ui/InfoSmallCard;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/ui/InfoSmallCard;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/ui/InfoSmallCard;", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSupportViewHolderModel;", "thematicsRecapDelegate", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapSupportViewHolder extends AbsThematicsRecapViewHolder {
    public static final int $stable = 8;
    private final InfoSmallCard binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapSupportViewHolder(InfoSmallCard binding, ViewGroup parent) {
        super(binding, parent, null, null, 12, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        isNotAttached.setPaddingRes(binding, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
    }

    public final InfoSmallCard getBinding() {
        return this.binding;
    }

    public final void setItem(ThematicsRecapSupportViewHolderModel model, ThematicsRecapDelegate thematicsRecapDelegate) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(thematicsRecapDelegate, "thematicsRecapDelegate");
        super.setItem(model);
        if (model.getState() == ViewHolderState.NOT_READY) {
            return;
        }
        InfoSmallCard infoSmallCard = this.binding;
        infoSmallCard.setIllustration(R.drawable.ic_signpost_advisor);
        infoSmallCard.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17417getThematicsPagePortfolioRecapSupportGetInTouchTitleJxLJQgU(), new MfSParam[0]));
        infoSmallCard.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17416x19404549(), new MfSParam[0]));
        InfoSmallCard.setLinkCTA$default(infoSmallCard, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17415getThematicsPagePortfolioRecapSupportGetInTouchCtaJxLJQgU(), new MfSParam[0]), null, null, thematicsRecapDelegate.getOnClickSupport(), 6, null);
    }
}
