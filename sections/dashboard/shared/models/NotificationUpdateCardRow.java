package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUpdateCardRow.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/NotificationUpdateCardRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "description", "ctaLabel", "illustration", "", "clickEvent", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getCtaLabel", "getIllustration", "()I", "getClickEvent", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class NotificationUpdateCardRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final View.OnClickListener clickEvent;
    private final String ctaLabel;
    private final String description;
    private final int illustration;
    private final String title;

    public /* synthetic */ NotificationUpdateCardRow(String str, String str2, String str3, int i, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13375getDashboardPersonalDetailsUpdateTitleJxLJQgU(), new MfSParam[0]) : str, (i2 & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13374getDashboardPersonalDetailsUpdateDescriptionJxLJQgU(), new MfSParam[0]) : str2, (i2 & 4) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13373getDashboardPersonalDetailsUpdateCtaJxLJQgU(), new MfSParam[0]) : str3, (i2 & 8) != 0 ? R.drawable.ic_shield_active_device_hands : i, onClickListener);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final int getIllustration() {
        return this.illustration;
    }

    public final View.OnClickListener getClickEvent() {
        return this.clickEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationUpdateCardRow(String title, String description, String ctaLabel, int i, View.OnClickListener clickEvent) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        this.title = title;
        this.description = description;
        this.ctaLabel = ctaLabel;
        this.illustration = i;
        this.clickEvent = clickEvent;
    }
}
