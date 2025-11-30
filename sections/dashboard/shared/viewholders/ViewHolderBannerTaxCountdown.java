package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: ViewHolderBannerTaxCountdown.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerTaxCountdown;", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerAbs;", "view", "Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$TaxCountdownBanner;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderBannerTaxCountdown extends ViewHolderBannerAbs {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderBannerTaxCountdown(UiComponentScrollableBannerBinding view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void bind(ScrollableBanner.TaxCountdownBanner item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UiComponentScrollableBannerBinding binding = getBinding();
        TextView textView = binding.bannerText;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Context context = getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(DSExtensionsKt.tokenToColor(context, R.color.AccentTokenPrimaryRegular));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13477getDashboardTaxYearCountdownBannerTitleDaysLeftJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.DaysLeft.INSTANCE, item.getDaysLeft())));
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        textView.setText(spannableStringBuilder.append((CharSequence) StringUtils.SPACE).append((CharSequence) MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13478getDashboardTaxYearCountdownBannerTitleTextJxLJQgU(), new MfSParam[0])));
        ImageView bannerIcon = binding.bannerIcon;
        Intrinsics.checkNotNullExpressionValue(bannerIcon, "bannerIcon");
        m18617setIconDTYt6Es(bannerIcon, MfSSmithersKey.INSTANCE.m17186getStoryIsaCountdownBannerImagePathJxLJQgU());
        binding.getRoot().setOnClickListener(item.getOnClick());
        binding.bannerClose.setOnClickListener(item.getOnDismiss());
    }
}
