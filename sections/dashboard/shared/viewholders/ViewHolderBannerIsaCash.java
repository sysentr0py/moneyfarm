package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderBannerIsaCash.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerIsaCash;", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerAbs;", "view", "Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$IsaCashBanner;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderBannerIsaCash extends ViewHolderBannerAbs {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderBannerIsaCash(UiComponentScrollableBannerBinding view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void bind(ScrollableBanner.IsaCashBanner item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UiComponentScrollableBannerBinding binding = getBinding();
        binding.bannerText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17174getStoryIsaCashBannerTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))));
        ImageView bannerIcon = binding.bannerIcon;
        Intrinsics.checkNotNullExpressionValue(bannerIcon, "bannerIcon");
        m18617setIconDTYt6Es(bannerIcon, MfSSmithersKey.INSTANCE.m17173getStoryIsaCashBannerImagePathJxLJQgU());
        binding.getRoot().setOnClickListener(item.getOnClick());
        binding.bannerClose.setOnClickListener(item.getOnDismiss());
    }
}
