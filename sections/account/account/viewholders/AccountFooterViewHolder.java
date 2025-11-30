package com.moneyfarm.sections.account.account.viewholders;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.databinding.UiComponentVersionCodeBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.account.account.models.AccountFooterViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountFooterViewHolder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/account/account/viewholders/AccountFooterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentVersionCodeBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentVersionCodeBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentVersionCodeBinding;", "getParent", "()Landroid/view/ViewGroup;", "setItem", "", "item", "Lcom/moneyfarm/sections/account/account/models/AccountFooterViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountFooterViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentVersionCodeBinding binding;
    private final ViewGroup parent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountFooterViewHolder(UiComponentVersionCodeBinding binding, ViewGroup parent) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        this.parent = parent;
    }

    public final UiComponentVersionCodeBinding getBinding() {
        return this.binding;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final void setItem(AccountFooterViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() != ViewHolderState.READY) {
            return;
        }
        ImageView imageView = this.binding.imageViewTick;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(FeatureProviders.INSTANCE.isEnabled(new Feature.ServiceAvailabilityCheck()) ? 0 : 8);
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 10, 0, R.color.TextLabelLighter, 4, null));
        this.binding.tvVersionCode.setText(item.getVersionText());
        TextView tvDebug = this.binding.tvDebug;
        Intrinsics.checkNotNullExpressionValue(tvDebug, "tvDebug");
        DSExtensionsKt.setTextAndHideIfEmpty(tvDebug, item.getDebugText());
    }
}
