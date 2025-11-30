package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryInvestmentsNotificationUpdateCardBinding;
import com.moneyfarm.sections.dashboard.shared.models.NotificationUpdateCardRow;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;
import com.moneyfarm.ui.HeaderSimple;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderNotificationUpdateCard.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderNotificationUpdateCard;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "bindings", "Lcom/moneyfarm/databinding/EntryInvestmentsNotificationUpdateCardBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsNotificationUpdateCardBinding;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/NotificationUpdateCardRow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderNotificationUpdateCard extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryInvestmentsNotificationUpdateCardBinding bindings;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderNotificationUpdateCard(EntryInvestmentsNotificationUpdateCardBinding bindings) {
        super(bindings.getRoot());
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        this.bindings = bindings;
    }

    public final void setItem(NotificationUpdateCardRow item) {
        Intrinsics.checkNotNullParameter(item, "item");
        HeaderIcon headerIcon = this.bindings.header;
        HeaderIcon headerIcon2 = headerIcon;
        HeaderSimple.setPaddingRes$default(headerIcon2, null, Integer.valueOf(R.dimen.CommonMargin16), null, null, 13, null);
        HeaderSimple.setTitle$default(headerIcon2, item.getTitle(), 0, 2, null);
        HeaderIcon.setIcon$default(headerIcon, item.getIllustration(), null, 2, null);
        HeaderSimple.setCaption$default(headerIcon2, item.getDescription(), 0, 2, null);
        ButtonSimple buttonSimple = this.bindings.confirmCta;
        ButtonSimple.setText$default(buttonSimple, item.getCtaLabel(), false, 2, null);
        buttonSimple.setOnClickListener(item.getClickEvent());
    }
}
