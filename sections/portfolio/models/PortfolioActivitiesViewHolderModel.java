package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioActivitiesViewHolderModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioActivitiesViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "activities", "", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "blurModeEnabled", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "footerActionCallback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/util/List;ZLcom/moneyfarm/ui/viewholder/ViewHolderState;Landroid/view/View$OnClickListener;)V", "getActivities", "()Ljava/util/List;", "getBlurModeEnabled", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioActivitiesViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final List<Entry.EntriesGroup> activities;
    private final boolean blurModeEnabled;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(View view) {
    }

    public /* synthetic */ PortfolioActivitiesViewHolderModel(List list, boolean z, ViewHolderState viewHolderState, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? false : z, viewHolderState, (i & 8) != 0 ? new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioActivitiesViewHolderModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioActivitiesViewHolderModel._init_$lambda$0(view);
            }
        } : onClickListener);
    }

    public final List<Entry.EntriesGroup> getActivities() {
        return this.activities;
    }

    public final boolean getBlurModeEnabled() {
        return this.blurModeEnabled;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioActivitiesViewHolderModel(List<? extends Entry.EntriesGroup> activities, boolean z, ViewHolderState state, View.OnClickListener footerActionCallback) {
        super(state, AbsPortfolioViewHolderModel.Weight.Activities, "portfolio-activities", PortfolioDetailCardType.Activity, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14940getPortfolioActivityTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14938getPortfolioActivityMoreJxLJQgU(), new MfSParam[0]), footerActionCallback);
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(footerActionCallback, "footerActionCallback");
        this.activities = activities;
        this.blurModeEnabled = z;
    }
}
