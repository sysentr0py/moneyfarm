package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapSupportViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSupportViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapSupportViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapSupportViewHolderModel(ViewHolderState state) {
        super(state, 8, "support", ThematicsViewHolderType.Other.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17418getThematicsPagePortfolioRecapSupportTitleJxLJQgU(), new MfSParam[0]), null);
        Intrinsics.checkNotNullParameter(state, "state");
    }
}
