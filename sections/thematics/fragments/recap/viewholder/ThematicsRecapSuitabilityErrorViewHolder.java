package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryThematicsRecapSuitabilityErrorBinding;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.models.AbsThematicsRecapViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSuitabilityErrorViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapSuitabilityErrorViewHolder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/ThematicsRecapSuitabilityErrorViewHolder;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryThematicsRecapSuitabilityErrorBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryThematicsRecapSuitabilityErrorBinding;Landroid/view/ViewGroup;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSuitabilityErrorViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapSuitabilityErrorViewHolder extends AbsThematicsRecapViewHolder {
    public static final int $stable = 8;
    private final EntryThematicsRecapSuitabilityErrorBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThematicsRecapSuitabilityErrorViewHolder(EntryThematicsRecapSuitabilityErrorBinding binding, ViewGroup parent) {
        super(r0, parent, null, null, 12, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        NotificationView notificationView = binding.error;
        NotificationView.setStyle$default(notificationView, NotificationType.Warning.INSTANCE, false, false, 6, null);
        notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17384getThematicsPagePortfolioRecapErrorUnsuitableJxLJQgU(), new MfSParam[0]));
    }

    public final void setItem(ThematicsRecapSuitabilityErrorViewHolderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.setItem((AbsThematicsRecapViewHolderModel) model);
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(model.getState() == ViewHolderState.READY && !model.getSuitable() ? 0 : 8);
    }
}
