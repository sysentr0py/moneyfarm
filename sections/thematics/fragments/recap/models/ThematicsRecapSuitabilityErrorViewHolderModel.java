package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapSuitabilityErrorViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSuitabilityErrorViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "suitable", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Z)V", "getSuitable", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapSuitabilityErrorViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 0;
    private final boolean suitable;

    public /* synthetic */ ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState viewHolderState, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? false : z);
    }

    public final boolean getSuitable() {
        return this.suitable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState state, boolean z) {
        super(state, 0, "unsuitability_error", ThematicsViewHolderType.SuitabilityError.INSTANCE, null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.suitable = z;
    }
}
