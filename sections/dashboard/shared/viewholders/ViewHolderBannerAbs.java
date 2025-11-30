package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.R;
import android.content.Context;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.models.ImageModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderBannerAbs.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerAbs;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "setIcon", "", "view", "Landroid/widget/ImageView;", "imagePathKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "setIcon-DTYt6Es", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ViewHolderBannerAbs extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentScrollableBannerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderBannerAbs(UiComponentScrollableBannerBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        ImageView imageView = binding.bannerClose;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("cancel-01");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 8, 0, R.color.white, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final UiComponentScrollableBannerBinding getBinding() {
        return this.binding;
    }

    /* renamed from: setIcon-DTYt6Es, reason: not valid java name */
    public final void m18617setIconDTYt6Es(ImageView view, String imagePathKey) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imagePathKey, "imagePathKey");
        ImageModel.Companion companion = ImageModel.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DSExtensionsKt.setImageFromUrlAndHideIfEmpty$default(view, companion.m21345cdnImage3PEb7I8(context, imagePathKey), null, 0, null, 12, null);
    }
}
