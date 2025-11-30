package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.sections.thematics.fragments.recap.models.AbsThematicsRecapViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapHeaderViewHolderModel;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapHeaderViewHolder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/ThematicsRecapHeaderViewHolder;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "header", "Lcom/moneyfarm/ui/HeaderSimple;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/ui/HeaderSimple;Landroid/view/ViewGroup;)V", "setItem", "", "portfolioViewHolderModel", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapHeaderViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapHeaderViewHolder extends AbsThematicsRecapViewHolder {
    public static final int $stable = 8;
    private final HeaderSimple header;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapHeaderViewHolder(HeaderSimple header, ViewGroup parent) {
        super(header, parent, null, null, 12, null);
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.header = header;
        header.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
    }

    public final void setItem(ThematicsRecapHeaderViewHolderModel portfolioViewHolderModel) {
        Intrinsics.checkNotNullParameter(portfolioViewHolderModel, "portfolioViewHolderModel");
        super.setItem((AbsThematicsRecapViewHolderModel) portfolioViewHolderModel);
        if (portfolioViewHolderModel.getState() == ViewHolderState.NOT_READY) {
            return;
        }
        HeaderSimple.setTitle$default(this.header, portfolioViewHolderModel.getTitle(), 0, 2, null);
    }
}
