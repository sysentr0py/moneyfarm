package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.AbsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AbsThematicsRecapViewHolderModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B5\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "itemWeight", "", "viewHolderId", "", "viewHolderType", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "header", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;ILjava/lang/String;Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;Ljava/lang/String;)V", "getViewHolderType", "()Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "getHeader", "()Ljava/lang/String;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapAssetBreakdownViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapComponentsBreakdownViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapHeaderViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapPerformanceViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSuitabilityErrorViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSupportViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsThematicsRecapViewHolderModel extends AbsViewHolderModel {
    public static final int $stable = 0;
    private final String header;
    private final ThematicsViewHolderType viewHolderType;

    public /* synthetic */ AbsThematicsRecapViewHolderModel(ViewHolderState viewHolderState, int i, String str, ThematicsViewHolderType thematicsViewHolderType, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, i, str, thematicsViewHolderType, str2);
    }

    public /* synthetic */ AbsThematicsRecapViewHolderModel(ViewHolderState viewHolderState, int i, String str, ThematicsViewHolderType thematicsViewHolderType, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, i, str, thematicsViewHolderType, (i2 & 16) != 0 ? null : str2, null);
    }

    public final String getHeader() {
        return this.header;
    }

    public final ThematicsViewHolderType getViewHolderType() {
        return this.viewHolderType;
    }

    private AbsThematicsRecapViewHolderModel(ViewHolderState viewHolderState, int i, String str, ThematicsViewHolderType thematicsViewHolderType, String str2) {
        super(viewHolderState, i, str);
        this.viewHolderType = thematicsViewHolderType;
        this.header = str2;
    }
}
